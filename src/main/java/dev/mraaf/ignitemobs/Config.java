package dev.mraaf.ignitemobs;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.common.Mod;


public class Config
{
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue IGNITE_SECONDS;
    static {
        BUILDER.push("General");
        IGNITE_SECONDS = BUILDER.comment("The number of seconds that mobs will be set on fire when ignited by the player.").defineInRange("ignite_seconds", 8, 1, Integer.MAX_VALUE);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
