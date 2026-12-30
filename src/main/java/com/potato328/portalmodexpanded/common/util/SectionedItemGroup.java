package com.potato328.portalmodexpanded.common.util;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class SectionedItemGroup extends ItemGroup {

    public SectionedItemGroup(String label) {
        super(label);
    }

    public static class TabSection {
        public final ITextComponent title;
        public final ResourceLocation bannerTexture;
        public final List<ItemStack> items = new ArrayList<>();
        public boolean collapsed = false;
        public final int frameCount;
        public final float frameDuration;
        public float animTicks = 0.0F;
        public long lastRender = -1L;

        public TabSection(ITextComponent title, ResourceLocation bannerTexture, int frameCount, float frameDuration) {
            this.title = title;
            this.bannerTexture = bannerTexture;
            this.frameCount = Math.max(1, frameCount);
            this.frameDuration = Math.max(0.1F, frameDuration);
        }

        public int getCurrentFrame(boolean isHovered) {
            long now = System.nanoTime();
            if(lastRender != -1L && isHovered && frameCount > 1) {
                float ticks = (now - lastRender) / 50000000.0F;
                animTicks = (animTicks + ticks) % (frameCount * frameDuration);
            }
            lastRender = now;
            return (int) (animTicks / frameDuration) & frameCount;
        }
    }

    private final List<TabSection> sections = new ArrayList<>();
    private final Map<Integer, TabSection> headers = new HashMap<>();

    public TabSection addSection(String key, ResourceLocation bannerTexture, int frameCount, float frameDuration) {
        TabSection section = new TabSection(new TranslationTextComponent(key), bannerTexture, frameCount, frameDuration);
        sections.add(section);
        return section;
    }

    public Map<Integer, TabSection> getHeaders() {
        return headers;
    }

    public List<TabSection> getSections() {
        return sections;
    }

    @Override
    public void fillItemList(NonNullList<ItemStack> list) {
        list.clear();
        headers.clear();

        for(TabSection section : sections) {
            int header = list.size() / 9;
            headers.put(header, section);

            for(int i = 0; i < 9; i++) {
                list.add(ItemStack.EMPTY);
            }

            if(section.collapsed) continue;
            list.addAll(section.items);

            int remainder = list.size() % 9;
            if(remainder != 0) {
                int padding = 9 - remainder;
                for(int i = 0; i < padding; i++) {
                    list.add(ItemStack.EMPTY);
                }
            }
        }
    }
}
