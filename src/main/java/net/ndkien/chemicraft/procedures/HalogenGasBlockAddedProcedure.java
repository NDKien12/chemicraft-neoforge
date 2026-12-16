package net.ndkien.chemicraft.procedures;

import net.ndkien.chemicraft.ChemicraftMod;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

public class HalogenGasBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double dx = 0;
		double dy = 0;
		double dz = 0;
		ChemicraftMod.queueServerWork(Mth.nextInt(RandomSource.create(), 2, 18), () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		});
	}
}