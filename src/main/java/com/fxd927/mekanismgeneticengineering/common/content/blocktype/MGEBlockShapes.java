package com.fxd927.mekanismgeneticengineering.common.content.blocktype;

import mekanism.common.util.EnumUtils;
import mekanism.common.util.VoxelShapeUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MGEBlockShapes {

    private MGEBlockShapes() {
    }

    private static VoxelShape box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return Block.box(minX, minY, minZ, maxX, maxY, maxZ);
    }

    public static final VoxelShape[] STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];
    public static final VoxelShape[] NUCLEAR_ACID_CENTRIFUGE = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];
    public static final VoxelShape[] DROPS_REPRODUCER = new VoxelShape[EnumUtils.HORIZONTAL_DIRECTIONS.length];

    static {
        VoxelShapeUtils.setShape(VoxelShapeUtils.combine(
                box(0, 0, 0, 16, 4, 16), // base
                box(0, 12, 0, 16, 16, 16), // cap
                box(0, 4, 8, 16, 12, 15), // body
                box(4, 4, 15, 12, 12, 16), // portBack
                box(0, 4, 0, 1.5, 12, 1.5), // pillarLeft
                box(14.5, 4, 0, 16, 12, 1.5), // pillarRight
                box(1.5, 4, 1.75, 5.5, 5, 5.75), // tank1BandBottom
                box(1.5, 11, 1.75, 5.5, 12, 5.75), // tank1BandTop
                box(3, 8.5, 5.75, 4, 9.5, 8), // tank1Pipe
                box(6, 4, 1.75, 10, 5, 5.75), // tank2BandBottom
                box(6, 11, 1.75, 10, 12, 5.75), // tank2BandTop
                box(7.5, 8.5, 5.75, 8.5, 9.5, 8), // tank2Pipe
                box(10.5, 4, 1.75, 14.5, 5, 5.75), // tank3BandBottom
                box(10.5, 11, 1.75, 14.5, 12, 5.75), // tank3BandTop
                box(12, 8.5, 5.75, 13, 9.5, 8), // tank3Pipe
                box(1.75, 5, 2, 5.25, 11, 5.5), // tank1Glass
                box(6.25, 5, 2, 9.75, 11, 5.5), // tank2Glass
                box(10.75, 5, 2, 14.25, 11, 5.5) // tank3Glass
        ), STRUCTURAL_RESTORATION_SYNTHESIS_MACHINE);

        VoxelShapeUtils.setShape(VoxelShapeUtils.combine(
                box(0, 0, 0, 16, 3, 16), // base
                box(1, 3, 1, 15, 11, 15), // body
                box(4, 3, 15, 12, 11, 16), // portBack
                box(4, 11, 2, 12, 15, 10), // drum
                box(1.5, 11, 11, 5.5, 16, 15), // tankPhenol
                box(10.5, 11, 11, 14.5, 16, 15), // tankChloroform
                box(5.5, 12.5, 12.5, 7, 13.5, 13.5), // pipePhenolA
                box(6, 12.5, 10, 7, 13.5, 12.5), // pipePhenolB
                box(9, 12.5, 12.5, 10.5, 13.5, 13.5), // pipeChloroformA
                box(9, 12.5, 10, 10, 13.5, 12.5) // pipeChloroformB
        ), NUCLEAR_ACID_CENTRIFUGE);

        VoxelShapeUtils.setShape(VoxelShapeUtils.combine(
                box(0, 0, 0, 16, 4, 16), // base
                box(1, 4, 1, 15, 14, 15), // body
                box(4, 4, 0, 12, 12, 1), // portItemFront
                box(4, 4, 15, 12, 12, 16), // portEnergy
                box(4, 14, 4, 12, 28, 12), // dnaColumn
                box(1, 14, 1, 3, 28, 3), // pillarNW
                box(13, 14, 1, 15, 28, 3), // pillarNE
                box(1, 14, 13, 3, 28, 15), // pillarSW
                box(13, 14, 13, 15, 28, 15), // pillarSE
                box(1, 28, 1, 15, 30, 15), // topPlate
                box(0, 4, 4, 1, 12, 12), // portGasWest
                box(15, 4, 4, 16, 12, 12) // portGasEast
        ), DROPS_REPRODUCER);
    }
}
