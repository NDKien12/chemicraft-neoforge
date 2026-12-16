package net.ndkien.chemicraft.procedures;

import net.ndkien.chemicraft.init.ChemicraftModBlocks;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

public class ElectricTowerOnTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, BlockState blockstate) {
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		if (world instanceof Level _level)
			_level.updateNeighborsAt(BlockPos.containing(x, y, z), _level.getBlockState(BlockPos.containing(x, y, z)).getBlock());
		sx = -8;
		found = false;
		for (int _i1 = 0; _i1 < 16; _i1++) {
			sy = -8;
			for (int _i2 = 0; _i2 < 16; _i2++) {
				sz = -8;
				for (int _i3 = 0; _i3 < 16; _i3++) {
					if ((world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz))).getBlock() == ChemicraftModBlocks.ELECTRIC_TOWER.get() && world.getBlockState(BlockPos.containing(x + sx, y + sy, z + sz)).getLightEmission(world,
							BlockPos.containing(x + sx, y + sy, z + sz)) < (getPropertyByName(blockstate, "power") instanceof IntegerProperty _getip5 ? blockstate.getValue(_getip5) : -1)) {
						{
							int _value = (getPropertyByName(blockstate, "power") instanceof IntegerProperty _getip7 ? blockstate.getValue(_getip7) : -1) - 1;
							BlockPos _pos = BlockPos.containing(x + sx, y + sy, z + sz);
							BlockState _bs = world.getBlockState(_pos);
							if (_bs.getBlock().getStateDefinition().getProperty("power") instanceof IntegerProperty _integerProp && _integerProp.getPossibleValues().contains(_value))
								world.setBlock(_pos, _bs.setValue(_integerProp, _value), 3);
						}
						found = true;
					}
					sz = sz + 1;
				}
				sy = sy + 1;
			}
			sx = sx + 1;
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