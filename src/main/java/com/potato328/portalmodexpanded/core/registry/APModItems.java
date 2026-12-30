package com.potato328.portalmodexpanded.core.registry;

import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.portalmod.common.items.PanelBlockItem;
import net.portalmod.common.sorted.antline.AntlineBlockItem;

public class APModItems {

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "portalmodexpanded");

    public static final RegistryObject<Item> VINTAGE_ANTLINE = ITEMS.register("vintage_antline", () -> new AntlineBlockItem(ModBlocks.VINTAGE_ANTLINE.get(), properties()));

    public static final RegistryObject<Item> ARBORED_BLACKPLATE_AP = ITEMS.register("arbored_blackplate", () -> new PanelBlockItem(APModBlocks.ARBORED_BLACKPLATE_MULTI.get(), properties()));

    public static final RegistryObject<Item> ICON = registerItemNoTab("icon");

    public static RegistryObject<Item> registerItemNoTab(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    public static Item.Properties properties() {
        return new Item.Properties();
    }
}
