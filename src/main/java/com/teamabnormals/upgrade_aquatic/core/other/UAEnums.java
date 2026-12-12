package com.teamabnormals.upgrade_aquatic.core.other;

import com.teamabnormals.upgrade_aquatic.core.UpgradeAquatic;
import com.teamabnormals.upgrade_aquatic.core.registry.UABlocks;
import com.teamabnormals.upgrade_aquatic.core.registry.UAItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;

import java.util.function.Supplier;

public class UAEnums {
	public static final EnumProxy<Boat.Type> DRIFTWOOD_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> UABlocks.DRIFTWOOD_PLANKS.get(),
			UpgradeAquatic.MOD_ID + ":driftwood",
			(Supplier<Item>) () -> UAItems.DRIFTWOOD_BOAT.get(),
			(Supplier<Item>) () -> UAItems.DRIFTWOOD_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
	
	public static final EnumProxy<Boat.Type> RIVER_BOAT_TYPE = new EnumProxy<>(Boat.Type.class,
			(Supplier<Block>) () -> UABlocks.RIVER_PLANKS.get(),
			UpgradeAquatic.MOD_ID + ":river",
			(Supplier<Item>) () -> UAItems.RIVER_BOAT.get(),
			(Supplier<Item>) () -> UAItems.RIVER_CHEST_BOAT.get(),
			(Supplier<Item>) () -> Items.STICK, false);
}
