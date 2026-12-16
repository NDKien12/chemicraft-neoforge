package net.ndkien.chemicraft.procedures;

import net.ndkien.chemicraft.ChemicraftMod;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

public class NuclearExplosionBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		if (Mth.nextInt(RandomSource.create(), 1, (int) Math.pow(17 - (getPropertyByName(blockstate, "strength") instanceof IntegerProperty _getip1 ? blockstate.getValue(_getip1) : -1), 3)) == 1) {
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, (y - 1), z, 8, Level.ExplosionInteraction.TNT);
		}
		ChemicraftMod.queueServerWork(10, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		});
	}

	private static Property<?> getPropertyByName(BlockState state, String name) {
		for (Property<?> property : state.getProperties()) {
			if (property.getName().equals(name)) {
				return property;
			}
		}
		return null;
	}
}