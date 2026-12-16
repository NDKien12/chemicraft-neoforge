/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.ndkien.chemicraft.init;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.component.DataComponents;

@EventBusSubscriber
public class ChemicraftModFuels {
	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(ChemicraftModItems.CARBON.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/carbon_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.HYDROGEN_BOTTLE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/h_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.SULFUR_POWDER.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/s_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.LITHIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/li_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.SODIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/na_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.POTASSIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/k_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.RUBIDIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/rb_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.CAESIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/cs_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.MAGNESIUM_INGOT.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/mg_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.METHANE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/ch_4_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.ETHANE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_2_h_8_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.PROPANE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_3_h_10_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.ETHYLENE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_2_h_4_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.ACETYLENE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_2_h_2_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.VINYL_CHLORIDE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_2_h_3_cl_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.BOTTLE_OF_NATURAL_GAS.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/natural_gas_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.ETHANOL.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/c_2_h_6_o_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
		event.modify(ChemicraftModItems.GASOLINE.get(), (builder, _, _) -> builder.set(DataComponents.COOKING_FUEL,
				new CookingFuel(ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, Identifier.fromNamespaceAndPath("chemicraft", "fuel/gasoline_fuel")), ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER)));
	}
}