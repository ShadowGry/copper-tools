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

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

/**
 * Provides custom tool tiers.
 */
public class ModTiers {
	public static final Tier COPPER = new SimpleTier(
		BlockTags.INCORRECT_FOR_IRON_TOOL,
		250,
		6.0F,
		2.0F,
		14,
		() -> Ingredient.of(Items.IRON_PICKAXE)
	);

	public static final Tier EXPOSED_COPPER = new SimpleTier(
		BlockTags.INCORRECT_FOR_IRON_TOOL,
		200,
		6.0F,
		2.0F,
		14,
		() -> Ingredient.of(Items.COPPER_INGOT)
	);

	public static final Tier WEATHERED_COPPER = new SimpleTier(
		BlockTags.INCORRECT_FOR_IRON_TOOL,
		150,
		6.0F,
		2.0F,
		14,
		() -> Ingredient.of(Items.COPPER_INGOT)
	);

	public static final Tier OXIDIZED_COPPER = new SimpleTier(
		BlockTags.INCORRECT_FOR_IRON_TOOL,
		100,
		6.0F,
		2.0F,
		14,
		() -> Ingredient.of(Items.COPPER_INGOT)
	);
}
