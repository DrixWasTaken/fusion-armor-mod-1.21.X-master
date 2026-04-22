package com.drixwastaken.fusionarmor;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class 	FusionArmor implements ModInitializer {
	public static final String MOD_ID = "fusion-armor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItem.registeredModItems(); //initialize
	}
}