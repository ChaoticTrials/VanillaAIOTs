package de.melanx.vanillaaiots.config;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public record ConfigurableMaterial(float speed, float attackDamageBonus, TagKey<Block> incorrectBlockForDrops, int enchantmentValue) {

    public static ConfigurableMaterial of(ToolMaterial tier) {
        return new ConfigurableMaterial(tier.speed(), tier.attackDamageBonus(), tier.incorrectBlocksForDrops(), tier.enchantmentValue());
    }
}
