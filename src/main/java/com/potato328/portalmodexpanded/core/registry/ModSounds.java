package com.potato328.portalmodexpanded.core.registry;

import com.potato328.portalmodexpanded.PortalModExpanded;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, PortalModExpanded.modid);

    private ModSounds() {}

    public static final RegistryObject<SoundEvent> VINTAGE_DOOR_CLOSE = register("block.vintage_chamber_door.close");
    public static final RegistryObject<SoundEvent> VINTAGE_DOOR_OPEN = register("block.vintage_chamber_door.open");

    public static final RegistryObject<SoundEvent> VINTAGE_DROPPER_CLOSE = register("block.vintage_cube_dropper.close");
    public static final RegistryObject<SoundEvent> VINTAGE_DROPPER_OPEN = register("block.vintage_cube_dropper.open");

    public static final RegistryObject<SoundEvent> VINTAGE_BUTTON_PRESS = register("block.vintage_standing_button.press");
    public static final RegistryObject<SoundEvent> VINTAGE_BUTTON_DEPRESS = register("block.vintage_standing_button.depress");
    public static final RegistryObject<SoundEvent> VINTAGE_SUPER_BUTTON_PRESS = register("block.vintage_super_button.press");
    public static final RegistryObject<SoundEvent> VINTAGE_SUPER_BUTTON_DEPRESS = register("block.vintage_super_button.depress");

    private static RegistryObject<SoundEvent> register(String id) {
        return SOUNDS.register(id, () -> new SoundEvent(new ResourceLocation(PortalModExpanded.modid, id)));
    }
}
