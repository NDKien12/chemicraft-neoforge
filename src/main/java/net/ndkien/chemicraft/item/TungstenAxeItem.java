package net.ndkien.chemicraft.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class TungstenAxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1741, 9f, 0, 14, TagKey.create(Registries.ITEM, Identifier.parse("chemicraft:tungsten_axe_repair_items")));

	public TungstenAxeItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 9f, -3f).fireResistant());
	}
}