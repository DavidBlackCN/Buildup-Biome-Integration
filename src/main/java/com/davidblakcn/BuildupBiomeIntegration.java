package com.davidblakcn;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class BuildupBiomeIntegration implements ModInitializer {
	public static final String MOD_ID = "buildup-biome-integration";

	@Override
	public void onInitialize() {
		var container = FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow();
		// A separate built-in pack takes priority over Streams' main mod resources.
		var worldgenPack = Identifier.fromNamespaceAndPath(MOD_ID, "worldgen");
		if (!ResourceLoader.registerBuiltinPack(worldgenPack, container,
				Component.literal("Buildup Biome Integration World Generation"), PackActivationType.ALWAYS_ENABLED)) {
			throw new IllegalStateException("Could not register " + worldgenPack);
		}
	}
}
