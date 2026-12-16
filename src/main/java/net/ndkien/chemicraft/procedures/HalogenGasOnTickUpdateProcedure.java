package net.ndkien.chemicraft.procedures;

import net.ndkien.chemicraft.init.ChemicraftModBlocks;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.core.BlockPos;

public class HalogenGasOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		double dx = 0;
		double dy = 0;
		double dz = 0;
		dx = Mth.nextInt(RandomSource.create(), -1, 1);
		dy = Mth.nextInt(RandomSource.create(), -1, 1);
		dz = Mth.nextInt(RandomSource.create(), -1, 1);
		if (!world.getBlockState(BlockPos.containing(x + dx, y + dy, z + dz)).canOcclude() && !((world.getBlockState(BlockPos.containing(x + dx, y + dy, z + dz))).getBlock() == ChemicraftModBlocks.HALOGEN_GAS.get())) {
			if ((getPropertyByName(blockstate, "strength") instanceof IntegerProperty _getip7 ? blockstate.getValue(_getip7) : -1) > 0) {
				world.setBlock(BlockPos.containing(x + dx, y + dy, z + dz), ChemicraftModBlocks.HALOGEN_GAS.get().defaultBlockState(), 3);
				{
					int _value = (getPropertyByName(blockstate, "strength") instanceof IntegerProperty _getip10 ? blockstate.getValue(_getip10) : -1) - 2;
					BlockPos _pos = BlockPos.containing(x + dx, y + dy, z + dz);
					BlockState _bs = world.getBlockState(_pos);
					if (_bs.getBlock().getStateDefinition().getProperty("strength") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
						world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
				}
			}
		}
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