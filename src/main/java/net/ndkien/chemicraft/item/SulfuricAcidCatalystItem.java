package net.ndkien.chemicraft.item;

import net.ndkien.chemicraft.init.ChemicraftModItems;

import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.Item;

public class SulfuricAcidCatalystItem extends Item {
	public SulfuricAcidCatalystItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemInstance itemInstance) {
		return new ItemStackTemplate(ChemicraftModItems.SULFURIC_ACID_CATALYST.get());
	}
}