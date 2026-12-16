package net.ndkien.chemicraft.procedures;

import net.ndkien.chemicraft.init.ChemicraftModBlocks;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class NuclearBombEntityFallsOnTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y, z), ChemicraftModBlocks.NUCLEAR_EXPLOSION.get().defaultBlockState(), 3);
	}
}