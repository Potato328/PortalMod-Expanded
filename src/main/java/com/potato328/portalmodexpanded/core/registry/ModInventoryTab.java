package com.potato328.portalmodexpanded.core.registry;

import com.potato328.portalmodexpanded.common.util.SectionedItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.ModList;

public class ModInventoryTab {

    public static final SectionedItemGroup TAB_EXPANDED = new SectionedItemGroup("portalmodexpanded") {
        private boolean initialized = false;

        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModList.get().isLoaded("apertureprops") ? APModItems.ICON.get() : ModItems.ICON.get());
        }

        @Override
        public void fillItemList(NonNullList<ItemStack> items) {
            if (!initialized) {
                setup();
                initialized = true;
            }
            super.fillItemList(items);
        }

        private void setup() {
            TabSection arboredSection = addSection(
                    "itemGroup.portalmodexpanded.section.arbored",
                    new ResourceLocation("portalmodexpanded", "textures/gui/banner/placeholder_banner.png"),
                    1,
                    4.0F);

            TabSection vintageSection = addSection(
                    "itemGroup.portalmodexpanded.section.vintage",
                    new ResourceLocation("portalmodexpanded", "textures/gui/banner/placeholder_banner.png"),
                    1,
                    4.0F);

            TabSection erodedSection = addSection(
                    "itemGroup.portalmodexpanded.section.eroded",
                    new ResourceLocation("portalmodexpanded", "textures/gui/banner/placeholder_banner.png"),
                    1,
                    4.0F);

            if(ModList.get().isLoaded("apertureprops")) {
                arboredSection.items.add(new ItemStack(APModItems.ARBORED_BLACKPLATE_AP.get()));
            } else {
                arboredSection.items.add(new ItemStack(ModItems.ARBORED_BLACKPLATE.get()));
            }
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_BLACKPLATE_TILES.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_BLACKPLATE_SLAB.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DIRTY_BLACKPLATE.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DIRTY_BLACKPLATE_2.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DIRTY_BLACKPLATE_3.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DIRTY_LUNECAST.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DIRTY_LUNECAST_2.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.RUSTY_BLOCK.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_CUBE_DROPPER.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_SUPER_BUTTON.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_SUPER_BUTTON2.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_STANDING_BUTTON.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_CHAMBER_DOOR.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.ARBORED_CHAMBER_DOOR_P1.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.WALL_DEBRIS.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.DEBRIS.get()));
            arboredSection.items.add(new ItemStack(ModBlocks.TILE_DEBRIS.get()));

            vintageSection.items.add(new ItemStack(ModBlocks.LIGHT_VINTAGE_BLACKPLATE.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.DARK_VINTAGE_BLACKPLATE.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_BLACKPLATE_BLUE.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_BLACKPLATE_PLYWOOD.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_BLACKPLATE_PLYWOOD_DARK.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_CUBE_DROPPER.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_SUPER_BUTTON.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_STANDING_BUTTON.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_ANTLINE_INDICATOR.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_CHAMBER_DOOR.get()));
            vintageSection.items.add(new ItemStack(ModBlocks.VINTAGE_FIZZLER_EMITTER.get()));

            if(ModList.get().isLoaded("apertureprops")) {
                vintageSection.items.add(new ItemStack(APModItems.VINTAGE_ANTLINE.get()));
                vintageSection.items.add(new ItemStack(APModBlocks.VINTAGE_ADVANCED_FRAME.get()));
                vintageSection.items.add(new ItemStack(APModBlocks.RUSTY_ADVANCED_FRAME.get()));
            } else {
                vintageSection.items.add(new ItemStack(ModItems.VINTAGE_ANTLINE.get()));
            }

            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_BLACKPLATE_P1.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_BLACKPLATE_P1_SLAB.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_LUNECAST_P1.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_LUNECAST_P1_COLD.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_LUNECAST_P1_WARM.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_SUPER_BUTTON.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.P1_AUTO_PORTAL.get()));
            erodedSection.items.add(new ItemStack(ModBlocks.ERODED_CHAMBER_DOOR.get()));
        }
    };
}
