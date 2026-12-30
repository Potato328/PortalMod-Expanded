package com.potato328.portalmodexpanded.mixin.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.potato328.portalmodexpanded.common.util.ISectionedCreativeScreen;
import com.potato328.portalmodexpanded.common.util.SectionedItemGroup;
import net.minecraft.client.audio.SimpleSound;
import net.minecraft.client.gui.DisplayEffectsScreen;
import net.minecraft.client.gui.screen.inventory.CreativeScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeScreen.class)
public abstract class CreativeScreenMixin extends DisplayEffectsScreen<CreativeScreen.CreativeContainer> implements ISectionedCreativeScreen {

    @Shadow private static int selectedTab;
    @Shadow private float scrollOffs;

    public CreativeScreenMixin(CreativeScreen.CreativeContainer container, PlayerInventory inv, ITextComponent title) {
        super(container, inv, title);
    }

    @Override
    public int getTopVisibleRow() {
        int totalRows = (this.menu.items.size() + 8) / 9;
        int scrollableRows = Math.max(0, totalRows - 5);
        return Math.max(0, (int) ((double) (this.scrollOffs * (float) scrollableRows) + 0.5D));
    }

    @Inject(method = "renderBg", at = @At("TAIL"))
    private void portalmodexpanded$renderBanners(MatrixStack matrix, float partialTicks, int mouseX, int mouseY, CallbackInfo ci) {
        ItemGroup tab = ItemGroup.TABS[selectedTab];
        if(!(tab instanceof SectionedItemGroup)) return;

        SectionedItemGroup sectionedTab = (SectionedItemGroup) tab;
        int topRow = getTopVisibleRow();

        for(int i = 0; i < 5; i++) {
            int row = topRow + i;
            SectionedItemGroup.TabSection section = sectionedTab.getHeaders().get(row);

            if(section != null) {
                int x = this.leftPos + 8;
                int y = this.topPos + 17 + (i * 18);
                boolean isHovered = mouseX >= x && mouseX < x + 162 && mouseY >= y && mouseY < y + 18;
                int frame = section.getCurrentFrame(isHovered);
                int vOffset = frame * 18;
                int texHeight = 18 * section.frameCount;

                this.minecraft.getTextureManager().bind(section.bannerTexture);
                blit(matrix, x, y, 0, vOffset, 162, 18, 162, texHeight);

                this.font.drawShadow(matrix, section.title, x + 6, y + 5, 0xFFFFFF);
            }
        }
    }

    @Inject(method = "mouseClicked(DDI)Z", at = @At("HEAD"), cancellable = true)
    private void portalmodexpanded$sectionCollaspe(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (button != 0) return;

        ItemGroup group = ItemGroup.TABS[selectedTab];
        if (!(group instanceof SectionedItemGroup)) return;

        SectionedItemGroup sectionedTab = (SectionedItemGroup) group;

        double x = mouseX - (this.leftPos + 8);
        if(x < 0 || x >= 162) return;
        double y = mouseY - (this.topPos + 17);
        if(y < 0 || y >= 90) return;

        int visibleRow = (int) (y / 18);
        int row = getTopVisibleRow() + visibleRow;

        SectionedItemGroup.TabSection section = sectionedTab.getHeaders().get(row);
        if(section != null) {
            section.collapsed = !section.collapsed;
            sectionedTab.fillItemList(this.menu.items);

            int newRows = (this.menu.items.size() + 8) / 9;
            if(newRows <= 5) this.scrollOffs = 0.0F;
            this.menu.scrollTo(this.scrollOffs);
            this.minecraft.getSoundManager().play(SimpleSound.forUI(SoundEvents.UI_BUTTON_CLICK, 1.0F));

            cir.setReturnValue(true);
        }
    }

}
