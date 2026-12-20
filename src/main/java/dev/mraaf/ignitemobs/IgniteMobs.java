package dev.mraaf.ignitemobs;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(IgniteMobs.MODID)
public class IgniteMobs {
    public static final String MODID = "ignitemobs";

    public IgniteMobs(FMLJavaModLoadingContext context) {
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
