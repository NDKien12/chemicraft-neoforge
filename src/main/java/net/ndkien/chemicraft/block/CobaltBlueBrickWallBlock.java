package net.ndkien.chemicraft.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.WallBlock;

public class CobaltBlueBrickWallBlock extends WallBlock {
	public CobaltBlueBrickWallBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(4f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM).forceSolidOn());
	}
}