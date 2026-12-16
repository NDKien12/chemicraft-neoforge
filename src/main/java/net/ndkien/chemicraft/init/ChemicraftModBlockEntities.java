/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.ndkien.chemicraft.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.ndkien.chemicraft.block.entity.UraniumEnrichmentMachineBlockEntity;
import net.ndkien.chemicraft.block.entity.TinCanBlockEntity;
import net.ndkien.chemicraft.block.entity.ElectrolysisMachineBlockEntity;
import net.ndkien.chemicraft.block.entity.CyclotronBlockEntity;
import net.ndkien.chemicraft.block.entity.AirSeperatorBlockEntity;
import net.ndkien.chemicraft.ChemicraftMod;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

@EventBusSubscriber
public class ChemicraftModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ChemicraftMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ElectrolysisMachineBlockEntity>> ELECTROLYSIS_MACHINE = register("electrolysis_machine", ChemicraftModBlocks.ELECTROLYSIS_MACHINE, ElectrolysisMachineBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UraniumEnrichmentMachineBlockEntity>> URANIUM_ENRICHMENT_MACHINE = register("uranium_enrichment_machine", ChemicraftModBlocks.URANIUM_ENRICHMENT_MACHINE,
			UraniumEnrichmentMachineBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TinCanBlockEntity>> TIN_CAN = register("tin_can", ChemicraftModBlocks.TIN_CAN, TinCanBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CyclotronBlockEntity>> CYCLOTRON = register("cyclotron", ChemicraftModBlocks.CYCLOTRON, CyclotronBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AirSeperatorBlockEntity>> AIR_SEPERATOR = register("air_seperator", ChemicraftModBlocks.AIR_SEPERATOR, AirSeperatorBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, ELECTROLYSIS_MACHINE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, URANIUM_ENRICHMENT_MACHINE.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, TIN_CAN.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CYCLOTRON.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, AIR_SEPERATOR.get(), WorldlyContainerWrapper::new);
	}
}