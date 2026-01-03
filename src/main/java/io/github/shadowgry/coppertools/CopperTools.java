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
package io.github.shadowgry.coppertools;

import io.github.shadowgry.coppertools.common.events.OxidizeEventHandler;
import io.github.shadowgry.coppertools.common.items.ModArmorMaterials;
import io.github.shadowgry.coppertools.common.items.ModCreativeModeTabs;
import io.github.shadowgry.coppertools.common.items.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(CopperTools.MOD_ID)
public class CopperTools {
	public static final String MOD_ID = "coppertools";
	
	public CopperTools(IEventBus modEventBus) {
		ModArmorMaterials.register(modEventBus);
		ModItems.register(modEventBus);
		ModCreativeModeTabs.register(modEventBus);
		// NeoForge.EVENT_BUS.register(new OxidizeEventHandler());
	}
}
