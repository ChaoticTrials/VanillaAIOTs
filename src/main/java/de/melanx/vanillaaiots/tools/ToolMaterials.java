package de.melanx.vanillaaiots.tools;

import de.melanx.vanillaaiots.compat.CompatHelper;
import de.melanx.vanillaaiots.config.ConfigurableMaterial;
import de.melanx.vanillaaiots.config.ModConfig;
import net.minecraft.world.item.ToolMaterial;

public class ToolMaterials {

    public static final ToolMaterial WOODEN = ToolMaterials.createToolMaterial(ModConfig.ToolValues.wood, ToolMaterial.WOOD);
    public static final ToolMaterial COPPER = ToolMaterials.createToolMaterial(ModConfig.ToolValues.copper, ToolMaterial.COPPER);
    public static final ToolMaterial STONE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.stone, ToolMaterial.STONE);
    public static final ToolMaterial IRON = ToolMaterials.createToolMaterial(ModConfig.ToolValues.iron, ToolMaterial.IRON);
    public static final ToolMaterial GOLDEN = ToolMaterials.createToolMaterial(ModConfig.ToolValues.gold, ToolMaterial.GOLD);
    public static final ToolMaterial DIAMOND = ToolMaterials.createToolMaterial(ModConfig.ToolValues.diamond, ToolMaterial.DIAMOND);
    public static final ToolMaterial NETHERITE = ToolMaterials.createToolMaterial(ModConfig.ToolValues.netherite, ToolMaterial.NETHERITE);

    public static final ToolMaterial BONE = ToolMaterials.createCompatMaterial("bone");
    public static final ToolMaterial COAL = ToolMaterials.createCompatMaterial("coal");
    public static final ToolMaterial EMERALD = ToolMaterials.createCompatMaterial("emerald");
    public static final ToolMaterial ENDER = ToolMaterials.createCompatMaterial("ender");
    public static final ToolMaterial FIERY = ToolMaterials.createCompatMaterial("fiery");
    public static final ToolMaterial GLOWSTONE = ToolMaterials.createCompatMaterial("glowstone");
    public static final ToolMaterial LAPIS = ToolMaterials.createCompatMaterial("lapis");
    public static final ToolMaterial NETHER = ToolMaterials.createCompatMaterial("nether");
    public static final ToolMaterial OBSIDIAN = ToolMaterials.createCompatMaterial("obsidian");
    public static final ToolMaterial PAPER = ToolMaterials.createCompatMaterial("paper");
    public static final ToolMaterial PRISMARINE = ToolMaterials.createCompatMaterial("prismarine");
    public static final ToolMaterial QUARTZ = ToolMaterials.createCompatMaterial("quartz");
    public static final ToolMaterial REDSTONE = ToolMaterials.createCompatMaterial("redstone");
    public static final ToolMaterial SLIME = ToolMaterials.createCompatMaterial("slime");

    public static final ToolMaterial SKYROOT = ToolMaterials.createCompatMaterial("skyroot");
    public static final ToolMaterial HOLYSTONE = ToolMaterials.createCompatMaterial("holystone");
    public static final ToolMaterial ZANITE = ToolMaterials.createCompatMaterial("zanite");
    public static final ToolMaterial GRAVITITE = ToolMaterials.createCompatMaterial("gravitite");
    public static final ToolMaterial VALKYRIE = ToolMaterials.createCompatMaterial("valkyrie");

    public static final ToolMaterial PHOENIX = ToolMaterials.createCompatMaterial("phoenix");

    public static final ToolMaterial SKYJADE = ToolMaterials.createCompatMaterial("skyjade");
    public static final ToolMaterial STRATUS = ToolMaterials.createCompatMaterial("stratus");

    public static final ToolMaterial IRONWOOD = ToolMaterials.createCompatMaterial("ironwood");
    public static final ToolMaterial STEELEAF = ToolMaterials.createCompatMaterial("steeleaf");

    private static ToolMaterial createToolMaterial(ConfigurableMaterial material, ToolMaterial vanilla) {
        return new ToolMaterial(material.incorrectBlockForDrops(), (int) (vanilla.durability() * ModConfig.durabilityModifier), material.speed(), material.attackDamageBonus(), material.enchantmentValue(), vanilla.repairItems());
    }

    private static ToolMaterial createCompatMaterial(String name) {
        return CompatHelper.createTier(CompatHelper.getTierFor(name));
    }
}
