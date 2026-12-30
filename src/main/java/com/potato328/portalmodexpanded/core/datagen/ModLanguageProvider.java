package com.potato328.portalmodexpanded.core.datagen;

import com.potato328.portalmodexpanded.PortalModExpanded;
import com.potato328.portalmodexpanded.core.registry.APModBlocks;
import com.potato328.portalmodexpanded.core.registry.ModBlocks;
import com.potato328.portalmodexpanded.core.registry.ModItems;
import com.potato328.portalmodexpanded.core.registry.NoAPModBlocks;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {

    public ModLanguageProvider(DataGenerator gen) {
        super(gen, PortalModExpanded.modid, "en_us");
    }

    @Override
    protected void addTranslations() {

        //Arbored Blocks and Items
        add(NoAPModBlocks.ARBORED_BLACKPLATE.get(), "Arbored Blackplate");
        add(APModBlocks.ARBORED_BLACKPLATE_MULTI.get(), "Arbored Blackplate");
        add(ModBlocks.ARBORED_BLACKPLATE_SLAB.get(), "Arbored Blackplate Slab");
        add(ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get(), "Arbored Blackplate Platform");
        add(ModBlocks.ARBORED_BLACKPLATE_TILES.get(), "Arbored Blackplate Tiles");

        add(ModBlocks.DIRTY_BLACKPLATE.get(), "Dirty Blackplate");
        add(ModBlocks.DIRTY_BLACKPLATE_1.get(), "Ivy Blackplate");
        add(ModBlocks.DIRTY_BLACKPLATE_2.get(), "Mossy Blackplate");
        add(ModBlocks.DIRTY_BLACKPLATE_3.get(), "Jungle Blackplate");
        add(ModBlocks.DIRTY_LUNECAST.get(), "Stained Lunecast");
        add(ModBlocks.DIRTY_LUNECAST_2.get(), "Dirty Lunecast");

        add(ModBlocks.RUSTY_BLOCK.get(), "Rusty Metal");
        add(ModBlocks.PANEL_TILE.get(), "Panel Frame");

        add(ModBlocks.DEBRIS.get(), "Debris");
        add(ModBlocks.TILE_DEBRIS.get(), "Loose Tiles");
        add(ModBlocks.WALL_DEBRIS.get(), "Wall Debris");

        add(ModBlocks.ARBORED_SUPER_BUTTON.get(), "Arbored Super Button");
        add(ModBlocks.ARBORED_SUPER_BUTTON2.get(), "Arbored Super Button (No Case)");
        add(ModBlocks.ARBORED_STANDING_BUTTON.get(), "Arbored Standing Button");
        add(ModBlocks.ARBORED_CHAMBER_DOOR.get(), "Arbored Chamber Door");
        add(ModBlocks.ARBORED_CHAMBER_DOOR_P1.get(), "Arbored Portal 1 Chamber Door");
        add(ModBlocks.ARBORED_CUBE_DROPPER.get(), "Arbored Cube Dropper");

        //Eroded Blocks and Items
        add(ModBlocks.ERODED_LUNECAST_P1.get(), "Portal 1 Lunecast");
        add(ModBlocks.ERODED_LUNECAST_P1_COLD.get(), "Portal 1 Lunecast Cold");
        add(ModBlocks.ERODED_LUNECAST_P1_WARM.get(), "Portal 1 Lunecast Warm");
        add(ModBlocks.ERODED_BLACKPLATE_P1.get(), "Portal 1 Blackplate");
        add(ModBlocks.ERODED_BLACKPLATE_P1_SLAB.get(), "Portal 1 Blackplate Slab");
        add(ModBlocks.ERODED_SUPER_BUTTON.get(), "Portal 1 Super Button");
        add(ModBlocks.ERODED_CHAMBER_DOOR.get(), "Portal 1 Chamber Door");
        add(ModBlocks.P1_AUTO_PORTAL.get(), "Portal 1 Autoportal");

        //Vintage Blocks and Items
        add(ModBlocks.VINTAGE_BLACKPLATE_BLUE.get(), "Vintage Blackplate Blue");
        add(ModBlocks.VINTAGE_BLACKPLATE_PLYWOOD.get(), "Vintage Plywood");
        add(ModBlocks.VINTAGE_BLACKPLATE_PLYWOOD_DARK.get(), "Vintage Plywood Dark");
        add(ModBlocks.DARK_VINTAGE_BLACKPLATE.get(), "Vintage Blackplate Dark");
        add(ModBlocks.LIGHT_VINTAGE_BLACKPLATE.get(), "Vintage Blackplate Light");

        add(ModBlocks.VINTAGE_FIZZLER_EMITTER.get(), "Vintage Fizzler Emitter");
        add(ModBlocks.VINTAGE_ANTLINE_INDICATOR.get(), "Vintage Antline Indicator");
        add(ModBlocks.VINTAGE_CHAMBER_DOOR.get(), "Vintage Chamber Door");
        add(ModBlocks.VINTAGE_CUBE_DROPPER.get(), "Vintage Cube Dropper");
        add(ModBlocks.VINTAGE_SUPER_BUTTON.get(), "Vintage Super Button");
        add(ModBlocks.VINTAGE_STANDING_BUTTON.get(), "Vintage Standing Button");
        add(ModItems.VINTAGE_ANTLINE.get(), "Vintage Antline");

        add(APModBlocks.RUSTY_ADVANCED_FRAME.get(), "Rusty Vintage Frame");
        add(APModBlocks.VINTAGE_ADVANCED_FRAME.get(), "Vintage Frame");

        //Expanded Blocks and Items
        add(ModBlocks.SINGLE_AUTO_PORTAL.get(), "Single Auto Portal");
        add(ModBlocks.SINGLE_CHAMBER_LIGHT_BLACKPLATE.get(), "Single Chamber Light [LEGACY]");
        add(ModBlocks.FRAME_TILES.get(), "Single Tile Frame");
        add(ModBlocks.FRAME_TILES_1.get(), "Double Tile Frame");
        add(ModBlocks.FRAME_TILES_2.get(), "Triple Tile Frame");
        add(ModBlocks.FRAME_TILES_3.get(), "Diagonal Tile Frame");
        add(ModBlocks.FRAME_TILES_4.get(), "Full Tile Frame");

        //Inventory Tabs
        add("itemGroup.portalmodexpanded", "Portal Mod: Expanded");
        add("itemGroup.portalmodexpanded.section.arbored", "Overgrown");
        add("itemGroup.portalmodexpanded.section.vintage", "Vintage");
        add("itemGroup.portalmodexpanded.section.eroded", "Eroded");

        //Tooltips
        add("tooltip.portalmodexpanded.debris", "- §6Wrench§7: Swap between small and large");
        add("tooltip.portalmodexpanded.tile_debris_1", "- §6Wrench§7: Cycle through tile textures");
        add("tooltip.portalmodexpanded.tile_debris_2", "- §6Wrench + Crouch§7: Swap between small and large");
        add("tooltip.portalmodexpanded.tile_frame_1", "- §6Wrench§7: Rotate the tiles");
        add("tooltip.portalmodexpanded.tile_frame_2", "- §6Wrench + Crouch§7: Cycle through tile textures");

    }
}
