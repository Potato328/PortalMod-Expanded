package com.potato328.portalmodexpanded.core.registry;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.portalmod.common.sorted.panel.PanelBlock;

import java.util.function.Supplier;

import static com.potato328.portalmodexpanded.PortalModExpanded.modid;

public class NoAPModBlocks {

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, modid);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, modid);



    public static final RegistryObject<Block> ARBORED_BLACKPLATE = registerBlockNoItem("arbored_blackplate", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion()));

    //Registers blocks
    private static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        registerBlockItem(name, registeredBlock);
        return registeredBlock;
    }

    private static <T extends Block>RegistryObject<T> registerBlockNoItem(String name, Supplier<T> block) {
        RegistryObject<T> registeredBlock = BLOCKS.register(name, block);
        return registeredBlock;
    }

    //Registers block items
    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ITEMS.register(name, ()-> new BlockItem(block.get(), properties()));
    }

    public static Item.Properties properties() {
        return new Item.Properties();
    }
}
