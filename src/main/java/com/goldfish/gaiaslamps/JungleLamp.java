package com.goldfish.gaiaslamps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class JungleLamp extends Block {

    public JungleLamp(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("null")
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.or(Block.box(3, 0, 3, 13, 1, 13),
            Block.box(0.5, 1, 0.5, 15.5, 6, 15.5),
            Block.box(1, 6, 1, 15, 10, 15),
            Block.box(0.5, 10, 0.5, 15.5, 15, 15.5),
            Block.box(0, 15, 0, 16, 16, 16)
        );
    }
    
}
