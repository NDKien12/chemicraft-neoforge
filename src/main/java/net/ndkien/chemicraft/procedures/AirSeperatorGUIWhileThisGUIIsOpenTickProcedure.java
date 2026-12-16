package net.ndkien.chemicraft.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.common.extensions.ILevelExtension;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.ndkien.chemicraft.init.ChemicraftModItems;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.Container;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

public class AirSeperatorGUIWhileThisGUIIsOpenTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() < 16
				&& itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() < 16
				&& itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() < 16
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == Items.GLASS_BOTTLE
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ChemicraftModItems.NITROGEN_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == ChemicraftModItems.OXYGEN_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == ChemicraftModItems.ARGON_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == ChemicraftModItems.CARBON_DIOXIDE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == ChemicraftModItems.NEON_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == ChemicraftModItems.KRYPTON_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(0, 1);
				}
			}
			if (Mth.nextInt(RandomSource.create(), 1, 100000) <= 78084) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = new ItemStack(ChemicraftModItems.NITROGEN_BOTTLE.get()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 1);
						_container.setItem(1, _setstack);
					}
				}
			} else {
				if (Mth.nextInt(RandomSource.create(), 1, 21916) <= 20946) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ChemicraftModItems.OXYGEN_BOTTLE.get()).copy();
							_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() + 1);
							_container.setItem(2, _setstack);
						}
					}
				} else {
					if (Mth.nextInt(RandomSource.create(), 1, 970) <= 934) {
						if (world instanceof ServerLevel _serverLevel) {
							BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
							if (_be instanceof Container _container) {
								ItemStack _setstack = new ItemStack(ChemicraftModItems.ARGON_BOTTLE.get()).copy();
								_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() + 1);
								_container.setItem(3, _setstack);
							}
						}
					} else {
						if (Mth.nextInt(RandomSource.create(), 1, 43) <= 41) {
							if (world instanceof ServerLevel _serverLevel) {
								BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
								if (_be instanceof Container _container) {
									ItemStack _setstack = new ItemStack(ChemicraftModItems.CARBON_DIOXIDE.get()).copy();
									_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() + 1);
									_container.setItem(4, _setstack);
								}
							}
						} else {
							if (Mth.nextInt(RandomSource.create(), 1, 2) <= 1) {
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										ItemStack _setstack = new ItemStack(ChemicraftModItems.NEON_BOTTLE.get()).copy();
										_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() + 1);
										_container.setItem(5, _setstack);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										ItemStack _setstack = new ItemStack(ChemicraftModItems.KRYPTON_BOTTLE.get()).copy();
										_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() + 1);
										_container.setItem(6, _setstack);
									}
								}
							}
						}
					}
				}
			}
		}
		if (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() < 16
				&& itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() < 16
				&& itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() < 16 && itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() < 16
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 0).copy()).getItem() == ChemicraftModItems.BOTTLE_OF_NATURAL_GAS.get()
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == ChemicraftModItems.METHANE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == ChemicraftModItems.ETHANE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == ChemicraftModItems.PROPANE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == ChemicraftModItems.NITROGEN_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == ChemicraftModItems.CARBON_DIOXIDE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).copy()).getItem() == Blocks.AIR.asItem())
				&& (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() <= 15 && (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == ChemicraftModItems.HELIUM_BOTTLE.get()
						|| (itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).copy()).getItem() == Blocks.AIR.asItem())) {
			if (world instanceof ServerLevel _serverLevel) {
				BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
				if (_be instanceof Container _container) {
					_container.removeItem(0, 1);
				}
			}
			if (Mth.nextInt(RandomSource.create(), 1, 100000) <= 78084) {
				if (world instanceof ServerLevel _serverLevel) {
					BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
					if (_be instanceof Container _container) {
						ItemStack _setstack = new ItemStack(ChemicraftModItems.METHANE.get()).copy();
						_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 1).getCount() + 1);
						_container.setItem(1, _setstack);
					}
				}
			} else {
				if (Mth.nextInt(RandomSource.create(), 1, 21916) <= 20946) {
					if (world instanceof ServerLevel _serverLevel) {
						BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
						if (_be instanceof Container _container) {
							ItemStack _setstack = new ItemStack(ChemicraftModItems.ETHANE.get()).copy();
							_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 2).getCount() + 1);
							_container.setItem(2, _setstack);
						}
					}
				} else {
					if (Mth.nextInt(RandomSource.create(), 1, 970) <= 934) {
						if (world instanceof ServerLevel _serverLevel) {
							BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
							if (_be instanceof Container _container) {
								ItemStack _setstack = new ItemStack(ChemicraftModItems.PROPANE.get()).copy();
								_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 3).getCount() + 1);
								_container.setItem(3, _setstack);
							}
						}
					} else {
						if (Mth.nextInt(RandomSource.create(), 1, 3) == 3) {
							if (world instanceof ServerLevel _serverLevel) {
								BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
								if (_be instanceof Container _container) {
									ItemStack _setstack = new ItemStack(ChemicraftModItems.NITROGEN_BOTTLE.get()).copy();
									_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 4).getCount() + 1);
									_container.setItem(4, _setstack);
								}
							}
						} else {
							if (Mth.nextInt(RandomSource.create(), 1, 2) == 1) {
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										ItemStack _setstack = new ItemStack(ChemicraftModItems.CARBON_DIOXIDE.get()).copy();
										_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 5).getCount() + 1);
										_container.setItem(5, _setstack);
									}
								}
							} else {
								if (world instanceof ServerLevel _serverLevel) {
									BlockEntity _be = _serverLevel.getBlockEntity(BlockPos.containing(x, y, z));
									if (_be instanceof Container _container) {
										ItemStack _setstack = new ItemStack(ChemicraftModItems.HELIUM_BOTTLE.get()).copy();
										_setstack.setCount(itemFromBlockInventory(world, BlockPos.containing(x, y, z), 6).getCount() + 1);
										_container.setItem(6, _setstack);
									}
								}
							}
						}
					}
				}
			}
		}
	}

	private static ItemStack itemFromBlockInventory(LevelAccessor world, BlockPos pos, int slot) {
		if (world instanceof ILevelExtension ext) {
			ResourceHandler<ItemResource> itemHandler = ext.getCapability(Capabilities.Item.BLOCK, pos, null);
			if (itemHandler != null)
				return ItemUtil.getStack(itemHandler, slot);
		}
		return ItemStack.EMPTY;
	}
}