package silbertinte.wesen;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Entdeckung;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

/**
 * Un borron con ojos. Si se come un papel con sello, lo aprende; por cada papel en blanco devuelve una copia de un uso,
 * pero escrita con su propia tinta. Con borrones se enamoran, y la cria mezcla los elementos de los padres.
 */
public class Klecksling extends Animal {
    private static final EntityDataAccessor<Integer> ELEMENT = SynchedEntityData.defineId(Klecksling.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SIEGEL = SynchedEntityData.defineId(Klecksling.class, EntityDataSerializers.INT);
    /** Descanso entre copias. */
    static final int DIGIERE = 1200;

    private List<Rand> marcas = List.of();
    /** Ticks que le quedan de estar lleno: ni copia ni roba papeles. */
    private int lleno;

    public Klecksling(EntityType<? extends Klecksling> tipo, Level level) { super(tipo, level); }

    static AttributeSupplier.Builder atributos() {
        return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8).add(Attributes.MOVEMENT_SPEED, .24).add(Attributes.SAFE_FALL_DISTANCE, 12);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.AvoidEntityGoal<>(this, Loescher.class, 14, 1.4, 1.7));
        goalSelector.addGoal(2, new BreedGoal(this, 1));
        goalSelector.addGoal(3, new Comer());
        goalSelector.addGoal(4, new TemptGoal(this, 1.15, s -> esPapel(s) || isFood(s), false, .8));
        goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6));
        goalSelector.addGoal(8, new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(ELEMENT, 0);
        b.define(SIEGEL, -1);
    }

    public Element element() { return Element.de(entityData.get(ELEMENT)); }

    public void setElement(Element e) { entityData.set(ELEMENT, e.ordinal()); }

    /** El sello que ha aprendido, o null. */
    public @Nullable Siegel siegel() {
        int i = entityData.get(SIEGEL);
        return i >= 0 && i < Siegel.values().length ? Siegel.values()[i] : null;
    }

    private static @Nullable Siegel escrito(ItemStack s) { return s.is(Registro.objeto("siegelpapier")) ? s.get(Registro.SIEGEL.get()) : null; }

    static boolean esPapel(ItemStack s) { return s.is(Items.PAPER) || escrito(s) != null; }

    @Override public boolean isFood(ItemStack s) { return s.is(Registro.objeto("klecks")); }

    /** Tiene sitio para ese papel. Lo escrito se lo traga siempre. */
    private boolean quiere(ItemStack s) { return escrito(s) != null || s.is(Items.PAPER) && lleno == 0; }

    /** Se come uno de la pila. */
    void comer(ServerLevel l, ItemStack s) {
        Siegel nuevo = escrito(s);
        if (nuevo != null) {
            entityData.set(SIEGEL, nuevo.ordinal());
            marcas = s.getOrDefault(Registro.RAND.get(), List.of());
        } else if (siegel() != null && !isBaby()) {
            ItemStack copia = new ItemStack(Registro.objeto("siegelpapier"));
            copia.set(Registro.SIEGEL.get(), siegel());
            copia.set(Registro.ELEMENTO.get(), element());
            if (!marcas.isEmpty()) copia.set(Registro.RAND.get(), marcas);
            copia.setDamageValue(copia.getMaxDamage() - 1); // para un solo uso
            spawnAtLocation(l, copia);
            playSound(SoundEvents.BOOK_PAGE_TURN, 1, 1.4F);
        }
        lleno = nuevo != null ? 100 : DIGIERE;
        s.shrink(1);
        heal(2);
        playEatingSound();
        l.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + .4, getZ(), 6, .2, .1, .2, .01);
    }

    /** Solo para las pruebas: vuelve a tener hambre. */
    void vaciar() { lleno = 0; }

    @Override protected void playEatingSound() { playSound(SoundEvents.PANDA_EAT, .6F, 1.6F); }

    @Override
    public InteractionResult mobInteract(Player p, InteractionHand hand) {
        ItemStack mano = p.getItemInHand(hand);
        boolean frasco = mano.is(Registro.objeto("tintero"));
        if (!frasco && !esPapel(mano)) return super.mobInteract(p, hand);
        if (!(level() instanceof ServerLevel l)) return InteractionResult.SUCCESS;
        if (frasco) {
            mano.consume(1, p);
            p.getInventory().placeItemBackInInventory(KleckslingItem.guardar(this), net.minecraft.util.Prediction.SERVER_ONLY);
            playSound(SoundEvents.BOTTLE_FILL, 1, 1);
            discard();
        } else {
            if (!quiere(mano)) {
                p.sendOverlayMessage(Component.translatable("silbertinte.klecksling.lleno", (lleno + 19) / 20));
                return InteractionResult.FAIL;
            }
            comer(l, p.hasInfiniteMaterials() ? mano.copy() : mano);
        }
        Entdeckung.descubrir(p, "klecksling");
        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!(level() instanceof ServerLevel l)) return;
        if (lleno > 0) lleno--;
        // con hambre, le quita un papel de la mano a quien se descuide; agachado no se atreve
        if (lleno > 0 || isBaby() || tickCount % 10 != 0) return;
        for (Player p : l.getEntitiesOfClass(Player.class, getBoundingBox().inflate(.6), p -> !p.isShiftKeyDown() && !p.isSpectator() && !p.hasInfiniteMaterials()))
            if (esPapel(p.getMainHandItem())) {
                comer(l, p.getMainHandItem());
                p.sendOverlayMessage(Component.translatable("silbertinte.klecksling.robo"));
                Entdeckung.descubrir(p, "klecksling");
                return;
            }
    }

    /** Al asustarse salpica: quien le pega de cerca se queda un momento sin ver. */
    @Override
    public boolean hurtServer(ServerLevel l, DamageSource s, float cuanto) {
        boolean le = super.hurtServer(l, s, cuanto);
        if (le && s.getDirectEntity() instanceof LivingEntity e && distanceTo(e) < 4) {
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50));
            l.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + .4, getZ(), 20, .3, .3, .3, .08);
        }
        return le;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel l, AgeableMob otro) {
        Klecksling cria = Wesen.KLECKSLING.get().create(l, EntitySpawnReason.BREEDING);
        if (cria == null) return null;
        Element suyo = otro instanceof Klecksling k ? k.element() : element(), junto = Element.mezclar(element(), suyo);
        cria.setElement(junto != null ? junto : random.nextBoolean() ? element() : suyo);
        return cria;
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor l, DifficultyInstance d, EntitySpawnReason por, @Nullable SpawnGroupData grupo) {
        setElement(Element.values()[random.nextInt(8)]); // plata o uno primario
        return super.finalizeSpawn(l, d, por, grupo);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.store("Element", Element.CODEC, element());
        out.storeNullable("Siegel", Siegel.CODEC, siegel());
        if (!marcas.isEmpty()) out.store("Rand", Rand.CODEC, marcas);
        out.putInt("Lleno", lleno);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        setElement(in.read("Element", Element.CODEC).orElse(Element.SILBER));
        entityData.set(SIEGEL, in.read("Siegel", Siegel.CODEC).map(Siegel::ordinal).orElse(-1));
        marcas = in.read("Rand", Rand.CODEC).orElse(List.of());
        lleno = in.getIntOr("Lleno", 0);
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.SLIME_SQUISH_SMALL; }

    @Override protected SoundEvent getHurtSound(DamageSource s) { return SoundEvents.SLIME_HURT_SMALL; }

    @Override protected SoundEvent getDeathSound() { return SoundEvents.SLIME_DEATH_SMALL; }

    /** Busca el papel que haya por el suelo; las copias, a medio gastar, no le gustan. */
    private final class Comer extends Goal {
        private @Nullable ItemEntity papel;

        Comer() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

        @Override
        public boolean canUse() {
            if (random.nextInt(reducedTickDelay(10)) != 0) return false; // no con tickCount: solo se pregunta en ticks alternos
            papel = level().getEntitiesOfClass(ItemEntity.class, getBoundingBox().inflate(8, 3, 8), e -> esPapel(e.getItem()) && quiere(e.getItem()) && !e.getItem().isDamaged())
                .stream().min(java.util.Comparator.comparingDouble(Klecksling.this::distanceToSqr)).orElse(null);
            return papel != null;
        }

        @Override public boolean canContinueToUse() { return papel != null && papel.isAlive() && quiere(papel.getItem()) && distanceToSqr(papel) < 144; }

        @Override public boolean requiresUpdateEveryTick() { return true; }

        @Override
        public void tick() {
            getLookControl().setLookAt(papel);
            double lejos = distanceToSqr(papel);
            if (lejos > 6) getNavigation().moveTo(papel, 1.2);
            // la ruta acaba en el bloque de al lado: el ultimo paso va derecho al papel
            else if (lejos > 1.5) getMoveControl().setWantedPosition(papel.getX(), papel.getY(), papel.getZ(), 1.2);
            if (lejos > 2.6) return;
            ItemStack s = papel.getItem().copy();
            comer((ServerLevel) level(), s);
            if (s.isEmpty()) papel.discard();
            else papel.setItem(s);
        }
    }
}
