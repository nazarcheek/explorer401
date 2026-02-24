/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.unknownmod.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.unknownmod.UnknownModMod;

public class UnknownModModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, UnknownModMod.MODID);
	public static final RegistryObject<SoundEvent> SCREAM = REGISTRY.register("scream", () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("unknown_mod", "scream")));
}