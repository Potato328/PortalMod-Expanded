package com.potato328.portalmodexpanded.core.event;

import com.potato328.portalmodexpanded.core.registry.APModBlocks;
import com.potato328.portalmodexpanded.core.registry.ModBlocks;
import com.potato328.portalmodexpanded.core.registry.NoAPModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class EventHandler {

    @SubscribeEvent
    public void onMissingMappings(RegistryEvent.MissingMappings<Block> event) {
        System.out.println("[PortalModExpanded] Missing Mappings Found!");
        for (RegistryEvent.MissingMappings.Mapping<Block> mapping : event.getAllMappings()) {
            if (mapping != null) {

                System.out.println("[PortalModExpanded] Fixing Missing Mappings");

                //Update Remapping

                if (mapping.key.getPath().equals("arbored_blackplate_slab_1")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_2")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_3")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_4")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_5")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_6")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_7")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_8")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_slab_9")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_SLAB.get();
                    mapping.remap(block);
                }

                if (mapping.key.getPath().equals("arbored_blackplate_platform_1")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_2")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_3")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_4")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_5")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_6")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_7")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_8")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }
                if (mapping.key.getPath().equals("arbored_blackplate_platform_9")) {
                    Block block = ModBlocks.ARBORED_BLACKPLATE_PLATFORM.get();
                    mapping.remap(block);
                }

                //Swap between ApertureProps multipanel blocks and PortalMod panel blocks
                if(ModList.get().isLoaded("apertureprops")) {
                    if (mapping.key.getPath().equals("arbored_blackplate")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }

                    if (mapping.key.getPath().equals("arbored_blackplate_1")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_2")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_3")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_4")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_5")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_6")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_7")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_8")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_9")) {
                        Block block = APModBlocks.ARBORED_BLACKPLATE_MULTI.get();
                        mapping.remap(block);
                    }
                } else {
                    if (mapping.key.getPath().equals("arbored_blackplate_multi")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }

                    if (mapping.key.getPath().equals("arbored_blackplate_1")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_2")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_3")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_4")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_5")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_6")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_7")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_8")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                    if (mapping.key.getPath().equals("arbored_blackplate_9")) {
                        Block block = NoAPModBlocks.ARBORED_BLACKPLATE.get();
                        mapping.remap(block);
                    }
                }


            }

        }
    }


}

