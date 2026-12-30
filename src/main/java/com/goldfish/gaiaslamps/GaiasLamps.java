package com.goldfish.gaiaslamps;

import org.slf4j.Logger;

import com.goldfish.gaiaslamps.datagen.Datagen;
import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;


@Mod(GaiasLamps.MODID)
public class GaiasLamps {

    public static final String MODID = "gaiaslamps";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<OakLamp> OAK_LAMP = BLOCKS.register("oak_lamp", () -> new OakLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> OAK_LAMP_ITEM = ITEMS.registerSimpleBlockItem("oak_lamp", OAK_LAMP);

    public static final DeferredBlock<BirchLamp> BIRCH_LAMP = BLOCKS.register("birch_lamp", () -> new BirchLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> BIRCH_LAMP_ITEM = ITEMS.registerSimpleBlockItem("birch_lamp", BIRCH_LAMP);

    public static final DeferredBlock<AcaciaLamp> ACACIA_LAMP = BLOCKS.register("acacia_lamp", () -> new AcaciaLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> ACACIA_LAMP_ITEM = ITEMS.registerSimpleBlockItem("acacia_lamp", ACACIA_LAMP);

    public static final DeferredBlock<CherryLamp> CHERRY_LAMP = BLOCKS.register("cherry_lamp", () -> new CherryLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> CHERRY_LAMP_ITEM = ITEMS.registerSimpleBlockItem("cherry_lamp", CHERRY_LAMP);

    public static final DeferredBlock<JungleLamp> JUNGLE_LAMP = BLOCKS.register("jungle_lamp", () -> new JungleLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> JUNGLE_LAMP_ITEM = ITEMS.registerSimpleBlockItem("jungle_lamp", JUNGLE_LAMP);

    public static final DeferredBlock<SpruceLamp> SPRUCE_LAMP = BLOCKS.register("spruce_lamp", () -> new SpruceLamp(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(1.5f).lightLevel((state) -> 15)));
    public static final DeferredItem<BlockItem> SPRUCE_LAMP_ITEM = ITEMS.registerSimpleBlockItem("spruce_lamp", SPRUCE_LAMP);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MOD_TAB = CREATIVE_MODE_TABS.register("mod_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.gaiaslamps"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> OAK_LAMP_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.acceptAll(
                ITEMS.getEntries().stream()
                    .map(sup -> sup.get().getDefaultInstance())
                    .filter(itemStack -> itemStack != null && !itemStack.isEmpty())
                    .toList()
            );
            }).build());

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public GaiasLamps(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (GaiasLamps) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        modEventBus.addListener(this::gatherData);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }

        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());

        Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    public void gatherData(GatherDataEvent event) {
        Datagen datagen = new Datagen();
        datagen.gatherData(event);
    }
}
