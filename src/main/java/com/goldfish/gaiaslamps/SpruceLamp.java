package com.goldfish.gaiaslamps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class SpruceLamp extends Block {

    public SpruceLamp(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("null")
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.or(Block.box(3.6, 1, 1, 12.4, 2.7, 1.9),
            Block.box(1.9, 2.7, 1, 14.100000000000001, 13.2, 1.9),
            Block.box(3.6, 13.2, 1, 12.4, 15, 1.9),
            Block.box(3.6, 1, 1.9, 12.4, 2.7, 3.6),
            Block.box(1, 1, 3.6, 15, 2.7, 12.4),
            Block.box(3.5999999999999996, 1, 12.4, 12.4, 2.7, 14.100000000000001),
            Block.box(1, 2.7, 1.9, 15, 13.2, 14.100000000000001),
            Block.box(3.6, 13.2, 1.9, 12.4, 15, 3.6),
            Block.box(1, 13.2, 3.6, 15, 15, 12.4),
            Block.box(3.6, 13.2, 12.4, 12.4, 15, 14.100000000000001),
            Block.box(3.6, 1, 14.100000000000001, 12.4, 2.8, 15),
            Block.box(1.9, 2.8, 14.100000000000001, 14.100000000000001, 13.2, 15),
            Block.box(3.6, 13.2, 14.100000000000001, 12.4, 15, 15),
            Block.box(0.5, 0, 0.5, 15.5, 1, 15.5),
            Block.box(0.25, 15, 0.25, 15.75, 16, 15.75)
        );
    }
    
}
