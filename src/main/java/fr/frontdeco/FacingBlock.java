package fr.frontdeco;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FacingBlock extends Block {
    private final VoxelShape shape;

    public FacingBlock(Properties properties, VoxelShape shape) {
        super(properties);
        this.shape = shape;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.HORIZONTAL_FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        // Les formes sont dessinées face au nord : on les tourne selon l'orientation.
        double x1 = shape.min(net.minecraft.core.Direction.Axis.X), x2 = shape.max(net.minecraft.core.Direction.Axis.X);
        double y1 = shape.min(net.minecraft.core.Direction.Axis.Y), y2 = shape.max(net.minecraft.core.Direction.Axis.Y);
        double z1 = shape.min(net.minecraft.core.Direction.Axis.Z), z2 = shape.max(net.minecraft.core.Direction.Axis.Z);
        return switch (state.getValue(BlockStateProperties.HORIZONTAL_FACING)) {
            case SOUTH -> Block.box((1 - x2) * 16, y1 * 16, (1 - z2) * 16, (1 - x1) * 16, y2 * 16, (1 - z1) * 16);
            case EAST -> Block.box((1 - z2) * 16, y1 * 16, x1 * 16, (1 - z1) * 16, y2 * 16, x2 * 16);
            case WEST -> Block.box(z1 * 16, y1 * 16, (1 - x2) * 16, z2 * 16, y2 * 16, (1 - x1) * 16);
            default -> shape;
        };
    }
}
