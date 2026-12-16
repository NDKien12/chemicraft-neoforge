package net.ndkien.chemicraft.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class SteelAxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 100, 6f, 0, 16, TagKey.create(Registries.ITEM, Identifier.parse("chemicraft:steel_axe_repair_items")));

	public SteelAxeItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 9f, -3.1f));
	}
}