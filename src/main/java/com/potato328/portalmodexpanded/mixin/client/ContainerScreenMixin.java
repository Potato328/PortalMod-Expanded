package com.potato328.portalmodexpanded.mixin.client;

import com.potato328.portalmodexpanded.common.util.ISectionedCreativeScreen;
import com.potato328.portalmodexpanded.common.util.SectionedItemGroup;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.gui.screen.inventory.CreativeScreen;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ContainerScreen.class)
public abstract class ContainerScreenMixin {

    @Inject(method = "isHovering(Lnet/minecraft/inventory/container/Slot;DD)Z", at = @At("HEAD"), cancellable = true)
    private void portalmodexpanded$slotHoverOverride(Slot slot, double x, double y, CallbackInfoReturnable<Boolean> cir) {
        CreativeScreen screen = (CreativeScreen) (Object) this;
        int selectedTab = screen.getSelectedTab();
        if (selectedTab < 0 || selectedTab >= ItemGroup.TABS.length) return;
        ItemGroup group = ItemGroup.TABS[selectedTab];
        if (!(group instanceof SectionedItemGroup)) return;

        if(slot.getSlotIndex() >= 0 && slot.getSlotIndex() < 45 && slot.y >= 18 && slot.y < 108) {
            int visibleRow = slot.getSlotIndex() / 9;
            int row = ((ISectionedCreativeScreen) screen).getTopVisibleRow() + visibleRow;

            if(((SectionedItemGroup) group).getHeaders().containsKey(row)) {
                cir.setReturnValue(false);
            }
        }
    }
}
