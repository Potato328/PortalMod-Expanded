package com.potato328.portalmodexpanded.common.sorted.walldebris;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.StateContainer;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Direction;
import net.minecraft.util.Hand;
import net.minecraft.util.Tuple;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.shapes.ISelectionContext;
import net.minecraft.util.math.shapes.VoxelShape;
import net.minecraft.util.math.shapes.VoxelShapes;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.portalmod.common.blocks.OmnidirectionalQuadBlock;
import net.portalmod.common.items.WrenchItem;
import net.portalmod.common.sorted.button.QuadBlockCorner;
import net.portalmod.common.sorted.portal.OrthonormalBasis;
import net.portalmod.core.math.BiHashMap;
import net.portalmod.core.math.Mat4;
import net.portalmod.core.math.Vec3;
import net.portalmod.core.math.VoxelShapeGroup;

import java.util.HashMap;
import java.util.Map;

public class WallDebrisBlock extends OmnidirectionalQuadBlock {

    public static final IntegerProperty TYPE = IntegerProperty.create("type", 0, 4);

    private static final BiHashMap<String, QuadBlockCorner, VoxelShapeGroup> SHAPE = new BiHashMap<>();

    private static final Map<BlockState, VoxelShape> CACHE = new HashMap<>();

    public WallDebrisBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(stateDefinition.any()
                .setValue(FACING, Direction.UP)
                .setValue(CORNER, QuadBlockCorner.UP_LEFT)
                .setValue(DIRECTION, Direction.NORTH)
                .setValue(TYPE, 0));
        this.getDebrisShape(stateDefinition.any());
    }

    @Override
    protected void createBlockStateDefinition(StateContainer.Builder<Block, BlockState> builder) {
        builder.add(FACING, CORNER, DIRECTION, TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState state, IBlockReader level, BlockPos pos, ISelectionContext context) {
        VoxelShape shape = this.getShapeGroup(state).getShape();
        return shape != null ? shape : VoxelShapes.empty();
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, IBlockReader level, BlockPos pos, ISelectionContext context) {
        return this.getShape(state, level, pos, context);
    }

    private VoxelShapeGroup getShapeGroup(BlockState state) {
        return SHAPE.get(state.getValue(FACING) + " " + state.getValue(DIRECTION), state.getValue(CORNER));
    }

    private void getDebrisShape(BlockState state) {

        VoxelShapeGroup.Builder debrisShapeUnbuilt = new VoxelShapeGroup.Builder().add(0, 0, 12, 16, 16, 16);


        VoxelShapeGroup debrisShape = debrisShapeUnbuilt.build();

        for (Direction direction : Direction.values()) {
            if (direction.getAxis() == Direction.Axis.Y)
                continue;

            for (Direction facing : Direction.values()) {
                for (QuadBlockCorner corner : QuadBlockCorner.values()) {
                    Tuple<Direction, Direction> directions = placementDirectionsFromFacingAndDirection(facing, direction);
                    Direction a = directions.getA();
                    Direction b = directions.getB();
                    int x = QuadBlockCorner.DOWN_RIGHT.getX() - QuadBlockCorner.DOWN_LEFT.getX();
                    int y = QuadBlockCorner.UP_LEFT.getY() - QuadBlockCorner.DOWN_LEFT.getY();

                    if (facing.getAxisDirection() == Direction.AxisDirection.NEGATIVE)
                        x *= -1;
                    if (x < 0)
                        a = a.getOpposite();
                    if (y < 0)
                        b = b.getOpposite();

                    Vec3 up = new Vec3(b);
                    Vec3 right = new Vec3(a);
                    Mat4 matrix = new OrthonormalBasis(right, up).getChangeOfBasisFromCanonicalMatrix();

                    Mat4 am = Mat4.identity()
                            .translate(.5, .5, .5)
                            .mul(matrix)
                            .translate(-.5, -.5, -.5);

                    SHAPE.put(facing + " " + direction, corner, debrisShape.clone().transform(am));
                }

            }
        }
    }

    @Override
    public ActionResultType use(BlockState state, World level, BlockPos pos, PlayerEntity player, Hand hand, BlockRayTraceResult result) {

        Block block = state.getBlock();
        if (!(block instanceof WallDebrisBlock))
            return ActionResultType.PASS;

        BlockState cycle;

        if (player.getItemInHand(hand).getItem() instanceof WrenchItem) {
            cycle = state.cycle(TYPE);
            WrenchItem.playUseSound(level, result.getLocation());
            level.setBlockAndUpdate(pos, cycle);
            return ActionResultType.SUCCESS;
        }

        return ActionResultType.PASS;
    }
}
