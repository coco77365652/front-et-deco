package fr.frontdeco;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BarbedWireBlock extends FacingBlock {
    public BarbedWireBlock(Properties properties, VoxelShape shape) {
        super(properties, shape);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (level instanceof ServerLevel server && entity instanceof LivingEntity && entity.tickCount % 15 == 0) {
            entity.hurtServer(server, server.damageSources().cactus(), 2.0F);
        }
        super.stepOn(level, pos, state, entity);
    }
}
