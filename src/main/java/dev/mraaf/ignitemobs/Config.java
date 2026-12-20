package dev.mraaf.ignitemobs;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config
{
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.IntValue IGNITE_SECONDS;
    static {
        BUILDER.push("General");
        IGNITE_SECONDS = BUILDER.comment("The number of seconds that mobs will be set on fire when ignited by the player.").defineInRange("ignite_seconds", 8, 1, Integer.MAX_VALUE);
        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}