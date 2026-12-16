package net.ndkien.chemicraft.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SlabBlock;

public class CobaltBlueBrickSlabBlock extends SlabBlock {
	public CobaltBlueBrickSlabBlock(BlockBehaviour.Properties properties) {
		super(properties.strength(4f).requiresCorrectToolForDrops().instrument(NoteBlockInstrument.BASEDRUM));
	}
}