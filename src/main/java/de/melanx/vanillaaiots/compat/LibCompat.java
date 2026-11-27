package de.melanx.vanillaaiots.compat;

import de.melanx.morevanillalib.util.ComponentUtil;
import de.melanx.vanillaaiots.items.BaseAiot;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.neoforged.fml.ModList;

import javax.annotation.Nonnull;
import java.util.function.Consumer;

public class LibCompat {

    public static final String MODID = "morevanillalib";

    public static void editHoverText(BaseAiot item, @Nonnull ItemStack itemStack, @Nonnull Item.TooltipContext context, @Nonnull TooltipDisplay display, @Nonnull Consumer<Component> tooltip, @Nonnull TooltipFlag tooltipFlag) {
        if (tooltipFlag.hasShiftDown()) {
            tooltip.accept(ComponentUtil.getTooltip("durability", itemStack.get(DataComponents.MAX_DAMAGE)).withStyle(ChatFormatting.GRAY));
            Item repairItem = itemStack.get(DataComponents.REPAIRABLE).items().get(0).value();
            tooltip.accept(ComponentUtil.getTooltip("repairing_item", repairItem.getName(repairItem.getDefaultInstance()).getString()).withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.accept(ComponentUtil.getTooltip("more_information").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        }
    }

    public static boolean isMoreVanillaLibLoaded() {
        return ModList.get().isLoaded(MODID);
    }
}
