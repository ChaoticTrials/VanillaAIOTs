package de.melanx.vanillaaiots.items;

import de.melanx.vanillaaiots.data.AIOTTags;
import de.melanx.vanillaaiots.util.ComponentUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.fml.ModList;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.function.Consumer;

public class DummyItem extends Item {

    public static final ToolMaterial DUMMY_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, -1, -1, -1, -1, AIOTTags.DUMMY_MATERIAL_REPAIR_INGREDIENT);

    private final List<String> missingMods;

    public DummyItem(String modid, Item.Properties properties) {
        this(List.of(modid), properties);
    }

    public DummyItem(@Nonnull List<String> modid, Item.Properties properties) {
        super(properties);
        this.missingMods = modid;
    }

    @Override
    public float getDestroySpeed(@Nonnull ItemStack stack, @Nonnull BlockState state) {
        return 0.0F;
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(@Nonnull ItemStack stack, @Nonnull TooltipContext context, @Nonnull TooltipDisplay display, @Nonnull Consumer<Component> tooltip, @Nonnull TooltipFlag tooltipFlag) {
        if (!this.missingMods.isEmpty()) {
            tooltip.accept(ComponentUtil.getTooltip("compat.not_loaded_list").withStyle(ChatFormatting.RED));
            for (String modid : this.missingMods) {
                if (!ModList.get().isLoaded(modid)) {
                    tooltip.accept(Component.literal("- " + modid).withStyle(ChatFormatting.RED));
                }
            }
        }

        super.appendHoverText(stack, context, display, tooltip, tooltipFlag);
    }
}
