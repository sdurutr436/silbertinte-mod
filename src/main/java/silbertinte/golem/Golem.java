package silbertinte.golem;

import java.util.List;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Rand;
import silbertinte.Registro;
import silbertinte.Siegel;

public class Golem extends PathfinderMob {
    private static final EntityDataAccessor<Integer> SIEGEL = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ELEMENT = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    // -1 = el habitual de su tipo
    private static final EntityDataAccessor<Integer> TAMANO = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    // -1 = sin sortear
    private static final EntityDataAccessor<Integer> VARIANTE = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> ESTADO = SynchedEntityData.defineId(Golem.class, EntityDataSerializers.INT);
    private static final byte ACTUAR = 4, HUMO = 60;
    private static final int EN_GUARDIA = 8; // ticks que tarda en ponerse

    private static final List<Pasiva> PASIVAS = List.of(new Hojarasca(), new Faro(), new Mejora(), new Motas());

    public final Tipo tipo;
    final Bolsa bolsa = new Bolsa(this);
    private final Farol farol = new Farol();
    final Maquina maquina = new Maquina(this);
    final Gestos gestos = new Gestos(this);
    final Pliegue pliegue = new Pliegue(), guardia = new Pliegue();
    final Rastro rastro = new Rastro();
    final Golpe golpe = new Golpe();
    final Encaro encaro = new Encaro(this);
    ArbeitGoal trabajo; // registerGoals() corre antes que los campos
    private @Nullable UUID dueno;
    private BlockPos base = BlockPos.ZERO;
    private Direction frente = Direction.SOUTH;
    private List<Rand> marcas = List.of();
    private Rand.Kraft kraft = Rand.Kraft.de(List.of());
    private int accion;
    private boolean zurda;

    public Golem(EntityType<? extends Golem> type, Level level, Tipo tipo) {
        super(type, level);
        this.tipo = tipo;
        setPersistenceRequired();
        bolsa.ajustar();
    }

    public Tamano tamano() {
        int i = entityData.get(TAMANO);
        return i < 0 ? tipo.habitual : Tamano.values()[i];
    }

    Caracter caracter() { return Caracter.de(tipo, tamano()); }

    public boolean coloso() { return tamano().coloso(); }

    public void setTamano(Tamano g) {
        entityData.set(TAMANO, g.ordinal());
        Atributos.ajustar(this);
        marcar(marcas);
        refreshDimensions();
        bolsa.ajustar();
        setHealth(getMaxHealth());
    }

    public @Nullable Variante variante() { // sin sortear o de otro tamano, la habitual
        Variante v = sorteada();
        return v != null && v.es(tipo, tamano()) ? v : Variante.habitual(tipo, tamano());
    }

    @Nullable Variante sorteada() {
        int i = entityData.get(VARIANTE);
        return i < 0 ? null : Variante.values()[i];
    }

    void setVariante(@Nullable Variante v) { entityData.set(VARIANTE, v == null ? -1 : v.ordinal()); }

    private EntityDimensions medidas() {
        float alto = tipo.alto(tamano());
        return EntityDimensions.scalable(tamano().ancho, alto).withEyeHeight(alto * .9F);
    }

    // el constructor de Entity pregunta antes de que haya tipo
    @Override protected EntityDimensions getDefaultDimensions(Pose pose) { return tipo == null ? super.getDefaultDimensions(pose) : medidas(); }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> dato) {
        super.onSyncedDataUpdated(dato);
        if (TAMANO.equals(dato)) refreshDimensions();
        if (ESTADO.equals(dato) && level().isClientSide()) maquina.poner(Estado.values()[entityData.get(ESTADO)]);
    }

    @Override
    protected void registerGoals() {
        trabajo = new ArbeitGoal(this);
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, trabajo);
        goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6) {
            @Override public boolean canUse() { return siegel() != null && !estado().plegado && super.canUse(); }
        });
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(SIEGEL, -1);
        b.define(ELEMENT, 0);
        b.define(TAMANO, -1);
        b.define(VARIANTE, -1);
        b.define(ESTADO, Estado.APAGADO.ordinal());
    }

    public @Nullable Siegel siegel() {
        int i = entityData.get(SIEGEL);
        return i >= 0 && i < Siegel.values().length ? Siegel.values()[i] : null;
    }

    public Estado estado() { return maquina.estado(); }

    void publicar(Estado e) { entityData.set(ESTADO, e.ordinal()); }

    public Element element() { return Element.de(entityData.get(ELEMENT)); }

    public BlockPos base() { return base; }

    public Direction frente() { return frente; }

    public void setDueno(Player p) { dueno = p.getUUID(); }

    public @Nullable UUID dueno() { return dueno; }

    public void instalar(Siegel s, Element e) { instalar(s, e, List.of()); }

    public List<Rand> marcas() { return marcas; }

    Rand.Kraft kraft() { return kraft; }

    private void marcar(List<Rand> nuevas) {
        marcas = nuevas;
        kraft = Rand.Kraft.de(nuevas);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(tipo.dano(tamano()) * kraft.fuerza());
        setSilent(kraft.still());
    }

    public void instalar(Siegel s, Element e, List<Rand> nuevas) {
        trabajo.stop(); // olvida el objetivo anterior
        Mejora.quitar(this);
        entityData.set(SIEGEL, s.ordinal());
        entityData.set(ELEMENT, e.ordinal());
        base = blockPosition();
        frente = Direction.fromYRot(getYRot());
        marcar(nuevas);
        Mejora.poner(this);
        maquina.avisar(Causa.ENCENDER);
    }

    public void apagar() {
        Mejora.quitar(this);
        entityData.set(SIEGEL, -1);
        marcar(List.of());
        getNavigation().stop();
        maquina.avisar(Causa.APAGAR);
    }

    ItemStack papel() { // el sello que lleva, o nada
        Siegel s = siegel();
        if (s == null) return ItemStack.EMPTY;
        ItemStack papel = new ItemStack(Registro.objeto("siegelpapier"));
        if (papel.isEmpty()) return papel;
        papel.set(Registro.SIEGEL.get(), s);
        papel.set(Registro.ELEMENTO.get(), element());
        if (!marcas.isEmpty()) papel.set(Registro.RAND.get(), marcas);
        return papel;
    }

    @Override protected InteractionResult mobInteract(Player p, InteractionHand hand) { return Trato.usar(this, p, hand); }

    boolean lleva(Tracht t) { return getItemBySlot(t.hueco).is(Registro.objeto(t.id())); }

    @Override
    public void setItemSlot(EquipmentSlot hueco, ItemStack s) {
        super.setItemSlot(hueco, s);
        if (!level().isClientSide()) bolsa.ajustar();
    }

    void actuar() {
        accion = caracter().accion();
        level().broadcastEntityEvent(this, ACTUAR);
    }

    boolean zurda() { return zurda; }

    public float accion(float parcial) { return accion > 0 ? accion - parcial : 0; }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == ACTUAR) {
            accion = caracter().accion();
            zurda = !zurda;
        } else if (!gestos.recibir(id)) super.handleEntityEvent(id);
    }

    boolean enemigo(LivingEntity e) { // nunca jugadores, mascotas, aldeanos ni golems
        return e != this && e.isAlive() && e instanceof Enemy && !(e instanceof Creeper) && !(e instanceof NeutralMob)
            && !(e instanceof OwnableEntity o && o.getOwnerReference() != null);
    }

    @Override public boolean canAttack(LivingEntity e) { return !kraft.sanft() && enemigo(e) && super.canAttack(e); }

    @Override
    public void aiStep() {
        super.aiStep();
        if (accion > 0) accion--;
        encaro.tick();
        if (!(level() instanceof ServerLevel l)) {
            maquina.contar();
            gestos.avanzar();
            pliegue.tick(estado().plegado, caracter().dura(estado(), tamano()));
            guardia.tick(estado() == Estado.COMBATIENDO, EN_GUARDIA);
            rastro.tick(this);
            Motas.humo(this);
            return;
        }
        caracter().notar(this, l, estado(), maquina.ticks());
        maquina.tick();
        if (isAlive()) golpe.tick();
        if (tipo == Tipo.MINERO && tickCount % 4 == 0) farol.seguir(this, l);
        if (siegel() != null) PASIVAS.forEach(p -> p.tick(this, l));
    }

    @Override
    public void onRemoval(RemovalReason razon) { // al descargar el chunk se queda; la recoge al volver
        super.onRemoval(razon);
        if (level() instanceof ServerLevel l && (razon.shouldDestroy() || razon == RemovalReason.CHANGED_DIMENSION)) farol.apagar(l);
    }

    @Override
    public ItemStack getPickResult() {
        GolemItem figura = (GolemItem) Registro.objeto("golem_" + tipo.id());
        return figura.con(new ItemStack(figura), tamano(), sorteada());
    }

    @Override protected Component getTypeName() { return GolemItem.nombre(super.getTypeName(), tamano()); }

    @Override protected boolean isImmobile() { return super.isImmobile() || estado().inmovil; }

    @Override public boolean hurtServer(ServerLevel l, DamageSource origen, float dano) {
        boolean duele = super.hurtServer(l, origen, dano);
        if (duele) sobresaltar();
        return duele;
    }

    private void sobresaltar() {
        gestos.cortar();
        trabajo.mirarYa();
        maquina.avisar(Causa.GOLPE);
    }

    @Override protected void tickDeath() {
        deathTime++;
        if (!(level() instanceof ServerLevel l) || isRemoved()) return;
        caracter().morir(this, l, deathTime);
        if (deathTime < caracter().muerte()) return;
        l.broadcastEntityEvent(this, HUMO);
        remove(RemovalReason.KILLED);
    }

    @Override public boolean canTrample(ServerLevel level, BlockState state, BlockPos pos, double fallDistance) { return false; }

    @Override protected int decreaseAirSupply(int aire) { return aire; }

    @Override public boolean removeWhenFarAway(double dist) { return false; }

    Voz voz() { return Voz.de(tipo, tamano()); }

    @Override protected SoundEvent getHurtSound(DamageSource s) { return voz().herido().get(); }

    @Override protected SoundEvent getDeathSound() { return voz().roto().get(); }

    @Override public float getVoicePitch() { return super.getVoicePitch() * (tipo == Tipo.LEHMLING ? tamano().tono() : 1); }

    @Override protected void playStepSound(BlockPos pos, BlockState s) {
        if (voz().paso() == null) super.playStepSound(pos, s);
        else playSound(voz().paso().get(), coloso() ? .8F : .35F, tipo == Tipo.LEHMLING ? tamano().tono() : .7F);
    }

    void sonarGolpe() {
        if (voz().golpe() != null) playSound(voz().golpe().get(), coloso() ? 1 : .6F, getVoicePitch());
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean porJugador) {
        super.dropCustomDeathLoot(level, source, porJugador);
        spawnAtLocation(level, getPickResult());
        ItemStack papel = papel();
        if (!papel.isEmpty()) spawnAtLocation(level, papel);
        bolsa.soltar(level);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        out.storeNullable("Dueno", UUIDUtil.CODEC, dueno);
        out.store("Tamano", Tamano.CODEC, tamano());
        out.storeNullable("Variante", Variante.CODEC, sorteada());
        farol.escribir(out);
        if (siegel() != null) {
            out.store("Siegel", Siegel.CODEC, siegel());
            out.store("Estado", Estado.CODEC, estado());
            out.store("Element", Element.CODEC, element());
            out.store("Base", BlockPos.CODEC, base);
            out.store("Frente", Direction.CODEC, frente);
            if (!marcas.isEmpty()) out.store("Rand", Rand.CODEC, marcas);
        }
        bolsa.escribir(out);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        in.read("Tamano", Tamano.CODEC).ifPresent(this::setTamano); // antes que la vida: su maximo depende del tamano
        setVariante(in.read("Variante", Variante.CODEC).orElse(null));
        farol.leer(in);
        super.readAdditionalSaveData(in);
        dueno = in.read("Dueno", UUIDUtil.CODEC).orElse(null);
        entityData.set(SIEGEL, in.read("Siegel", Siegel.CODEC).map(Siegel::ordinal).orElse(-1));
        entityData.set(ELEMENT, in.read("Element", Element.CODEC).map(Element::ordinal).orElse(0));
        maquina.poner(Estado.alCargar(siegel() != null, in.read("Estado", Estado.CODEC).orElse(Estado.ESPERANDO), caracter().reposa()));
        publicar(estado());
        base = in.read("Base", BlockPos.CODEC).orElse(blockPosition());
        frente = in.read("Frente", Direction.CODEC).orElse(Direction.SOUTH);
        marcar(in.read("Rand", Rand.CODEC).orElse(List.of()));
        bolsa.leer(in);
    }
}
