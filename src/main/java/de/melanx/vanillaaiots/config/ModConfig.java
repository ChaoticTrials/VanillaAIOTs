package de.melanx.vanillaaiots.config;

import net.minecraft.world.item.ToolMaterial;
import org.moddingx.libx.annotation.config.RegisterConfig;
import org.moddingx.libx.config.Config;
import org.moddingx.libx.config.Group;
import org.moddingx.libx.config.validate.FloatRange;

@RegisterConfig
public class ModConfig {

    @Config({"This is only relevant when one of the following mods is installed:",
            "  - MoreVanillaTools",
            "  - Aether",
            "  - Deep Aether"})
    public static boolean vanillaOnly = false;

    @Config({"Multiplier to calculate the durability", "Single tool durability * this value = durability"})
    @FloatRange(min = 0, max = 10)
    public static float durabilityModifier = 2.4f;

    @Group
    public static class ToolValues {

        @Config
        public static ConfigurableMaterial wood = ConfigurableMaterial.of(ToolMaterial.WOOD);

        @Config
        public static ConfigurableMaterial copper = ConfigurableMaterial.of(ToolMaterial.COPPER);

        @Config
        public static ConfigurableMaterial stone = ConfigurableMaterial.of(ToolMaterial.STONE);

        @Config
        public static ConfigurableMaterial iron = ConfigurableMaterial.of(ToolMaterial.IRON);

        @Config
        public static ConfigurableMaterial gold = ConfigurableMaterial.of(ToolMaterial.GOLD);

        @Config
        public static ConfigurableMaterial diamond = ConfigurableMaterial.of(ToolMaterial.DIAMOND);

        @Config
        public static ConfigurableMaterial netherite = ConfigurableMaterial.of(ToolMaterial.NETHERITE);
    }
}
