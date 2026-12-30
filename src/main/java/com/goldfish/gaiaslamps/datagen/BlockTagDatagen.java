package com.goldfish.gaiaslamps.datagen;

import java.util.concurrent.CompletableFuture;

import com.goldfish.gaiaslamps.GaiasLamps;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BlockTagDatagen extends BlockTagsProvider {
    
    public BlockTagDatagen(PackOutput output, CompletableFuture<Provider> lookupProvider, String modId,
            ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, modId, existingFileHelper);
    }

    @Override
    protected void addTags(Provider arg0) {
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(
            GaiasLamps.OAK_LAMP.get(),
            GaiasLamps.BIRCH_LAMP.get(),
            GaiasLamps.ACACIA_LAMP.get(),
            GaiasLamps.CHERRY_LAMP.get(),
            GaiasLamps.JUNGLE_LAMP.get(),
            GaiasLamps.SPRUCE_LAMP.get()
        );

        this.tag(BlockTags.BAMBOO_PLANTABLE_ON).add(
            GaiasLamps.OAK_LAMP.get(),
            GaiasLamps.BIRCH_LAMP.get(),
            GaiasLamps.ACACIA_LAMP.get(),
            GaiasLamps.CHERRY_LAMP.get(),
            GaiasLamps.JUNGLE_LAMP.get(),
            GaiasLamps.SPRUCE_LAMP.get()
        );

        this.tag(BlockTags.DEAD_BUSH_MAY_PLACE_ON).add(
            GaiasLamps.OAK_LAMP.get(),
            GaiasLamps.BIRCH_LAMP.get(),
            GaiasLamps.ACACIA_LAMP.get(),
            GaiasLamps.CHERRY_LAMP.get(),
            GaiasLamps.JUNGLE_LAMP.get(),
            GaiasLamps.SPRUCE_LAMP.get()
        );
    }
    
}
