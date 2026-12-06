package com.potato328.portalmodexpanded.block;

import com.potato328.portalmodexpanded.ModInventoryTab;
import com.potato328.portalmodexpanded.block.sorted.advancedframe.RustyAdvancedFrame;
import com.potato328.portalmodexpanded.block.sorted.advancedframe.VintageAdvancedFrame;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.lex.apertureprops.block.SolidAdvancedFrameBlock;

import java.util.function.Supplier;

import static com.potato328.portalmodexpanded.PortalModExpanded.modid;
public class APModBlocks {

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, modid);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, modid);

    //Vintage Blocks
    public static final RegistryObject<Block> VINTAGE_ADVANCED_FRAME = registerBlock("vintage_advanced_frame",
            () -> new VintageAdvancedFrame(AbstractBlock.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()), "vintage");
    public static final RegistryObject<Block> RUSTY_ADVANCED_FRAME = registerBlock("rusty_advanced_frame",
            () -> new RustyAdvancedFrame(AbstractBlock.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()), "vintage");

    //Registers blocks
    private static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block, String tab) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        registerBlockItem(name, registeredBlock, tab);
        return registeredBlock;
    }

    private static <T extends Block>RegistryObject<T> registerBlockNoItem(String name, Supplier<T> block) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        return registeredBlock;
    }

    //Registers block items
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block, String tab) {
        ITEMS.register(name, ()-> new BlockItem(block.get(), properties(tab)));
    }

    public static Item.Properties properties(String tab) {
        switch (tab) {
            case "arbored":
                return new Item.Properties().tab(ModInventoryTab.ARBORED_TAB);
            case "eroded":
                return new Item.Properties().tab(ModInventoryTab.ERODED_TAB);
            case "vintage":
                return new Item.Properties().tab(ModInventoryTab.VINTAGE_TAB);
            case "expanded":
                return new Item.Properties().tab(ModInventoryTab.EXPANDED_TAB);
            default:
                return null;
        }
    }
}
