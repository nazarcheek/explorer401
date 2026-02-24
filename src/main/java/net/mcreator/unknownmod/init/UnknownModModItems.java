/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.unknownmod.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.item.Item;

import net.mcreator.unknownmod.UnknownModMod;

public class UnknownModModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, UnknownModMod.MODID);
	public static final RegistryObject<Item> EXPLORER_SPAWN_EGG;
	static {
		EXPLORER_SPAWN_EGG = REGISTRY.register("explorer_spawn_egg", () -> new ForgeSpawnEggItem(UnknownModModEntities.EXPLORER, -1, -1, new Item.Properties()));
	}
	// Start of user code block custom items
	// End of user code block custom items
}