package com.teamabnormals.upgrade_aquatic.integration.farmersdelight;

import com.teamabnormals.blueprint.core.api.conditions.BlueprintAndCondition;
import com.teamabnormals.boatload.core.api.BoatloadBoatType;
import com.teamabnormals.upgrade_aquatic.core.data.server.UARecipeProvider;
import com.teamabnormals.upgrade_aquatic.integration.boatload.UABoatTypes;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CuttingRecipes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.upgrade_aquatic.core.registry.UABlocks.*;
import static com.teamabnormals.upgrade_aquatic.core.registry.UAItems.DRIFTWOOD_BOAT;
import static com.teamabnormals.upgrade_aquatic.core.registry.UAItems.RIVER_BOAT;

public abstract class FDRecipeProvider extends UARecipeProvider {

	public FDRecipeProvider(PackOutput output, CompletableFuture<Provider> registries) {
		super(output, registries);
	}

	public static void addRecipes(RecipeOutput output) {
		cuttingRecipe(output, PICKERELWEED, Items.CYAN_DYE, 2);
		cuttingRecipe(output, PINK_SEAROCKET, Items.PINK_DYE, 2);
		cuttingRecipe(output, WHITE_SEAROCKET, Items.WHITE_DYE, 2);

		salvagePlankFromFurniture(output, UAProperties.DRIFTWOOD_WOOD_TYPE, DRIFTWOOD_PLANKS, List.of(DRIFTWOOD_DOOR, DRIFTWOOD_TRAPDOOR, DRIFTWOOD_SIGNS.getFirst(), DRIFTWOOD_HANGING_SIGNS.getFirst(), DRIFTWOOD_FENCE, DRIFTWOOD_FENCE_GATE, DRIFTWOOD_PRESSURE_PLATE, DRIFTWOOD_BUTTON, DRIFTWOOD_BOAT, DRIFTWOOD_CABINET));
		salvageBlockFromVehicle(output, UABoatTypes.DRIFTWOOD);
		stripLogForBark(output, DRIFTWOOD_LOG, STRIPPED_DRIFTWOOD_LOG);
		stripLogForBark(output, DRIFTWOOD, STRIPPED_DRIFTWOOD);

		salvagePlankFromFurniture(output, UAProperties.RIVER_WOOD_TYPE, RIVER_PLANKS, List.of(RIVER_DOOR, RIVER_TRAPDOOR, RIVER_SIGNS.getFirst(), RIVER_HANGING_SIGNS.getFirst(), RIVER_FENCE, RIVER_FENCE_GATE, RIVER_PRESSURE_PLATE, RIVER_BUTTON, RIVER_BOAT, RIVER_CABINET));
		salvageBlockFromVehicle(output, UABoatTypes.RIVER);
		stripLogForBark(output, RIVER_LOG, STRIPPED_RIVER_LOG);
		stripLogForBark(output, RIVER_WOOD, STRIPPED_RIVER_WOOD);
	}

	public static void cuttingRecipe(RecipeOutput output, ItemLike input, ItemLike cut, int count) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(input), CuttingRecipes.KNIVES, cut, count).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}

	public static void salvagePlankFromFurniture(RecipeOutput output, WoodType woodType, ItemLike plank, List<? extends ItemLike> furniture) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture.stream().map(ItemStack::new)), CuttingRecipes.AXES, plank, 1, 0.75F).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED), ResourceLocation.parse(woodType.name()).withPrefix("salvaging/").withSuffix("_furniture"));
	}

	public static void salvageBlockFromVehicle(RecipeOutput output, BoatloadBoatType boatType) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.chestBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.CHEST).salvaging().save(output.withConditions(FARMERS_DELIGHT_LOADED));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(boatType.furnaceBoat().get()), CuttingRecipes.HOES, boatType.boat().get()).addResult(Items.FURNACE).salvaging().save(output.withConditions(new BlueprintAndCondition(BOATLOADED, FARMERS_DELIGHT_LOADED)));
	}

	public static void stripLogForBark(RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), CuttingRecipes.AXES_STRIP, strippedLog).addResult(ModItems.TREE_BARK.get()).addSound(SoundEvents.AXE_STRIP).save(output.withConditions(FARMERS_DELIGHT_LOADED));
	}
}