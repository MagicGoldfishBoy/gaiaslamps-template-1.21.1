package com.goldfish.gaiaslamps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BirchLamp extends Block {

    public BirchLamp(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("null")
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.or(Block.box(2, 0, 2, 4, 1, 4),
            Block.box(12, 0, 2, 14, 1, 4),
            Block.box(2, 0, 12, 4, 1, 14),
            Block.box(12, 0, 12, 14, 1, 14),
            Block.box(1, 1, 1, 15, 6, 15),
            Block.box(0, 6, 0, 3, 15, 3),
            Block.box(0.5, 6, 3, 3, 15, 13),
            Block.box(0, 6, 13, 3, 15, 16),
            Block.box(3, 6, 0.5, 13, 15, 15.5),
            Block.box(13, 6, 0, 16, 15, 3),
            Block.box(13, 6, 3, 15.5, 15, 13),
            Block.box(13, 6, 13, 16, 15, 16),
            Block.box(1.5, 15, 1.75, 14.5, 16, 14.5)
        );
    }
    
}
