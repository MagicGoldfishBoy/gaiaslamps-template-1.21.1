package com.goldfish.gaiaslamps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AcaciaLamp extends Block {

    public AcaciaLamp(Properties properties) {
        super(properties);
    }

    @SuppressWarnings("null")
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.or(Block.box(2, 0, 2, 14, 0.5, 14),
            Block.box(1, 0.5, 1, 15, 1, 15),
            Block.box(1, 15, 2, 2, 16, 14),
            Block.box(2, 15, 1, 14, 16, 15),
            Block.box(14, 15, 2, 15, 16, 14),
            Block.box(0.5, 1, 1, 1, 15, 15),
            Block.box(1, 1, 0.5, 15, 15, 15.5),
            Block.box(15, 1, 1, 15.5, 15, 15)
        );
    }
    
}
