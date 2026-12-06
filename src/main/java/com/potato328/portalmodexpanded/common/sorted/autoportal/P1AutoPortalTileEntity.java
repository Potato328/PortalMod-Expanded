package com.potato328.portalmodexpanded.common.sorted.autoportal;

import com.potato328.portalmodexpanded.core.registry.ModTileEntities;
import net.minecraft.tileentity.TileEntityType;
import net.portalmod.common.sorted.autoportal.AutoPortalTileEntity;

public class P1AutoPortalTileEntity extends AutoPortalTileEntity {

    public P1AutoPortalTileEntity(TileEntityType<?> type) {
        super(type);
    }
    public P1AutoPortalTileEntity() {
        this(ModTileEntities.P1_AUTOPORTAL.get());
    }
}
