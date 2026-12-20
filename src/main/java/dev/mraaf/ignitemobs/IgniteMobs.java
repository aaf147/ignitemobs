package dev.mraaf.ignitemobs;

import net.fabricmc.api.ModInitializer;

public class IgniteMobs implements ModInitializer {
	public static final String MOD_ID = "ignitemobs";
	@Override
	public void onInitialize() {
		Config.load();
	}
}
