/*
 * This file is part of Copper Tools.
 * Copyright (C) 2022  ShadowGry
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package io.github.shadowgry.coppertools.common.items;

import java.util.EnumMap;
import java.util.List;

import io.github.shadowgry.coppertools.CopperTools;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModArmorMaterials {

	private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, CopperTools.MOD_ID);

	public static final Holder<ArmorMaterial> COPPER = ARMOR_MATERIALS.register("copper", () -> new ArmorMaterial(
		Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
			map.put(ArmorItem.Type.BOOTS, 2);
			map.put(ArmorItem.Type.LEGGINGS, 5);
			map.put(ArmorItem.Type.CHESTPLATE, 6);
			map.put(ArmorItem.Type.HELMET, 2);
		}),
		12,
		SoundEvents.ARMOR_EQUIP_IRON,
		() -> Ingredient.of(Items.COPPER_INGOT),
		List.of(
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "copper")
			),
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "copper"), "_overlay", true
			)
		),
		1.0F,
		0.0F
	));

	public static final Holder<ArmorMaterial> EXPOSED_COPPER = ARMOR_MATERIALS.register("exposed_copper", () -> new ArmorMaterial(
		Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
			map.put(ArmorItem.Type.BOOTS, 2);
			map.put(ArmorItem.Type.LEGGINGS, 5);
			map.put(ArmorItem.Type.CHESTPLATE, 6);
			map.put(ArmorItem.Type.HELMET, 2);
		}),
		12,
		SoundEvents.ARMOR_EQUIP_IRON,
		() -> Ingredient.of(Items.COPPER_INGOT),
		List.of(
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "exposed_copper")
			),
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "exposed_copper"), "_overlay", true
			)
		),
		1.0F,
		0.0F
	));

	public static final Holder<ArmorMaterial> WEATHERED_COPPER = ARMOR_MATERIALS.register("weathered_copper", () -> new ArmorMaterial(
		Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
			map.put(ArmorItem.Type.BOOTS, 2);
			map.put(ArmorItem.Type.LEGGINGS, 5);
			map.put(ArmorItem.Type.CHESTPLATE, 6);
			map.put(ArmorItem.Type.HELMET, 2);
		}),
		12,
		SoundEvents.ARMOR_EQUIP_IRON,
		() -> Ingredient.of(Items.COPPER_INGOT),
		List.of(
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "weathered_copper")
			),
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "weathered_copper"), "_overlay", true
			)
		),
		1.0F,
		0.0F
	));

	public static final Holder<ArmorMaterial> OXIDIZED_COPPER = ARMOR_MATERIALS.register("oxidized_copper", () -> new ArmorMaterial(
		Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
			map.put(ArmorItem.Type.BOOTS, 2);
			map.put(ArmorItem.Type.LEGGINGS, 5);
			map.put(ArmorItem.Type.CHESTPLATE, 6);
			map.put(ArmorItem.Type.HELMET, 2);
		}),
		12,
		SoundEvents.ARMOR_EQUIP_IRON,
		() -> Ingredient.of(Items.COPPER_INGOT),
		List.of(
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "oxidized_copper")
			),
			new ArmorMaterial.Layer(
				new ResourceLocation(CopperTools.MOD_ID, "oxidized_copper"), "_overlay", true
			)
		),
		1.0F,
		0.0F
	));

	public static void register(IEventBus modEventBus) {
		ARMOR_MATERIALS.register(modEventBus);
	}
}
