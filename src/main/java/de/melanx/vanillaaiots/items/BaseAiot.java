package de.melanx.vanillaaiots.items;

import de.melanx.vanillaaiots.compat.CompatHelper;
import de.melanx.vanillaaiots.compat.LibCompat;
import de.melanx.vanillaaiots.data.AIOTTags;
import de.melanx.vanillaaiots.registration.ModDataComponentTypes;
import de.melanx.vanillaaiots.tools.ToolMaterials;
import de.melanx.vanillaaiots.util.ComponentUtil;
import de.melanx.vanillaaiots.util.ToolUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class BaseAiot extends Item {

    public static final float ATTACK_DAMAGE = 3.5F;
    public static final float ATTACK_SPEED = -2.6F;
    private final boolean isVanilla;
    private final ToolMaterial toolMaterial;

    public BaseAiot(ToolMaterial toolMaterial, Item.Properties properties) {
        this(toolMaterial, properties, toolMaterial.createToolAttributes(ATTACK_DAMAGE, ATTACK_SPEED));
    }

    public BaseAiot(ToolMaterial toolMaterial, Item.Properties properties, ItemAttributeModifiers attributes) {
        super(BaseAiot.toolProperties(toolMaterial, properties, attributes));
        this.isVanilla = toolMaterial == ToolMaterials.WOODEN
                || toolMaterial == ToolMaterials.COPPER
                || toolMaterial == ToolMaterials.STONE
                || toolMaterial == ToolMaterials.IRON
                || toolMaterial == ToolMaterials.GOLDEN
                || toolMaterial == ToolMaterials.DIAMOND
                || toolMaterial == ToolMaterials.NETHERITE;
        this.toolMaterial = toolMaterial;
    }

    private static Item.Properties toolProperties(ToolMaterial material, Item.Properties properties, ItemAttributeModifiers attributes) {
        HolderGetter<Block> blocks = BuiltInRegistries.acquireBootstrapRegistrationLookup(BuiltInRegistries.BLOCK);
        List<Tool.Rule> rules = new ArrayList<>();

        rules.add(Tool.Rule.deniesDrops(blocks.getOrThrow(material.incorrectBlocksForDrops())));
        rules.add(Tool.Rule.minesAndDrops(blocks.getOrThrow(AIOTTags.MINEABLE_WITH_AIOT), material.speed()));

        return properties
                .durability(material.durability())
                .repairable(material.repairItems())
                .enchantable(material.enchantmentValue())
                .component(DataComponents.TOOL, new Tool(rules, 1.0F, 1, true))
                .attributes(CompatHelper.applyAdditionalAttributes(material, attributes))
                .component(DataComponents.WEAPON, new Weapon(1, 0));
    }

    @Nonnull
    @Override
    public InteractionResult useOn(@Nonnull UseOnContext context) {
        Player player = context.getPlayer();

        if (player == null) return InteractionResult.PASS;

        ItemStack item = context.getItemInHand();
        boolean hoemode = isHoemode(item);

        InteractionResult result = InteractionResult.PASS;
        for (ItemAbility action : ItemAbilities.DEFAULT_AXE_ACTIONS) {
            if (result != InteractionResult.PASS) {
                break;
            }

            result = ToolUtil.toolUse(context, action);
        }

        if (result == InteractionResult.PASS) {
            if (hoemode) {
                result = ToolUtil.toolUse(context, ItemAbilities.HOE_TILL);
            } else {
                result = ToolUtil.toolUse(context, ItemAbilities.SHOVEL_FLATTEN);
            }
        }

        return result;
    }

    @Nonnull
    @Override
    public InteractionResult use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide() && player.isCrouching()) {
            Style dark_blue = Style.EMPTY.withColor(ChatFormatting.DARK_BLUE);
            Style aqua = Style.EMPTY.withColor(ChatFormatting.AQUA);
            MutableComponent text = ComponentUtil.getTooltip("toggleMode").append(": ").withStyle(dark_blue);
            MutableComponent pathMode = ComponentUtil.getTooltip("pathMode", Blocks.DIRT_PATH.getName().getString()).withStyle(aqua);
            MutableComponent hoeMode = ComponentUtil.getTooltip("hoeMode").withStyle(aqua);

            if (isHoemode(stack)) {
                setHoemode(stack, false);
                text.append(pathMode);
            } else {
                setHoemode(stack, true);
                text.append(hoeMode);
            }

            player.sendOverlayMessage(text);

            return InteractionResult.SUCCESS;
        }

        return super.use(level, player, hand);
    }

    @Override
    public int getBurnTime(@Nonnull ItemStack stack, @Nullable RecipeType<?> recipeType, @Nonnull FuelValues fuelValues) {
        if (this.toolMaterial == ToolMaterials.WOODEN) {
            return 400;
        }

        if (this.toolMaterial == ToolMaterials.SKYROOT) {
            return 200;
        }

        return 0;
    }

    public boolean isVanilla() {
        return this.isVanilla;
    }

    @Override
    public float getDestroySpeed(@Nonnull ItemStack stack, @Nonnull BlockState state) {
        if (state.is(Blocks.COBWEB)) {
            return 15.0F;
        }

        return super.getDestroySpeed(stack, state);
    }

    @Override
    public boolean canPerformAction(@Nonnull ItemInstance stack, @Nonnull ItemAbility toolAction) {
        return ToolUtil.DEFAULT_AIOT_ABILITIES.contains(toolAction);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(@Nonnull ItemStack stack, @Nonnull TooltipContext context, @Nonnull TooltipDisplay display, @Nonnull Consumer<Component> builder, @Nonnull TooltipFlag tooltipFlag) {
        if (LibCompat.isMoreVanillaLibLoaded()) {
            LibCompat.editHoverText(this, stack, context, display, builder, tooltipFlag);
        }

        super.appendHoverText(stack, context, display, builder, tooltipFlag);
    }

    @Override
    public int getEnchantmentLevel(@Nonnull ItemInstance stack, @Nonnull Holder<Enchantment> enchantment) {
        if (enchantment.is(Enchantments.KNOCKBACK) && stack.is(AIOTTags.SLIME_TOOLS)) {
            return 3;
        }

        return super.getEnchantmentLevel(stack, enchantment);
    }

    @Nonnull
    @Override
    public ItemEnchantments getAllEnchantments(@Nonnull ItemStack stack, @Nonnull HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (!stack.is(AIOTTags.SLIME_TOOLS)) {
            return super.getAllEnchantments(stack, lookup);
        }

        ItemEnchantments.Mutable allEnchantments = new ItemEnchantments.Mutable(super.getAllEnchantments(stack, lookup));
        allEnchantments.set(lookup.getOrThrow(Enchantments.KNOCKBACK), 3);

        return allEnchantments.toImmutable();
    }

    private static void setHoemode(ItemStack stack, boolean enabled) {
        stack.set(ModDataComponentTypes.hoeMode, enabled);
    }

    private static boolean isHoemode(ItemStack stack) {
        return stack.getOrDefault(ModDataComponentTypes.hoeMode, true);
    }
}
