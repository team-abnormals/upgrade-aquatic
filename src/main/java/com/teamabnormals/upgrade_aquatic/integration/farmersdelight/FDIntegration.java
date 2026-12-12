package com.teamabnormals.upgrade_aquatic.integration.farmersdelight;

import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks;
import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks.UAProperties;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import java.util.function.Supplier;

public class FDIntegration {
	public static final Supplier<Block> DRIFTWOOD_CABINET = () -> new CabinetBlock(UAProperties.DRIFTWOOD.chest());
	public static final Supplier<Block> RIVER_CABINET = () -> new CabinetBlock(UAProperties.RIVER_WOOD.chest());

	@SubscribeEvent
	public static void addBlockEntityTypes(BlockEntityTypeAddBlocksEvent event) {
		event.modify(ModBlockEntityTypes.CABINET.get(), UABlocks.DRIFTWOOD_CABINET.get(), UABlocks.RIVER_CABINET.get());
	}
}
