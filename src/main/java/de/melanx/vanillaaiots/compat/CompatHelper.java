package de.melanx.vanillaaiots.compat;

import de.melanx.MoreVanillaTools.items.ToolMaterials;
import de.melanx.vanillaaiots.VanillaAIOTs;
import de.melanx.vanillaaiots.config.ModConfig;
import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.items.DummyItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import twilightforest.init.TFToolMaterials;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CompatHelper {

    public static String MOREVANILLATOOLS = "morevanillatools";
    public static String AETHER = "aether";
    public static String AETHER_LOST_CONTENT = "lost_aether_content";
    public static String DEEP_AETHER = "deep_aether";
    public static String TWILIGHT_FOREST = "twilightforest";
    private static final Map<String, ToolMaterial> LOADED_TIERS = new HashMap<>();

    public static void loadTiers() {
        RegisterTiersEvent event = new RegisterTiersEvent();
        NeoForge.EVENT_BUS.post(event);
        event.getTiersByModid().forEach((modid, map) -> {
            if (ModList.get().isLoaded(modid)) {
                LOADED_TIERS.putAll(map);
            }
        });

        if (ModList.get().isLoaded(AETHER)) {
            VanillaAIOTs.LOGGER.info("{} is loaded.", AETHER);
//            LOADED_TIERS.put("skyroot", AetherItemTiers.SKYROOT);
//            LOADED_TIERS.put("holystone", AetherItemTiers.HOLYSTONE);
//            LOADED_TIERS.put("zanite", AetherItemTiers.ZANITE);
//            LOADED_TIERS.put("gravitite", AetherItemTiers.GRAVITITE);
//            LOADED_TIERS.put("valkyrie", AetherItemTiers.VALKYRIE);
        }

        if (ModList.get().isLoaded(AETHER_LOST_CONTENT)) {
            VanillaAIOTs.LOGGER.info("{} is loaded.", AETHER_LOST_CONTENT);
//            LOADED_TIERS.put("phoenix", LCItemTier.PHOENIX);
        }

        if (ModList.get().isLoaded(DEEP_AETHER)) {
            VanillaAIOTs.LOGGER.info("{} is loaded.", DEEP_AETHER);
//            LOADED_TIERS.put("skyjade", DATiers.SKYJADE);
//            LOADED_TIERS.put("stratus", DATiers.STRATUS);
        }

        if (ModList.get().isLoaded(TWILIGHT_FOREST)) {
            VanillaAIOTs.LOGGER.info("{} is loaded.", TWILIGHT_FOREST);
            LOADED_TIERS.put("ironwood", TFToolMaterials.IRONWOOD);
            LOADED_TIERS.put("steeleaf", TFToolMaterials.STEELEAF);
        }

        if (ModList.get().isLoaded(MOREVANILLATOOLS)) {
            VanillaAIOTs.LOGGER.info("{} is loaded.", MOREVANILLATOOLS);
            LOADED_TIERS.put("bone", ToolMaterials.BONE);
            LOADED_TIERS.put("coal", ToolMaterials.COAL);
            LOADED_TIERS.put("emerald", ToolMaterials.EMERALD);
            LOADED_TIERS.put("ender", ToolMaterials.ENDER);
            LOADED_TIERS.put("fiery", ToolMaterials.FIERY);
            LOADED_TIERS.put("glowstone", ToolMaterials.GLOWSTONE);
            LOADED_TIERS.put("lapis", ToolMaterials.LAPIS);
            LOADED_TIERS.put("nether", ToolMaterials.NETHER);
            LOADED_TIERS.put("obsidian", ToolMaterials.OBSIDIAN);
            LOADED_TIERS.put("paper", ToolMaterials.PAPER);
            LOADED_TIERS.put("prismarine", ToolMaterials.PRISMARINE);
            LOADED_TIERS.put("quartz", ToolMaterials.QUARTZ);
            LOADED_TIERS.put("redstone", ToolMaterials.REDSTONE);
            LOADED_TIERS.put("slime", ToolMaterials.SLIME);
        }
    }

    public static ItemAttributeModifiers applyAdditionalAttributes(ToolMaterial material, ItemAttributeModifiers attributes) {
//        if (material == de.melanx.vanillaaiots.tools.ToolMaterials.VALKYRIE) { todo Aether
//            return attributes.withModifierAdded(
//                    Attributes.BLOCK_INTERACTION_RANGE,
//                    new AttributeModifier(ValkyrieTool.BLOCK_INTERACTION_RANGE_MODIFIER_UUID, 3.5F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
//            ).withModifierAdded(
//                    Attributes.ENTITY_INTERACTION_RANGE,
//                    new AttributeModifier(ValkyrieTool.ENTITY_INTERACTION_RANGE_MODIFIER_UUID, 3.5F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND
//            );
//        }

        return attributes;
    }

    public static Item makeItem(String modid, float attackDamageModifier, float attackSpeedModifier, String tier, Item.Properties properties) {
        return CompatHelper.makeItem(List.of(modid), attackDamageModifier, attackSpeedModifier, tier, properties);
    }

    public static Item makeItem(List<String> modids, float attackDamageModifier, float attackSpeedModifier, String tier, Item.Properties properties) {
        if (LOADED_TIERS.containsKey(tier)) {
            return new BaseAiot(CompatHelper.createTier(CompatHelper.getTierFor(tier)), properties);
        }

        return new DummyItem(modids, properties);
    }

    public static ToolMaterial getTierFor(String material) {
        return LOADED_TIERS.getOrDefault(material.toLowerCase(Locale.ROOT), DummyItem.DUMMY_MATERIAL);
    }

    public static int getDurabilityFor(String tier) {
        return CompatHelper.getTierFor(tier).durability();
    }

    public static boolean isLoaded(String modid) {
        return ModList.get().isLoaded(modid);
    }

    /**
     * @param base The {@link ToolMaterial} the material is made of
     * @return The tier used for the self-made AIOT
     */
    public static ToolMaterial createTier(ToolMaterial base) {
        return new ToolMaterial(base.incorrectBlocksForDrops(), (int) (base.durability() * ModConfig.durabilityModifier), base.speed(), base.attackDamageBonus(), base.enchantmentValue(), base.repairItems());
    }
}
