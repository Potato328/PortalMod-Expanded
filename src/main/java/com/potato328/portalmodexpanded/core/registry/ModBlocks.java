package com.potato328.portalmodexpanded.core.registry;

import com.potato328.portalmodexpanded.common.block.DebrisBlock;
import com.potato328.portalmodexpanded.common.block.DebrisTileBlock;
import com.potato328.portalmodexpanded.common.block.TileFrameBlock;
import com.potato328.portalmodexpanded.common.sorted.autoportal.P1AutoPortalBlock;
import com.potato328.portalmodexpanded.common.sorted.autoportal.SingleAutoPortalBlock;
import com.potato328.portalmodexpanded.common.sorted.button.VintageStandingButton;
import com.potato328.portalmodexpanded.common.sorted.button.VintageSuperButton;
import com.potato328.portalmodexpanded.common.sorted.chamberdoor.VintageChamberDoor;
import com.potato328.portalmodexpanded.common.sorted.chamberlight.SingleChamberLightBlock;
import com.potato328.portalmodexpanded.common.sorted.cubedropper.VintageCubeDropperBlock;
import com.potato328.portalmodexpanded.common.sorted.fizzler.VintageFizzlerEmitterBlock;
import com.potato328.portalmodexpanded.common.sorted.walldebris.WallDebrisBlock;
import net.minecraft.block.*;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.portalmod.common.blocks.FrameBlock;
import net.portalmod.common.sorted.antline.AntlineBlock;
import net.portalmod.common.sorted.antline.indicator.AntlineIndicatorBlock;
import net.portalmod.common.sorted.button.StandingButtonBlock;
import net.portalmod.common.sorted.button.SuperButtonBlock;
import net.portalmod.common.sorted.cubedropper.CubeDropperBlock;
import net.portalmod.common.sorted.door.ChamberDoorBlock;
import net.portalmod.common.sorted.fizzler.FizzlerFieldBlock;
import net.portalmod.common.sorted.panel.PanelBlock;
import net.portalmod.common.sorted.platform.PlatformBlock;
import org.lex.apertureprops.multipanel.MultiPanelBlock;

import java.util.function.Supplier;

import static com.potato328.portalmodexpanded.PortalModExpanded.modid;
import static net.portalmod.core.init.BlockInit.TESTING_ELEMENT;
import static net.portalmod.core.init.BlockInit.stoneCopy;

public class ModBlocks {

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, modid);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, modid);

    //Arbored Blocks
    public static final RegistryObject<Block> ARBORED_BLACKPLATE_TILES = registerBlock("arbored_blackplate_tiles", () -> new Block(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> ARBORED_BLACKPLATE_SLAB = registerBlock("arbored_blackplate_slab", () -> new SlabBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_BLACKPLATE_PLATFORM = registerBlock("arbored_blackplate_platform", () -> new PlatformBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> DIRTY_BLACKPLATE = registerBlock("dirty_blackplate", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> DIRTY_BLACKPLATE_1 = registerBlock("dirty_blackplate_1", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> DIRTY_BLACKPLATE_2 = registerBlock("dirty_blackplate_2", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> DIRTY_BLACKPLATE_3 = registerBlock("dirty_blackplate_3", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> WALL_DEBRIS = registerBlock("wall_debris", () -> new WallDebrisBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE).noOcclusion()));
    public static final RegistryObject<Block> DIRTY_LUNECAST = registerBlock("dirty_lunecast", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.WHITE_CONCRETE)));
    public static final RegistryObject<Block> DIRTY_LUNECAST_2 = registerBlock("dirty_lunecast_2", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.WHITE_CONCRETE)));
    public static final RegistryObject<Block> RUSTY_BLOCK = registerBlock("rusty_block", () -> new Block(AbstractBlock.Properties.copy(Blocks.STONE)));
    public static final RegistryObject<Block> DEBRIS = registerBlock("debris", () -> new DebrisBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));
    public static final RegistryObject<Block> TILE_DEBRIS = registerBlock("tile_debris", () -> new DebrisTileBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));
    //Arbored Testing Elements
    public static final RegistryObject<Block> ARBORED_CUBE_DROPPER = registerBlock("arbored_cube_dropper", () -> new CubeDropperBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_CHAMBER_DOOR = registerBlock("arbored_chamber_door", () -> new ChamberDoorBlock(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_SUPER_BUTTON = registerBlock("arbored_super_button", () -> new SuperButtonBlock(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_SUPER_BUTTON2 = registerBlock("arbored_super_button2", () -> new SuperButtonBlock(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_STANDING_BUTTON = registerBlock("arbored_standing_button", () -> new StandingButtonBlock(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> ARBORED_CHAMBER_DOOR_P1 = registerBlock("arbored_chamber_door_p1", () -> new ChamberDoorBlock(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion()));

    public static final RegistryObject<Block> FRAME_TILES = registerBlock("frame_tiles", () -> new TileFrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), false));
    public static final RegistryObject<Block> FRAME_TILES_1 = registerBlock("frame_tiles_1", () -> new TileFrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), true));
    public static final RegistryObject<Block> FRAME_TILES_2 = registerBlock("frame_tiles_2", () -> new TileFrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), true));
    public static final RegistryObject<Block> FRAME_TILES_3 = registerBlock("frame_tiles_3", () -> new TileFrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), true));
    public static final RegistryObject<Block> FRAME_TILES_4 = registerBlock("frame_tiles_4", () -> new TileFrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), true));
    public static final RegistryObject<Block> PANEL_TILE = registerBlock("panel_tile", () -> new FrameBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion(), true));


    //P1 Blocks
    public static final RegistryObject<Block> ERODED_LUNECAST_P1 = registerBlock("eroded_lunecast_p1", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.WHITE_CONCRETE)));
    public static final RegistryObject<Block> ERODED_LUNECAST_P1_COLD = registerBlock("eroded_lunecast_p1_cold", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.WHITE_CONCRETE)));
    public static final RegistryObject<Block> ERODED_LUNECAST_P1_WARM = registerBlock("eroded_lunecast_p1_warm", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.WHITE_CONCRETE)));

    public static final RegistryObject<Block> ERODED_BLACKPLATE_P1 = registerBlock("eroded_blackplate_p1", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> ERODED_BLACKPLATE_P1_SLAB = registerBlock("eroded_blackplate_p1_slab", () -> new SlabBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));


    //P1 Testing Elements
    //public static final RegistryObject<Block> ERODED_FIZZLER_EMITTER = registerBlock("eroded_fizzler_emitter", () -> new ErodedFizzlerEmitterBlock(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion().lightLevel(blockState -> blockState.getValue(FizzlerEmitterBlock.ACTIVE) ? 10 : 0)));
    //public static final RegistryObject<Block> ERODED_FIZZLER_FIELD = registerBlockNoItem("eroded_fizzler_field", () -> new FizzlerFieldBlock(AbstractBlock.Properties.copy(Blocks.AIR).noOcclusion().strength(-1.0F,3600000.0F).noDrops().lightLevel(blockState -> 10)));
    public static final RegistryObject<Block> ERODED_CHAMBER_DOOR = registerBlock("eroded_chamber_door", () -> new ChamberDoorBlock(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion()));

    public static final RegistryObject<Block> ERODED_SUPER_BUTTON = registerBlock("eroded_super_button", () -> new SuperButtonBlock(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> P1_AUTO_PORTAL = registerBlock("p1_auto_portal", () -> new P1AutoPortalBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));

    //Vintage Testing Elements
    public static final RegistryObject<Block> VINTAGE_FIZZLER_FIELD = registerBlockNoItem("vintage_fizzler_field", () -> new FizzlerFieldBlock(AbstractBlock.Properties.copy(Blocks.AIR).noOcclusion().strength(-1.0F,3600000.0F).noDrops().lightLevel(blockState -> 10)));
    public static final RegistryObject<Block> VINTAGE_FIZZLER_EMITTER = registerBlock("vintage_fizzler_emitter", () -> new VintageFizzlerEmitterBlock(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion().lightLevel(blockState -> blockState.getValue(VintageFizzlerEmitterBlock.ACTIVE) ? 10 : 0)));
    public static final RegistryObject<Block> VINTAGE_ANTLINE = registerBlockNoItem("vintage_antline", () -> new AntlineBlock(AbstractBlock.Properties.of(TESTING_ELEMENT, MaterialColor.COLOR_LIGHT_BLUE).lightLevel(i -> 2).noCollission().instabreak()));
    public static final RegistryObject<Block> VINTAGE_SUPER_BUTTON = registerBlock("vintage_super_button", () -> new VintageSuperButton(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> VINTAGE_STANDING_BUTTON = registerBlock("vintage_standing_button", () -> new VintageStandingButton(stoneCopy(MaterialColor.COLOR_RED).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> VINTAGE_CHAMBER_DOOR = registerBlock("vintage_chamber_door", () -> new VintageChamberDoor(stoneCopy(MaterialColor.COLOR_BLACK).sound(SoundType.STONE).noOcclusion()));
    public static final RegistryObject<Block> VINTAGE_CUBE_DROPPER = registerBlock("vintage_cube_dropper", () -> new VintageCubeDropperBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));
    public static final RegistryObject<Block> VINTAGE_ANTLINE_INDICATOR = registerBlock("vintage_antline_indicator", () -> new AntlineIndicatorBlock(AbstractBlock.Properties.of(TESTING_ELEMENT).noOcclusion().strength(1.0F).lightLevel(i -> 7)));

    public static final RegistryObject<Block> VINTAGE_BLACKPLATE_BLUE = registerBlock("vintage_blackplate_blue", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> VINTAGE_BLACKPLATE_PLYWOOD = registerBlock("vintage_blackplate_plywood", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> VINTAGE_BLACKPLATE_PLYWOOD_DARK = registerBlock("vintage_blackplate_plywood_dark", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> LIGHT_VINTAGE_BLACKPLATE = registerBlock("light_vintage_blackplate", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));
    public static final RegistryObject<Block> DARK_VINTAGE_BLACKPLATE = registerBlock("dark_vintage_blackplate", () -> new PanelBlock(AbstractBlock.Properties.copy(Blocks.BLACK_CONCRETE)));

    //Chamber Lights
    public static final RegistryObject<Block> SINGLE_CHAMBER_LIGHT_BLACKPLATE = registerBlockNoItem("single_chamber_light_blackplate", () -> new SingleChamberLightBlock(AbstractBlock.Properties.copy(Blocks.REDSTONE_LAMP).lightLevel(i -> i.getValue(SingleChamberLightBlock.ACTIVE) ? 15 : 0)));

    public static final RegistryObject<Block> SINGLE_AUTO_PORTAL = registerBlock("single_auto_portal", () -> new SingleAutoPortalBlock(AbstractBlock.Properties.copy(Blocks.STONE).noOcclusion()));

    //blocks for plaster
    public static final RegistryObject<Block> GLUE_BLOCK = registerBlockNoItem("glue_tiles", () -> new Block(AbstractBlock.Properties.copy(Blocks.TERRACOTTA)));
    public static final RegistryObject<Block> DIRTY_GLUE_BLOCK = registerBlockNoItem("dirty_glue_tiles", () -> new Block(AbstractBlock.Properties.copy(Blocks.TERRACOTTA)));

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
