package com.teamabnormals.upgrade_aquatic.core.other;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class UAConstants {
	public static final String BERRY_GOOD = "berry_good";
	public static final String CAVERNS_AND_CHASMS = "caverns_and_chasms";

	public static final ResourceLocation GLOW_BERRY_BASKET = ResourceLocation.fromNamespaceAndPath(BERRY_GOOD, "glow_berry_basket");

	public static final ResourceLocation ARID_SANDSTONE = ResourceLocation.fromNamespaceAndPath("atmospheric", "arid_sandstone");
	public static final ResourceLocation RED_ARID_SANDSTONE = ResourceLocation.fromNamespaceAndPath("atmospheric", "red_arid_sandstone");
	public static final ResourceLocation ARID_SAND = ResourceLocation.fromNamespaceAndPath("atmospheric", "arid_sand");
	public static final ResourceLocation RED_ARID_SAND = ResourceLocation.fromNamespaceAndPath("atmospheric", "red_arid_sand");

	public static final DeferredRegister.Items CAVERNS_AND_CHASMS_ITEMS = DeferredRegister.Items.createItems(UAConstants.CAVERNS_AND_CHASMS);

	public static DeferredItem<Item> COBBLESTONE_BRICKS = CAVERNS_AND_CHASMS_ITEMS.register("cobblestone_bricks", () -> new Item(new Item.Properties()));
	public static DeferredItem<Item> COBBLESTONE_TILES = CAVERNS_AND_CHASMS_ITEMS.register("cobblestone_tiles", () -> new Item(new Item.Properties()));
}
