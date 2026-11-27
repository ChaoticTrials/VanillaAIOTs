package de.melanx.vanillaaiots.compat.aether;

import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.tools.ToolMaterials;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import javax.annotation.Nonnull;

public class AetherAIOTs {

    public static boolean isAetherTier(ToolMaterial tier) {
        return tier == ToolMaterials.SKYROOT
                || tier == ToolMaterials.HOLYSTONE
                || tier == ToolMaterials.ZANITE
                || tier == ToolMaterials.GRAVITITE
                || tier == ToolMaterials.VALKYRIE;
    }

    public static Item getAetherAiot(ToolMaterial tier, Item.Properties properties, ItemAttributeModifiers attributes) {
        if (tier == ToolMaterials.SKYROOT) {
            return new AetherAIOTs.SkyrootAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.HOLYSTONE) {
            return new AetherAIOTs.HolystoneAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.ZANITE) {
            return new AetherAIOTs.ZaniteAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.GRAVITITE) {
            return new AetherAIOTs.GravititeAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.VALKYRIE) {
            return new AetherAIOTs.ValkyrieAiot(tier, properties, attributes);
        }

        throw new IllegalArgumentException("Unknown tier: " + tier);
    }

    public static class SkyrootAiot extends BaseAiot /* todo implements SkyrootTool, SkyrootWeapon */ {

        public SkyrootAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }
    }

    public static class HolystoneAiot extends BaseAiot /* todo implements HolystoneTool, HolystoneWeapon */ {

        public HolystoneAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }

        @Override
        public void hurtEnemy(@Nonnull ItemStack stack, @Nonnull LivingEntity target, @Nonnull LivingEntity attacker) {
//            this.dropAmbrosium(target, attacker); todo
            super.hurtEnemy(stack, target, attacker);
        }
    }

    public static class ZaniteAiot extends BaseAiot /* todo implements ZaniteTool, ZaniteWeapon */ {

        public ZaniteAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }
    }

    public static class GravititeAiot extends BaseAiot /* todo implements GravititeTool, GravititeWeapon */ {

        public GravititeAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }

//        @Nonnull todo
//        @Override
//        public InteractionResult useOn(@Nonnull UseOnContext context) {
//            return !this.floatBlock(context) ? super.useOn(context) : (context.getLevel().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.SUCCESS_SERVER);
//        }
//
//        @Override
//        public void hurtEnemy(@Nonnull ItemStack stack, @Nonnull LivingEntity target, @Nonnull LivingEntity attacker) {
//            this.launchEntity(target, attacker);
//            super.hurtEnemy(stack, target, attacker);
//        }
    }

    public static class ValkyrieAiot extends BaseAiot /* todo implements ValkyrieTool */ {

        public ValkyrieAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }
    }
}
