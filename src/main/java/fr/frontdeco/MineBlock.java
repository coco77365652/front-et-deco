package fr.frontdeco;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MineBlock extends FacingBlock {
    public MineBlock(Properties properties, VoxelShape shape) {
        super(properties, shape);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (level instanceof ServerLevel server && entity instanceof LivingEntity) {
            server.removeBlock(pos, false);
            // NONE : blesse les entités sans casser les blocs.
            server.explode(null, pos.getX() + 0.5, pos.getY() + 0.2, pos.getZ() + 0.5, 3.0F, Level.ExplosionInteraction.NONE);
            return;
        }
        super.stepOn(level, pos, state, entity);
    }
}
