package com.goldfish.gaiaslamps.datagen;

import java.util.Set;

import com.goldfish.gaiaslamps.GaiasLamps;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

public class LootTableDatagen extends BlockLootSubProvider {

    public LootTableDatagen(HolderLookup.Provider lookupProvider) {
        super(
            Set.of(), 
            FeatureFlags.REGISTRY.allFlags(), 
            new java.util.HashMap<>(), 
            lookupProvider
        );
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return GaiasLamps.BLOCKS.getEntries()
            .stream()
            .map(e -> (Block) e.value())
            .filter(block -> block.asItem() != Items.AIR)
            .toList();
    }

    @Override
    protected void generate() {
        GaiasLamps.BLOCKS.getEntries().forEach(entry -> {
            Block block = entry.get();

            if (block.asItem() == Items.AIR) {
            return;
        }
        this.dropSelf(block);
        });
    }
}
