package com.goldfish.gaiaslamps.datagen;

import net.neoforged.neoforge.data.event.GatherDataEvent;

public class Datagen {
    public void gatherData(GatherDataEvent event) {
        event.createProvider(RecipeDatagen.Runner::new);
    }
    
}
