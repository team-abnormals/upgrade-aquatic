package com.teamabnormals.upgrade_aquatic.integration.vanillabackport;

import com.blackgear.vanillabackport.common.level.blocks.ShelfBlock;
import com.blackgear.vanillabackport.common.registries.blocks.ModBlockEntities;
import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks;
import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks.UAProperties;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

import java.util.function.Supplier;

public class VBIntegration {
	public static final Supplier<Block> DRIFTWOOD_SHELF = () -> new ShelfBlock(UAProperties.DRIFTWOOD.shelf());
	public static final Supplier<Block> RIVER_SHELF = () -> new ShelfBlock(UAProperties.RIVER_WOOD.shelf());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntities.SHELF.get(), UABlocks.DRIFTWOOD_SHELF.get(), UABlocks.RIVER_SHELF.get());
	}
}