package com.potato328.portalmodexpanded;

import com.potato328.portalmodexpanded.client.ColorHandler;
import com.potato328.portalmodexpanded.core.event.EventHandler;
import com.potato328.portalmodexpanded.core.registry.APModBlocks;
import com.potato328.portalmodexpanded.core.registry.ModBlocks;
import com.potato328.portalmodexpanded.client.ClientEventHandler;
import com.potato328.portalmodexpanded.common.sorted.autoportal.P1AutoPortalTER;
import com.potato328.portalmodexpanded.common.sorted.autoportal.SingleAutoPortalTER;
import com.potato328.portalmodexpanded.core.registry.ModItems;
import com.potato328.portalmodexpanded.core.registry.ModSounds;
import com.potato328.portalmodexpanded.common.network.ModNetwork;
import com.potato328.portalmodexpanded.core.registry.ModTileEntities;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.*;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.eventbus.api.IEventBus;

@Mod("portalmodexpanded")
public class PortalModExpanded {
    private static final Logger LOGGER = LogManager.getLogger();

    public static final String modid = "portalmodexpanded";

    public PortalModExpanded() {

        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::doClientStuff);
        MinecraftForge.EVENT_BUS.register(this);
        eventBus.register(new ColorHandler());
        ModBlocks.register(eventBus);
        ModItems.register(eventBus);
        MinecraftForge.EVENT_BUS.register(new EventHandler());
        MinecraftForge.EVENT_BUS.register(new ClientEventHandler());
        //MinecraftForge.EVENT_BUS.register(new VintageBlackplateSecondarySyncHandler());
        //MinecraftForge.EVENT_BUS.register(new DecalTextureStitchHandler());
        ModTileEntities.TILE_ENTITY.register(eventBus);
        ModSounds.SOUNDS.register(eventBus);

        //ApertureProps Specific
        if(ModList.get().isLoaded("apertureprops")) {
            APModBlocks.register(eventBus);
        }

    }

    private void setup(final FMLCommonSetupEvent event) {
        ModNetwork.register();
    }
    private void doClientStuff(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_1.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_1.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_3.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_3.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_4.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_4.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_5.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_5.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_6.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_6.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_7.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_7.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_8.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_8.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_9.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_SLAB_9.get(), RenderType.cutout());

            RenderTypeLookup.setRenderLayer(ModBlocks.DIRTY_BLACKPLATE_1.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.DIRTY_BLACKPLATE_2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.DIRTY_BLACKPLATE_3.get(), RenderType.cutout());

            RenderTypeLookup.setRenderLayer(ModBlocks.FRAME_TILES.get(), RenderType.cutout());
            //RenderTypeLookup.setRenderLayer(ModBlocks.RUSTY_FRAME_TILES.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.FRAME_TILES_1.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.FRAME_TILES_2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.FRAME_TILES_3.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.FRAME_TILES_4.get(), RenderType.cutout());

            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_1.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_3.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_4.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_5.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_6.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_7.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_8.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_BLACKPLATE_PLATFORM_9.get(), RenderType.cutout());

            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_SUPER_BUTTON.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_SUPER_BUTTON2.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_CUBE_DROPPER.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.ARBORED_STANDING_BUTTON.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.ERODED_SUPER_BUTTON.get(), RenderType.cutout());

            //RenderTypeLookup.setRenderLayer(ModBlocks.ERODED_FIZZLER_EMITTER.get(), RenderType.cutout());
            //RenderTypeLookup.setRenderLayer(ModBlocks.ERODED_FIZZLER_FIELD.get(), RenderType.cutout());

            RenderTypeLookup.setRenderLayer(ModBlocks.VINTAGE_FIZZLER_FIELD.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.VINTAGE_FIZZLER_EMITTER.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.VINTAGE_ANTLINE.get(), RenderType.cutout());
            RenderTypeLookup.setRenderLayer(ModBlocks.VINTAGE_SUPER_BUTTON.get(), RenderType.cutout());

            //RenderTypeLookup.setRenderLayer(ModBlocks.P1_LUNECAST_LIGHT.get(), RenderType.translucent());
            RenderTypeLookup.setRenderLayer(ModBlocks.SINGLE_CHAMBER_LIGHT_BLACKPLATE.get(), RenderType.translucent());

            //ApertureProps Specific
            if(ModList.get().isLoaded("apertureprops")) {
                RenderTypeLookup.setRenderLayer(APModBlocks.RUSTY_ADVANCED_FRAME.get(), RenderType.cutout());
                RenderTypeLookup.setRenderLayer(APModBlocks.VINTAGE_ADVANCED_FRAME.get(), RenderType.cutout());
            }
            ClientRegistry.bindTileEntityRenderer(ModTileEntities.SINGLE_AUTOPORTAL.get(), SingleAutoPortalTER::new);
            ClientRegistry.bindTileEntityRenderer(ModTileEntities.P1_AUTOPORTAL.get(), P1AutoPortalTER::new);


        });
    }
}
