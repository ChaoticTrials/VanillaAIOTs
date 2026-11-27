package de.melanx.vanillaaiots.compat.aether;

import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.tools.ToolMaterials;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class DeepAetherAIOTs {

    public static boolean isDeepAetherTier(ToolMaterial tier) {
        return tier == ToolMaterials.SKYJADE || tier == ToolMaterials.STRATUS;
    }

    public static Item getDeepAetherAiot(ToolMaterial tier, Item.Properties properties, ItemAttributeModifiers attributes) {
        if (tier == ToolMaterials.SKYJADE) {
            return new DeepAetherAIOTs.SkyjadeAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.STRATUS) {
            return new DeepAetherAIOTs.StratusAiot(tier, properties, attributes);
        }

        throw new IllegalArgumentException("Unknown tier: " + tier);
    }

    public static class SkyjadeAiot extends BaseAiot /* todo implements SkyjadeTool, SkyjadeWeapon */ {

        public SkyjadeAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }

//        @Override
//        public boolean canAttackBlock(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player) {
//            this.disableSound(player, pos);
//            return super.canAttackBlock(state, level, pos, player);
//        }
    }

    public static class StratusAiot extends AetherAIOTs.GravititeAiot {

        public StratusAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }
    }
}
