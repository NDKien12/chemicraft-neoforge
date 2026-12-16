package net.ndkien.chemicraft.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class SmokeDetectorEmittedRedstonePowerProcedure {
	public static double execute(LevelAccessor world, double x, double y, double z) {
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		double power = 0;
		sx = -3;
		power = 0;
		found = false;
		for (int _i1 = 0; _i1 < 6; _i1++) {
			sy = -3;
			for (int _i2 = 0; _i2 < 6; _i2++) {
				sz = -3;
				for (int _i3 = 0; _i3 < 6; _i3++) {
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.TORCH || (world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.SOUL_TORCH
							|| (world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.COPPER_TORCH) {
						found = true;
						power = 1;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.CANDLE) {
						found = true;
						power = 2;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.FIRE) {
						found = true;
						power = 3;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.SOUL_FIRE) {
						found = true;
						power = 4;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.CAMPFIRE) {
						found = true;
						power = 5;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.SOUL_CAMPFIRE) {
						found = true;
						power = 6;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.CAMPFIRE && (world.getBlockState(BlockPos.containing(x + sx, (y + sy) - 1, z + sz))).getBlock() == Blocks.HAY_BLOCK) {
						found = true;
						power = 7;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.LAVA_CAULDRON) {
						found = true;
						power = 8;
					}
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == Blocks.LAVA) {
						found = true;
						power = 9;
					}
					sz = sz + 1;
				}
				sy = sy + 1;
			}
			sx = sx + 1;
		}
		return power;
	}
}