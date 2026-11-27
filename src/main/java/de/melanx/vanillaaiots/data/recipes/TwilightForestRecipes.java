package de.melanx.vanillaaiots.data.recipes;

import de.melanx.vanillaaiots.compat.CompatHelper;
import de.melanx.vanillaaiots.compat.TwilightForestAIOTs;
import de.melanx.vanillaaiots.config.VanillaCondition;
import de.melanx.vanillaaiots.registration.AIOTRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import org.moddingx.libx.datagen.DatagenContext;
import org.moddingx.libx.datagen.provider.recipe.RecipeProviderBase;
import org.moddingx.libx.datagen.provider.recipe.SmithingExtension;
import org.moddingx.libx.datagen.provider.recipe.crafting.CraftingExtension;
import twilightforest.init.TFItems;

import javax.annotation.Nonnull;
import java.util.List;

public class TwilightForestRecipes extends RecipeProviderBase implements CraftingExtension, SmithingExtension {

    public TwilightForestRecipes(DatagenContext context) {
        super(context);
    }

    @Override
    protected void setup() {
        // must be the lookup of the recipe runner, otherwise the enchantment holders can't be serialized
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        ItemStackTemplate ironwoodAiot = TwilightForestAIOTs.IronwoodAiot.applyEnchantments(AIOTRegistry.ironwoodAiot, enchantments);
        ItemStackTemplate steeleafAiot = TwilightForestAIOTs.SteeleafAiot.applyEnchantments(AIOTRegistry.steeleafAiot, enchantments);

        this.shapeless(this.output(AIOTRegistry.ironwoodAiot), RecipeCategory.TOOLS, ironwoodAiot, TFItems.IRONWOOD_SWORD, TFItems.IRONWOOD_PICKAXE, TFItems.IRONWOOD_AXE, TFItems.IRONWOOD_SHOVEL, TFItems.IRONWOOD_HOE);
        this.shapeless(this.output(AIOTRegistry.steeleafAiot), RecipeCategory.TOOLS, steeleafAiot, TFItems.STEELEAF_SWORD, TFItems.STEELEAF_PICKAXE, TFItems.STEELEAF_AXE, TFItems.STEELEAF_SHOVEL, TFItems.STEELEAF_HOE);
    }

    private Identifier output(@Nonnull Item item) {
        return this.mod.id(CompatHelper.TWILIGHT_FOREST + "/" + BuiltInRegistries.ITEM.getKey(item).getPath());
    }

    @Override
    protected List<ICondition> conditions() {
        return List.of(new ModLoadedCondition(CompatHelper.TWILIGHT_FOREST), new VanillaCondition());
    }
}
