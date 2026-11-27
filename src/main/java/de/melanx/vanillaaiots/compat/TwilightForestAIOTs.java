package de.melanx.vanillaaiots.compat;

import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.tools.ToolMaterials;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.moddingx.libx.creativetab.CreativeTabItemProvider;
import org.moddingx.libx.creativetab.CreativeTabX;

import java.util.stream.Stream;

public class TwilightForestAIOTs {

    public static boolean isTwilightForestTier(ToolMaterial tier) {
        return tier == ToolMaterials.IRONWOOD || tier == ToolMaterials.STEELEAF;
    }

    public static Item getTwilightForestAiot(ToolMaterial tier, Item.Properties properties, ItemAttributeModifiers attributes) {
        if (tier == ToolMaterials.IRONWOOD) {
            return new TwilightForestAIOTs.IronwoodAiot(tier, properties, attributes);
        } else if (tier == ToolMaterials.STEELEAF) {
            return new TwilightForestAIOTs.SteeleafAiot(tier, properties, attributes);
        }

        throw new IllegalStateException("Unknown tier: " + tier);
    }

    private static ItemStackTemplate withEnchantments(Item item, ItemEnchantments.Mutable enchantments) {
        DataComponentPatch patch = DataComponentPatch.builder()
                .set(DataComponents.ENCHANTMENTS, enchantments.toImmutable())
                .build();

        return new ItemStackTemplate(item, patch);
    }

    public static class IronwoodAiot extends BaseAiot implements CreativeTabItemProvider {

        public IronwoodAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }

        @Override
        public Stream<ItemStack> makeCreativeTabStacks(CreativeTabX.TabContext ctx) {
            ItemStackTemplate template = IronwoodAiot.applyEnchantments(this, ctx.context().holders().lookupOrThrow(Registries.ENCHANTMENT));

            return Stream.of(template.create());
        }

        public static ItemStackTemplate applyEnchantments(Item item, HolderLookup.RegistryLookup<Enchantment> enchantmentRegistryLookup) {
            ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.KNOCKBACK), 1);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.EFFICIENCY), 2);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.UNBREAKING), 1);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.FORTUNE), 1);

            return TwilightForestAIOTs.withEnchantments(item, enchantments);
        }
    }

    public static class SteeleafAiot extends BaseAiot implements CreativeTabItemProvider {

        public SteeleafAiot(ToolMaterial tier, Properties properties, ItemAttributeModifiers attributes) {
            super(tier, properties, attributes);
        }

        @Override
        public Stream<ItemStack> makeCreativeTabStacks(CreativeTabX.TabContext ctx) {
            ItemStackTemplate template = SteeleafAiot.applyEnchantments(this, ctx.context().holders().lookupOrThrow(Registries.ENCHANTMENT));

            return Stream.of(template.create());
        }

        public static ItemStackTemplate applyEnchantments(Item item, HolderLookup.RegistryLookup<Enchantment> enchantmentRegistryLookup) {
            ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.LOOTING), 2);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.EFFICIENCY), 3);
            enchantments.set(enchantmentRegistryLookup.getOrThrow(Enchantments.FORTUNE), 3);

            return TwilightForestAIOTs.withEnchantments(item, enchantments);
        }
    }
}
