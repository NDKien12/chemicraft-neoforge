package net.ndkien.chemicraft.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.ndkien.chemicraft.init.ChemicraftModBiomes;

import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Holder;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements ChemicraftModBiomes.ChemicraftModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> chemicraft_dimensionTypeReference;
	@Unique
	private HolderGetter<MaterialRule> chemicraft_materialRuleLookup;

	@WrapMethod(method = "materialRule")
	public Holder<MaterialRule> materialRule(Operation<Holder<MaterialRule>> original) {
		Holder<MaterialRule> retval = original.call();
		if (this.chemicraft_dimensionTypeReference != null) {
			retval = Holder.direct(ChemicraftModBiomes.adaptMaterialRule(retval.value(), this.chemicraft_dimensionTypeReference, this.chemicraft_materialRuleLookup));
		}
		return retval;
	}

	@Override
	public void setchemicraftReferences(Holder<DimensionType> dimensionType, HolderGetter<MaterialRule> materialRules) {
		this.chemicraft_dimensionTypeReference = dimensionType;
		this.chemicraft_materialRuleLookup = materialRules;
	}
}