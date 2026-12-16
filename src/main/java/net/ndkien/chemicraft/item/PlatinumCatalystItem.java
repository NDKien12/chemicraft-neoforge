package net.ndkien.chemicraft.item;

import net.ndkien.chemicraft.init.ChemicraftModItems;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Item;

public class PlatinumCatalystItem extends Item {
	public PlatinumCatalystItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemInstance itemInstance) {
		return new ItemStackTemplate(ChemicraftModItems.PLATINUM_CATALYST.get());
	}
}