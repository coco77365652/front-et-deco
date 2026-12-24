package fr.frontdeco;

import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GunItem extends Item {
    private final Supplier<Item> ammo;
    private final float damage;
    private final double range;
    private final int cooldown;
    private final float explosion;

    public GunItem(Properties properties, Supplier<Item> ammo, float damage, double range, int cooldown, float explosion) {
        super(properties);
        this.ammo = ammo;
        this.damage = damage;
        this.range = range;
        this.cooldown = cooldown;
        this.explosion = explosion;
    }

    private boolean takeAmmo(Player player) {
        if (player.hasInfiniteMaterials()) return true;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(ammo.get())) {
                stack.shrink(1);
                return true;
            }
        }
        return false;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack gun = player.getItemInHand(hand);
        if (level instanceof ServerLevel server) {
            if (!takeAmmo(player)) return InteractionResult.FAIL;
            Vec3 start = player.getEyePosition();
            Vec3 end = player.pick(range, 1.0F, false).getLocation();
            LivingEntity target = null;
            double best = start.distanceToSqr(end);
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new AABB(start, end).inflate(1.0),
                    e -> e != player && e.isAlive())) {
                Optional<Vec3> hit = e.getBoundingBox().inflate(0.3).clip(start, end);
                if (hit.isPresent() && start.distanceToSqr(hit.get()) < best) {
                    best = start.distanceToSqr(hit.get());
                    target = e;
                }
            }
            Vec3 impact = target == null ? end : target.getBoundingBox().getCenter();
            Vec3 step = impact.subtract(start);
            for (int i = 2; i < 20; i++) {
                Vec3 p = start.add(step.scale(i / 20.0));
                server.sendParticles(ParticleTypes.CRIT, p.x, p.y - 0.1, p.z, 1, 0, 0, 0, 0);
            }
            server.playSound(null, player.blockPosition(), SoundEvents.CROSSBOW_SHOOT, SoundSource.PLAYERS, 1.0F, 1.4F);
            if (explosion > 0) {
                server.explode(player, impact.x, impact.y, impact.z, explosion, Level.ExplosionInteraction.TNT);
            } else if (target != null) {
                target.hurtServer(server, server.damageSources().playerAttack(player), damage);
            }
            player.getCooldowns().addCooldown(gun, cooldown);
        }
        return InteractionResult.SUCCESS;
    }
}
