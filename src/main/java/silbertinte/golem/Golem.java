package silbertinte.golem;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Prediction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

/** Un golem: inerte hasta que lleva un sello de golem en el pecho. */
public class Golem extends PathfinderMob {
    private static final EntityDataAccessor<Integer> SIEGEL = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ELEMENT = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    private static final byte ACTUAR = 4;
    public static final int DURA_ACCION = 12;

    /** Mejora pasiva que da cada elemento de tinta. */
    private static final Map<Element, Holder<MobEffect>> MEJORAS = Map.ofEntries(
        Map.entry(Element.SILBER, MobEffects.ABSORPTION), Map.entry(Element.FEUER, MobEffects.FIRE_RESISTANCE),
        Map.entry(Element.WASSER, MobEffects.WATER_BREATHING), Map.entry(Element.ERDE, MobEffects.RESISTANCE),
        Map.entry(Element.WIND, MobEffects.SPEED), Map.entry(Element.LICHT, MobEffects.GLOWING),
        Map.entry(Element.ORDNUNG, MobEffects.HASTE), Map.entry(Element.ZERFALL, MobEffects.STRENGTH),
        Map.entry(Element.BLITZ, MobEffects.SPEED), Map.entry(Element.FROST, MobEffects.RESISTANCE),
        Map.entry(Element.METALL, MobEffects.STRENGTH), Map.entry(Element.LEBEN, MobEffects.REGENERATION),
        Map.entry(Element.LEERE, MobEffects.SLOW_FALLING), Map.entry(Element.ZEIT, MobEffects.HASTE));

    public final Tipo tipo;
    public static final int BOLSILLOS = 9, MOCHILA = 27;
    public SimpleContainer inventario = new SimpleContainer(BOLSILLOS);
    // Se crea al pedirlo: registerGoals() corre antes de que se inicialicen los campos.
    ArbeitGoal trabajo;
    private @Nullable UUID dueno;
    private BlockPos base = BlockPos.ZERO;
    private Direction frente = Direction.SOUTH;
    /** Randzeichen del sello instalado. */
    private List<Rand> marcas = List.of();
    private Rand.Kraft kraft = Rand.Kraft.de(List.of());
    /** Ticks que quedan de la animacion de trabajo. */
    private int accion;

    public Golem(EntityType<? extends Golem> type, Level level, Tipo tipo) {
        super(type, level);
        this.tipo = tipo;
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder atributos(Tipo t) {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, t.vida)
            .add(Attributes.MOVEMENT_SPEED, t.velocidad)
            .add(Attributes.ATTACK_DAMAGE, t.dano)
            .add(Attributes.KNOCKBACK_RESISTANCE, t.coloso ? 1 : .4)
            .add(Attributes.STEP_HEIGHT, t.coloso ? 1.5 : 1)
            .add(Attributes.SAFE_FALL_DISTANCE, t.coloso ? 8 : 4);
    }

    @Override
    protected void registerGoals() {
        trabajo = new ArbeitGoal(this);
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, trabajo);
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6) {
            @Override public boolean canUse() { return siegel() != null && super.canUse(); }
        });
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(SIEGEL, -1);
        b.define(ELEMENT, 0);
    }

    // ---------- sello ----------

    public @Nullable Siegel siegel() {
        int i = entityData.get(SIEGEL);
        return i >= 0 && i < Siegel.values().length ? Siegel.values()[i] : null;
    }

    public Element element() { return Element.de(entityData.get(ELEMENT)); }

    public BlockPos base() { return base; }

    public Direction frente() { return frente; }

    public void setDueno(Player p) { dueno = p.getUUID(); }

    public @Nullable UUID dueno() { return dueno; }

    /** Instala un sello; el sitio y la orientacion actuales pasan a ser su base. */
    public void instalar(Siegel s, Element e) { instalar(s, e, List.of()); }

    public List<Rand> marcas() { return marcas; }

    Rand.Kraft kraft() { return kraft; }

    /** Ticks que descansa de verdad tras un trabajo de {@code pausa} ticks. */
    int descanso(int pausa) {
        int d = Math.round(pausa * kraft.espera());
        return hasEffect(MobEffects.HASTE) ? d * 2 / 3 : d;
    }

    private void marcar(List<Rand> nuevas) {
        marcas = nuevas;
        kraft = Rand.Kraft.de(nuevas);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(tipo.dano * kraft.fuerza());
        setSilent(kraft.still());
    }

    public void instalar(Siegel s, Element e, List<Rand> nuevas) {
        trabajo.stop(); // olvida el objetivo del sello anterior
        quitarMejora();
        entityData.set(SIEGEL, s.ordinal());
        entityData.set(ELEMENT, e.ordinal());
        base = blockPosition();
        frente = Direction.fromYRot(getYRot());
        marcar(nuevas);
        addEffect(new MobEffectInstance(MEJORAS.get(e), MobEffectInstance.INFINITE_DURATION, 0, true, false));
    }

    public void apagar() {
        quitarMejora();
        entityData.set(SIEGEL, -1);
        marcar(List.of());
        getNavigation().stop();
    }

    private void quitarMejora() {
        if (siegel() != null) removeEffect(MEJORAS.get(element()));
    }

    /** El papel del sello instalado, con sus componentes. */
    private ItemStack papel() {
        Siegel s = siegel();
        if (s == null) return ItemStack.EMPTY;
        ItemStack papel = new ItemStack(Registro.objeto("siegelpapier"));
        if (papel.isEmpty()) return papel;
        papel.set(Registro.SIEGEL.get(), s);
        papel.set(Registro.ELEMENTO.get(), element());
        if (!marcas.isEmpty()) papel.set(Registro.RAND.get(), marcas);
        return papel;
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack mano = player.getItemInHand(hand);
        Siegel nuevo = mano.get(Registro.SIEGEL.get());
        Element e = mano.get(Registro.ELEMENTO.get());
        boolean instala = nuevo != null && nuevo.golem && e != null;
        // agachado y con la mano vacia: primero el sello y, ya dormido, la ropa pieza a pieza
        boolean vacia = hand == InteractionHand.MAIN_HAND && mano.isEmpty() && player.isShiftKeyDown(), retira = vacia && siegel() != null;
        Tracht prenda = vacia && !retira ? puesta() : Tracht.de(mano);
        if (!instala && !retira && (prenda == null || !vacia && lleva(prenda))) return InteractionResult.PASS;
        if (level().isClientSide()) return InteractionResult.SUCCESS;
        if (dueno != null && !dueno.equals(player.getUUID())) {
            player.sendOverlayMessage(Component.translatable("silbertinte.golem.ajeno").withStyle(ChatFormatting.RED));
            return InteractionResult.FAIL;
        }
        if (prenda != null) {
            ItemStack antes = getItemBySlot(prenda.hueco);
            setItemSlot(prenda.hueco, vacia ? ItemStack.EMPTY : mano.copyWithCount(1));
            setGuaranteedDrop(prenda.hueco);
            if (!vacia) {
                mano.consume(1, player);
                Entdeckung.descubrir(player, "golemtracht");
            }
            if (!antes.isEmpty()) player.getInventory().placeItemBackInInventory(antes, Prediction.SERVER_ONLY);
            playSound(SoundEvents.ARMOR_EQUIP_LEATHER.value(), 1, tipo.coloso ? .7F : 1.2F);
            return InteractionResult.SUCCESS_SERVER;
        }
        ItemStack viejo = papel();
        if (instala) {
            if (dueno == null) setDueno(player);
            instalar(nuevo, e, mano.getOrDefault(Registro.RAND.get(), List.of()));
            mano.consume(1, player);
            Entdeckung.descubrir(player, "golem/" + tipo.id());
            playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1, tipo.coloso ? .6F : 1.2F);
        } else {
            apagar();
            playSound(SoundEvents.BOOK_PAGE_TURN, 1, .8F);
        }
        if (!viejo.isEmpty()) player.getInventory().placeItemBackInInventory(viejo, Prediction.SERVER_ONLY);
        return InteractionResult.SUCCESS_SERVER;
    }

    // ---------- ropa ----------

    boolean lleva(Tracht t) { return getItemBySlot(t.hueco).is(Registro.objeto(t.id())); }

    private @Nullable Tracht puesta() {
        for (Tracht t : Tracht.values()) if (lleva(t)) return t;
        return null;
    }

    @Override
    public void setItemSlot(EquipmentSlot hueco, ItemStack s) {
        super.setItemSlot(hueco, s);
        if (!level().isClientSide()) ajustar();
    }

    /** El inventario tiene el tamano que toca con o sin mochila; lo que ya no cabe cae al suelo. */
    private void ajustar() {
        int n = lleva(Tracht.RUCKSACK) ? MOCHILA : BOLSILLOS;
        if (n == inventario.getContainerSize()) return;
        List<ItemStack> cosas = inventario.removeAllItems();
        inventario = new SimpleContainer(n);
        cosas.forEach(this::guardar);
    }

    // ---------- trabajo ----------

    /** Arranca la animacion de trabajo. */
    void actuar() {
        accion = DURA_ACCION;
        level().broadcastEntityEvent(this, ACTUAR);
    }

    public float accion(float parcial) { return accion > 0 ? accion - parcial : 0; }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == ACTUAR) accion = DURA_ACCION;
        else super.handleEntityEvent(id);
    }

    /** Lo que necesita para trabajar no se deja en el cofre. */
    boolean seQueda(ItemStack s) {
        return siegel() == Siegel.LATERNE && s.is(Items.TORCH)
            || siegel() == Siegel.HIRTE && (s.is(Items.WHEAT) || s.is(Items.CARROT) || s.is(Items.WHEAT_SEEDS));
    }

    boolean tieneCarga() {
        return inventario.getItems().stream().anyMatch(s -> !s.isEmpty() && !seQueda(s));
    }

    boolean lleno() { return inventario.getItems().stream().noneMatch(ItemStack::isEmpty); }

    /** Mete en el inventario; lo que no quepa cae al suelo junto al golem. */
    void guardar(ItemStack s) {
        ItemStack resto = inventario.addItem(s);
        if (!resto.isEmpty()) spawnAtLocation((ServerLevel) level(), resto);
    }

    /** A quien pega un guardian: monstruos; nunca jugadores, mascotas, aldeanos ni golems. */
    boolean enemigo(LivingEntity e) {
        return e != this && e.isAlive() && e instanceof Enemy && !(e instanceof Creeper) && !(e instanceof NeutralMob)
            && !(e instanceof OwnableEntity o && o.getOwnerReference() != null);
    }

    @Override public boolean canAttack(LivingEntity e) { return !kraft.sanft() && enemigo(e) && super.canAttack(e); }

    boolean apartaHojas() { return tipo.coloso && siegel() == Siegel.FAELLER && !kraft.sanft(); }

    /** El duenio, sus mascotas y sus otros golems. */
    private boolean aliado(LivingEntity e) {
        if (e == this || dueno == null) return false;
        return e.getUUID().equals(dueno) || e instanceof Golem g && dueno.equals(g.dueno)
            || e instanceof OwnableEntity o && o.getOwnerReference() != null && dueno.equals(o.getOwnerReference().getUUID());
    }

    /** Con lang la mejora del elemento alcanza a los aliados cercanos. */
    void compartir(ServerLevel l) {
        for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(8 * kraft.radio()), this::aliado))
            e.addEffect(new MobEffectInstance(MEJORAS.get(element()), 100, 0, true, !kraft.still()));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (accion > 0) accion--;
        if (!(level() instanceof ServerLevel l) || siegel() == null) return;
        if (apartaHojas() && horizontalCollision && Arbeiten.puedeRomper(this, l))
            for (BlockPos p : BlockPos.betweenClosed(getBoundingBox().inflate(.4, 0, .4))) {
                BlockState s = l.getBlockState(p);
                if (s.is(BlockTags.LEAVES) && !(s.getBlock() instanceof LeavesBlock && s.getValue(LeavesBlock.PERSISTENT)))
                    l.destroyBlock(p, true, this);
            }
        if (tipo.coloso && siegel() == Siegel.LATERNE && tickCount % 40 == 0) {
            double r = 16 * kraft.radio();
            for (LivingEntity e : l.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(r, 8, r), this::enemigo))
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 60, 0, true, false));
        }
        if (marcas.contains(Rand.LANG) && tickCount % 40 == 0) compartir(l);
        if (tickCount % 10 == 0 && !kraft.still())
            l.sendParticles(ParticleTypes.ENCHANT, getX(), getY() + tipo.alto() * .7, getZ(), tipo.coloso ? 4 : 1, tipo.ancho() / 3, .2, tipo.ancho() / 3, 0);
    }

    // ---------- cuerpo ----------

    /** Sin sello no anda. */
    @Override protected boolean isImmobile() { return super.isImmobile() || siegel() == null; }

    @Override public boolean canTrample(ServerLevel level, BlockState state, BlockPos pos, double fallDistance) { return false; }

    @Override protected int decreaseAirSupply(int aire) { return aire; }

    @Override public boolean removeWhenFarAway(double dist) { return false; }

    @Override protected SoundEvent getHurtSound(DamageSource s) {
        return tipo.coloso ? SoundEvents.IRON_GOLEM_HURT : SoundEvents.DECORATED_POT_HIT;
    }

    @Override protected SoundEvent getDeathSound() {
        return tipo.coloso ? SoundEvents.IRON_GOLEM_DEATH : SoundEvents.DECORATED_POT_BREAK;
    }

    @Override protected void playStepSound(BlockPos pos, BlockState s) {
        if (tipo.coloso) playSound(SoundEvents.IRON_GOLEM_STEP, .8F, .7F);
        else super.playStepSound(pos, s);
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean porJugador) {
        super.dropCustomDeathLoot(level, source, porJugador);
        ItemStack papel = papel();
        if (!papel.isEmpty()) spawnAtLocation(level, papel);
        inventario.removeAllItems().forEach(s -> spawnAtLocation(level, s));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.storeNullable("Dueno", UUIDUtil.CODEC, dueno);
        if (siegel() != null) {
            out.store("Siegel", Siegel.CODEC, siegel());
            out.store("Element", Element.CODEC, element());
            out.store("Base", BlockPos.CODEC, base);
            out.store("Frente", Direction.CODEC, frente);
            if (!marcas.isEmpty()) out.store("Rand", Rand.CODEC, marcas);
        }
        ContainerHelper.saveAllItems(out, inventario.getItems());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        dueno = in.read("Dueno", UUIDUtil.CODEC).orElse(null);
        entityData.set(SIEGEL, in.read("Siegel", Siegel.CODEC).map(Siegel::ordinal).orElse(-1));
        entityData.set(ELEMENT, in.read("Element", Element.CODEC).map(Element::ordinal).orElse(0));
        base = in.read("Base", BlockPos.CODEC).orElse(blockPosition());
        frente = in.read("Frente", Direction.CODEC).orElse(Direction.SOUTH);
        marcar(in.read("Rand", Rand.CODEC).orElse(List.of()));
        inventario.clearContent();
        ajustar();
        ContainerHelper.loadAllItems(in, inventario.getItems());
    }
}
