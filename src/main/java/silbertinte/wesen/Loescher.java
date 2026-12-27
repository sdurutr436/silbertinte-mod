package silbertinte.wesen;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import silbertinte.Element;
import silbertinte.Registro;

public class Loescher extends Monster { // en blanco casi no recibe dano; la misma tinta dos veces lo limpia
    public enum Akt {
        NADA(0), SALIR(60), GOLPE(20), TRAZO(32), BORRAR(50), ATURDIDO(70);

        public final int dura;

        Akt(int dura) { this.dura = dura; }
    }

    private static final EntityDataAccessor<Integer> AKT = SynchedEntityData.defineId(Loescher.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> MANCHA = SynchedEntityData.defineId(Loescher.class, EntityDataSerializers.INT);
    static final DustParticleOptions TIZA = new DustParticleOptions(0xFFFFFF, 1.6F);
    private static final int PACIENCIA = 1200;

    final SueloBlanco suelo = new SueloBlanco(this);
    final Papeles papeles = new Papeles(this);
    final Mancha tinta = new Mancha(this);
    List<Element> llamada = List.of(); // las cuatro tintas que lo invocan
    Vec3 rumbo = Vec3.ZERO; // hacia donde ataca
    private final ServerBossEvent barra = new ServerBossEvent(Mth.createInsecureUUID(random), getDisplayName(), BossEvent.BossBarColor.WHITE, BossEvent.BossBarOverlay.NOTCHED_6);
    private final Map<Akt, Acto> actos = new EnumMap<>(Akt.class);
    private int pasado, solo;

    public Loescher(EntityType<? extends Loescher> tipo, Level level) {
        super(tipo, level);
        xpReward = 500;
        setPersistenceRequired();
        for (Akt a : Akt.values()) actos.put(a, Acto.de(a));
    }

    static AttributeSupplier.Builder atributos() {
        return createMonsterAttributes().add(Attributes.MAX_HEALTH, 160).add(Attributes.ATTACK_DAMAGE, 9).add(Attributes.MOVEMENT_SPEED, .27)
            .add(Attributes.KNOCKBACK_RESISTANCE, 1).add(Attributes.FOLLOW_RANGE, 40).add(Attributes.STEP_HEIGHT, 1.5).add(Attributes.SAFE_FALL_DISTANCE, 64);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, false));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder b) {
        super.defineSynchedData(b);
        b.define(AKT, 0);
        b.define(MANCHA, -1);
    }

    public Akt akt() { return Akt.values()[Mth.clamp(entityData.get(AKT), 0, Akt.values().length - 1)]; }

    public @Nullable Element mancha() { return entityData.get(MANCHA) < 0 ? null : Element.de(entityData.get(MANCHA)); } // null = en blanco

    public float avance(float parcial) { return akt().dura == 0 ? 0 : Math.min(1, (pasado + parcial) / akt().dura); }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> que) {
        super.onSyncedDataUpdated(que);
        if (AKT.equals(que)) pasado = 0;
    }

    void poner(Akt a) {
        entityData.set(AKT, a.ordinal());
        pasado = 0;
        if (a != Akt.NADA) getNavigation().stop();
    }

    void llamar(List<Element> tintas) {
        llamada = tintas;
        poner(Akt.SALIR);
        playSound(SoundEvents.WARDEN_EMERGE, 2, 1.5F);
    }

    public void manchar(Element e) {
        if (!(level() instanceof ServerLevel l) || akt() == Akt.SALIR || !isAlive()) return;
        tinta.recibir(l, e);
    }

    void mostrar(@Nullable Element e) { entityData.set(MANCHA, e == null ? -1 : e.ordinal()); }

    @Override
    public boolean hurtServer(ServerLevel l, DamageSource s, float cuanto) {
        if (!s.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            if (akt() == Akt.SALIR) return false;
            cuanto *= tinta.dano(s) * (akt() == Akt.ATURDIDO ? 1.5F : 1);
        }
        return super.hurtServer(l, s, cuanto);
    }

    @Override
    protected void customServerAiStep(ServerLevel l) {
        super.customServerAiStep(l);
        barra.setProgress(getHealth() / getMaxHealth());
        tinta.tick();
        suelo.repintar(l, false);
        if (tickCount % 5 == 0 && akt() != Akt.SALIR) suelo.blanquear(l, blockPosition(), 2);
        actos.get(akt()).tick(this, l, pasado);
        if (akt() != Akt.NADA && ++pasado >= akt().dura) poner(Akt.NADA);
        solo = l.hasNearbyAlivePlayer(getX(), getY(), getZ(), 48) ? 0 : solo + 1;
        if (solo > PACIENCIA) { // nadie cerca: se va y deja la hoja
            spawnAtLocation(l, new ItemStack(Registro.objeto("leeres_blatt")));
            discard();
        }
    }

    boolean furioso() { return getHealth() < getMaxHealth() / 2; }

    List<LivingEntity> victimas(ServerLevel l, double r) {
        return l.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(r, 2, r), e -> e != this && !(e instanceof Enemy) && e.isAlive() && !e.isSpectator());
    }

    void hojas(ServerLevel l, int n) {
        l.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.PAPER), getX(), getY() + 1.5, getZ(), n, .5, .9, .5, .08);
    }

    @Override
    public void die(DamageSource s) {
        super.die(s);
        if (!(level() instanceof ServerLevel l)) return;
        barra.setProgress(0);
        suelo.repintar(l, true);
        hojas(l, 60);
        for (Element e : Element.values())
            l.sendParticles(new DustParticleOptions(e.color, 2.5F), getX(), getY() + 1.8, getZ(), 25, 1.6, 1.4, 1.6, 0);
    }

    @Override
    public void remove(RemovalReason r) {
        if (level() instanceof ServerLevel l) {
            suelo.repintar(l, true);
            if (r.shouldDestroy()) papeles.soltar(l);
        }
        super.remove(r);
    }

    @Override
    public void startSeenByPlayer(ServerPlayer p) {
        super.startSeenByPlayer(p);
        barra.addPlayer(p);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer p) {
        super.stopSeenByPlayer(p);
        barra.removePlayer(p);
    }

    @Override public void aiStep() {
        super.aiStep();
        if (level().isClientSide() && akt() != Akt.NADA) pasado++;
    }

    @Override public boolean isPushable() { return false; }

    @Override public boolean removeWhenFarAway(double d) { return false; }

    @Override protected boolean canRide(net.minecraft.world.entity.Entity e) { return false; }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.BOOK_PAGE_TURN; }

    @Override protected SoundEvent getHurtSound(DamageSource s) { return tinta.fresca() ? SoundEvents.SLIME_HURT : SoundEvents.BOOK_PUT; }

    @Override protected SoundEvent getDeathSound() { return SoundEvents.ILLUSIONER_DEATH; }

    @Override protected float getSoundVolume() { return 2; }

    @Override public float getVoicePitch() { return .55F; }

    @Override
    protected void addAdditionalSaveData(ValueOutput out) {
        super.addAdditionalSaveData(out);
        papeles.escribir(out);
        tinta.escribir(out);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput in) {
        super.readAdditionalSaveData(in);
        papeles.leer(in);
        tinta.leer(in);
        if (hasCustomName()) barra.setName(getDisplayName());
    }
}
