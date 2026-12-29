package com.goldfish.gaiaslamps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CherryLamp extends Block {
    public CherryLamp(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("null")
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.or(Block.box(0, 0, 0, 3, 2, 3),
            Block.box(0, 0, 13, 3, 2, 16),
            Block.box(1.25, 0.5, 3, 1.75, 1.5, 13),
            Block.box(14.25, 0.5, 3, 14.75, 1.5, 13),
            Block.box(3, 0.5, 1.25, 13, 1.5, 1.75),
            Block.box(3, 0.5, 14.25, 13, 1.5, 14.75),
            Block.box(13, 0, 0, 16, 2, 3),
            Block.box(13, 0, 13, 16, 2, 16),
            Block.box(0.5, 2, 0.5, 15.5, 16, 15.5)
        );
    }
    
}
