package de.melanx.vanillaaiots.registration;

import de.melanx.vanillaaiots.compat.CompatHelper;
import de.melanx.vanillaaiots.compat.TwilightForestAIOTs;
import de.melanx.vanillaaiots.compat.aether.AetherAIOTs;
import de.melanx.vanillaaiots.compat.aether.DeepAetherAIOTs;
import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.items.DummyItem;
import de.melanx.vanillaaiots.tools.ToolMaterials;
import de.melanx.vanillaaiots.util.PropertiesHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.fml.ModList;
import org.moddingx.libx.annotation.registration.RegisterClass;

import java.util.List;

@RegisterClass(registry = "ITEM")
public class AIOTRegistry {

    public static final Item woodenAiot = new BaseAiot(ToolMaterials.WOODEN, new Item.Properties());
    public static final Item copperAiot = new BaseAiot(ToolMaterials.COPPER, new Item.Properties());
    public static final Item stoneAiot = new BaseAiot(ToolMaterials.STONE, new Item.Properties());
    public static final Item ironAiot = new BaseAiot(ToolMaterials.IRON, new Item.Properties());
    public static final Item goldenAiot = new BaseAiot(ToolMaterials.GOLDEN, new Item.Properties());
    public static final Item diamondAiot = new BaseAiot(ToolMaterials.DIAMOND, new Item.Properties());
    public static final Item netheriteAiot = new BaseAiot(ToolMaterials.NETHERITE, new Item.Properties());

    public static final Item boneAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.BONE, new PropertiesHolder(new Item.Properties()));
    public static final Item coalAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.COAL, new PropertiesHolder(new Item.Properties()));
    public static final Item emeraldAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.EMERALD, new PropertiesHolder(new Item.Properties()));
    public static final Item enderAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.ENDER, new PropertiesHolder(new Item.Properties()));
    public static final Item fieryAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.FIERY, new PropertiesHolder(new Item.Properties()));
    public static final Item glowstoneAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.GLOWSTONE, new PropertiesHolder(new Item.Properties()));
    public static final Item lapisAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.LAPIS, new PropertiesHolder(new Item.Properties()));
    public static final Item netherAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.NETHER, new PropertiesHolder(new Item.Properties()));
    public static final Item obsidianAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.OBSIDIAN, new PropertiesHolder(new Item.Properties()));
    public static final Item paperAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.PAPER, new PropertiesHolder(new Item.Properties()));
    public static final Item prismarineAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.PRISMARINE, new PropertiesHolder(new Item.Properties()));
    public static final Item quartzAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.QUARTZ, new PropertiesHolder(new Item.Properties()));
    public static final Item redstoneAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.REDSTONE, new PropertiesHolder(new Item.Properties()));
    public static final Item slimeAiot = AIOTRegistry.makeItem(CompatHelper.MOREVANILLATOOLS, ToolMaterials.SLIME, new PropertiesHolder(new Item.Properties()));

    public static final Item skyrootAiot = AIOTRegistry.makeItem(CompatHelper.AETHER, ToolMaterials.SKYROOT, new PropertiesHolder(new Item.Properties()), 6.0F, -3.0F);
    public static final Item holystoneAiot = AIOTRegistry.makeItem(CompatHelper.AETHER, ToolMaterials.HOLYSTONE, new PropertiesHolder(new Item.Properties()), 7.0F, -3.0F);
    public static final Item zaniteAiot = AIOTRegistry.makeItem(CompatHelper.AETHER, ToolMaterials.ZANITE, new PropertiesHolder(new Item.Properties()), 6.0F, -2.9F);
    public static final Item gravititeAiot = AIOTRegistry.makeItem(CompatHelper.AETHER, ToolMaterials.GRAVITITE, new PropertiesHolder(new Item.Properties()), 5.0F, -2.8F);
    public static final Item valkyrieAiot = AIOTRegistry.makeItem(CompatHelper.AETHER, ToolMaterials.VALKYRIE, new PropertiesHolder(new Item.Properties()), 5.0F, -3.1F);

    public static final Item phoenixAiot = AIOTRegistry.makeItem(CompatHelper.AETHER_LOST_CONTENT, ToolMaterials.PHOENIX, new PropertiesHolder(new Item.Properties())); // todo adjust damage and speed

    public static final Item skyjadeAiot = AIOTRegistry.makeItem(CompatHelper.DEEP_AETHER, ToolMaterials.SKYJADE, new PropertiesHolder(new Item.Properties()), 6.0F, -2.8F);
    public static final Item stratusAiot = AIOTRegistry.makeItem(CompatHelper.DEEP_AETHER, ToolMaterials.STRATUS, new PropertiesHolder(new Item.Properties()), 5.0F, -2.8F);

    public static final Item ironwoodAiot = AIOTRegistry.makeItem(CompatHelper.TWILIGHT_FOREST, ToolMaterials.IRONWOOD, new PropertiesHolder(new Item.Properties()), 6.0F, -2.8F);
    public static final Item steeleafAiot = AIOTRegistry.makeItem(CompatHelper.TWILIGHT_FOREST, ToolMaterials.STEELEAF, new PropertiesHolder(new Item.Properties()), 5.0F, -2.8F);

    public static Item makeItem(String modid, ToolMaterial tier, PropertiesHolder properties) {
        return AIOTRegistry.makeItem(List.of(modid), tier, properties, BaseAiot.ATTACK_DAMAGE, BaseAiot.ATTACK_SPEED);
    }

    public static Item makeItem(String modid, ToolMaterial tier, PropertiesHolder properties, float attackDamage, float attackSpeed) {
        return AIOTRegistry.makeItem(List.of(modid), tier, properties, attackDamage, attackSpeed);
    }

    public static Item makeItem(List<String> modids, ToolMaterial tier, PropertiesHolder properties) {
        return AIOTRegistry.makeItem(modids, tier, properties, BaseAiot.ATTACK_DAMAGE, BaseAiot.ATTACK_SPEED);
    }

    public static Item makeItem(List<String> modids, ToolMaterial tier, PropertiesHolder holder, float attackDamage, float attackSpeed) {
        Item.Properties properties = holder.properties();
        for (String modid : modids) {
            if (!ModList.get().isLoaded(modid)) {
                continue;
            }

            ItemAttributeModifiers attributes = tier.createToolAttributes(attackDamage, attackSpeed);
            if (AetherAIOTs.isAetherTier(tier)) {
                return AetherAIOTs.getAetherAiot(tier, properties, attributes);
            } else if (DeepAetherAIOTs.isDeepAetherTier(tier)) {
                return DeepAetherAIOTs.getDeepAetherAiot(tier, properties, attributes);
            } else if (TwilightForestAIOTs.isTwilightForestTier(tier)) {
                return TwilightForestAIOTs.getTwilightForestAiot(tier, properties, attributes);
            }

            return new BaseAiot(tier, properties, attributes);
        }

        return new DummyItem(modids, properties);
    }
}
