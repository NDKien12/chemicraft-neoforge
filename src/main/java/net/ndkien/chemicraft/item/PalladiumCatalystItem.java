package net.ndkien.chemicraft.item;

import net.ndkien.chemicraft.init.ChemicraftModItems;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Item;

public class PalladiumCatalystItem extends Item {
	public PalladiumCatalystItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemInstance itemInstance) {
		return new ItemStackTemplate(ChemicraftModItems.PALLADIUM_CATALYST.get());
	}
}