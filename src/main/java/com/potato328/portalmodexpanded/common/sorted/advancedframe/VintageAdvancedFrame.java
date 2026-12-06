package com.potato328.portalmodexpanded.common.sorted.advancedframe;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.properties.AttachFace;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.shapes.ISelectionContext;
import net.minecraft.util.math.shapes.VoxelShape;
import net.minecraft.util.math.shapes.VoxelShapes;
import net.minecraft.world.IBlockReader;
import org.lex.apertureprops.block.AdvancedFrameBlock;
import org.lex.apertureprops.registry.ModBlocks;

public class VintageAdvancedFrame extends AdvancedFrameBlock {

    public VintageAdvancedFrame(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, IBlockReader world, BlockPos pos, ISelectionContext context) {
        Direction facing = state.getValue(FACING);
        AttachFace face = state.getValue(FACE);

        if (context.getEntity() instanceof PlayerEntity) {
            PlayerEntity p = (PlayerEntity) context.getEntity();
            net.minecraft.item.Item mainHand = p.getMainHandItem().getItem();
            net.minecraft.item.Item offHand = p.getOffhandItem().getItem();

            boolean holdsValidFrame =
                    mainHand == ModBlocks.ADVANCED_FRAME.get().asItem() ||
                            mainHand == ModBlocks.BARRED_ADVANCED_FRAME.get().asItem() ||
                            mainHand == ModBlocks.INSULATED_ADVANCED_FRAME.get().asItem() ||
                            mainHand == ModBlocks.MESHED_ADVANCED_FRAME.get().asItem() ||
                            offHand == ModBlocks.ADVANCED_FRAME.get().asItem() ||
                            offHand == ModBlocks.BARRED_ADVANCED_FRAME.get().asItem() ||
                            offHand == ModBlocks.INSULATED_ADVANCED_FRAME.get().asItem() ||
                            offHand == ModBlocks.MESHED_ADVANCED_FRAME.get().asItem();

            if (holdsValidFrame) {
                return calculateShape(face, facing, 0, 0, 14, 16, 16, 16);
            }
        }

        return frameShape(state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, IBlockReader world, BlockPos pos, ISelectionContext context) {
        return frameShape(state);
    }

    protected VoxelShape frameShape(BlockState state) {
        Direction facing = state.getValue(FACING);
        AttachFace face = state.getValue(FACE);
        FrameState frameState = state.getValue(STATE);

        VoxelShape leftBar = calculateShape(face, facing, 0, 0, 14, 2, 16, 16);
        VoxelShape rightBar = calculateShape(face, facing, 14, 0, 14, 16, 16, 16);
        VoxelShape bottomBar = calculateShape(face, facing, 0, 0, 14, 16, 1, 16);
        VoxelShape topBar = calculateShape(face, facing, 0, 15, 14, 16, 16, 16);

        VoxelShape solidPlate = calculateShape(face, facing, 0, 0, 14.5, 16, 16, 15.5);

        switch (frameState) {
            case TOP:
                return VoxelShapes.or(leftBar, rightBar, topBar, solidPlate);
            case BOTTOM:
                return VoxelShapes.or(leftBar, rightBar, bottomBar, solidPlate);
            case TOP_LEFT:
                return VoxelShapes.or(leftBar, topBar, solidPlate);
            case TOP_RIGHT:
                return VoxelShapes.or(rightBar, topBar, solidPlate);
            case BOTTOM_LEFT:
                return VoxelShapes.or(leftBar, bottomBar, solidPlate);
            case BOTTOM_RIGHT:
                return VoxelShapes.or(rightBar, bottomBar, solidPlate);
            default:
                return VoxelShapes.or(leftBar, rightBar, bottomBar, topBar, solidPlate);
        }
    }

    private VoxelShape calculateShape(AttachFace face, Direction facing, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double x1 = minX / 16D; double y1 = minY / 16D; double z1 = minZ / 16D;
        double x2 = maxX / 16D; double y2 = maxY / 16D; double z2 = maxZ / 16D;

        double rX1, rY1, rZ1, rX2, rY2, rZ2;
        if (face == AttachFace.WALL) {
            rX1 = x1; rY1 = y1; rZ1 = z1;
            rX2 = x2; rY2 = y2; rZ2 = z2;
        } else if (face == AttachFace.FLOOR) {
            rX1 = x1; rY1 = 1 - z2; rZ1 = y1;
            rX2 = x2; rY2 = 1 - z1; rZ2 = y2;
        } else {
            rX1 = x1; rY1 = z1; rZ1 = 1 - y1;
            rX2 = x2; rY2 = z2; rZ2 = 1 - y2;
        }

        switch (facing) {
            case SOUTH:
                return VoxelShapes.box(1 - rX2, rY1, 1 - rZ2, 1 - rX1, rY2, 1 - rZ1);
            case WEST:
                return VoxelShapes.box(rZ1, rY1, 1 - rX2, rZ2, rY2, 1 - rX1);
            case EAST:
                return VoxelShapes.box(1 - rZ2, rY1, rX1, 1 - rZ1, rY2, rX2);
            case NORTH:
            default:
                return VoxelShapes.box(rX1, rY1, rZ1, rX2, rY2, rZ2);
        }
    }
}
