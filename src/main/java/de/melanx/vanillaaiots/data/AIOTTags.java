package de.melanx.vanillaaiots.data;

import de.melanx.morevanillalib.data.ModTags;
import de.melanx.vanillaaiots.VanillaAIOTs;
import de.melanx.vanillaaiots.compat.LibCompat;
import de.melanx.vanillaaiots.items.BaseAiot;
import de.melanx.vanillaaiots.registration.AIOTRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import org.moddingx.libx.datagen.DatagenContext;
import org.moddingx.libx.datagen.provider.tags.CommonTagsProviderBase;

public class AIOTTags extends CommonTagsProviderBase {

    // copy for using without lib
    public static final TagKey<Item> SLIME_TOOLS = ItemTags.create(Identifier.fromNamespaceAndPath(LibCompat.MODID, "tools/slime"));

    public static final TagKey<Item> DUMMY_MATERIAL_REPAIR_INGREDIENT = ItemTags.create(VanillaAIOTs.getInstance().id("dummy_repair_ingredient"));
    public static final TagKey<Item> TOOLS_AIOTS = ItemTags.create(Identifier.fromNamespaceAndPath("forge", "tools/aiots"));
    public static final TagKey<Block> MINEABLE_WITH_AIOT = BlockTags.create(Identifier.fromNamespaceAndPath("forge", "mineable/aiot"));

    public AIOTTags(DatagenContext context) {
        super(context);
    }

    @Override
    public void setup() {
        this.item(DUMMY_MATERIAL_REPAIR_INGREDIENT).add(Items.BEDROCK);

        this.block(MINEABLE_WITH_AIOT).add(Blocks.COBWEB).addTags(
                BlockTags.MINEABLE_WITH_AXE,
                BlockTags.MINEABLE_WITH_HOE,
                BlockTags.MINEABLE_WITH_PICKAXE,
                BlockTags.MINEABLE_WITH_SHOVEL
        );
        this.item(Tags.Items.MELEE_WEAPON_TOOLS).addTag(TOOLS_AIOTS);
        this.item(Tags.Items.MINING_TOOL_TOOLS).addTag(TOOLS_AIOTS);
        this.item(ItemTags.MELEE_WEAPON_ENCHANTABLE).addTag(TOOLS_AIOTS);
        this.item(ItemTags.SWEEPING_ENCHANTABLE).addTag(TOOLS_AIOTS);
        this.item(ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(TOOLS_AIOTS);
        this.item(ItemTags.MINING_ENCHANTABLE).addTag(TOOLS_AIOTS);
        this.item(ItemTags.MINING_LOOT_ENCHANTABLE).addTag(TOOLS_AIOTS);
        this.item(ItemTags.DURABILITY_ENCHANTABLE).addTag(TOOLS_AIOTS);
//        this.item(LCTags.Items.PHOENIX_TOOLS).add(AIOTRegistry.phoenixAiot); todo aether lost content
//        this.item(AetherTags.Items.GOLDEN_AMBER_HARVESTERS).add(
//                AIOTRegistry.zaniteAiot,
//                AIOTRegistry.gravititeAiot,
//                AIOTRegistry.valkyrieAiot,
//                AIOTRegistry.stratusAiot
//        );
//        this.item(AetherTags.Items.TREATED_AS_AETHER_ITEM).add(
//                AIOTRegistry.skyrootAiot,
//                AIOTRegistry.holystoneAiot,
//                AIOTRegistry.zaniteAiot,
//                AIOTRegistry.gravititeAiot,
//                AIOTRegistry.valkyrieAiot,
//                AIOTRegistry.phoenixAiot,
//                AIOTRegistry.skyjadeAiot,
//                AIOTRegistry.stratusAiot
//        );
//        this.item(AetherTags.Items.SLIDER_DAMAGING_ITEMS).addTag(TOOLS_AIOTS);

        this.item(Tags.Items.TOOLS).addTag(TOOLS_AIOTS);

        this.item(ModTags.Items.WOOD_TOOLS).add(AIOTRegistry.woodenAiot);
        this.item(ModTags.Items.COPPER_TOOLS).add(AIOTRegistry.copperAiot);
        this.item(ModTags.Items.STONE_TOOLS).add(AIOTRegistry.stoneAiot);
        this.item(ModTags.Items.IRON_TOOLS).add(AIOTRegistry.ironAiot);
        this.item(ModTags.Items.GOLD_TOOLS).add(AIOTRegistry.goldenAiot);
        this.item(ModTags.Items.DIAMOND_TOOLS).add(AIOTRegistry.diamondAiot);
        this.item(ModTags.Items.NETHERITE_TOOLS).add(AIOTRegistry.netheriteAiot);

        this.item(ModTags.Items.BONE_TOOLS).add(AIOTRegistry.boneAiot);
        this.item(ModTags.Items.COAL_TOOLS).add(AIOTRegistry.coalAiot);
        this.item(ModTags.Items.EMERALD_TOOLS).add(AIOTRegistry.emeraldAiot);
        this.item(ModTags.Items.ENDER_TOOLS).add(AIOTRegistry.enderAiot);
        this.item(ModTags.Items.FIERY_TOOLS).add(AIOTRegistry.fieryAiot);
        this.item(ModTags.Items.GLOWSTONE_TOOLS).add(AIOTRegistry.glowstoneAiot);
        this.item(ModTags.Items.LAPIS_TOOLS).add(AIOTRegistry.lapisAiot);
        this.item(ModTags.Items.NETHER_TOOLS).add(AIOTRegistry.netherAiot);
        this.item(ModTags.Items.OBSIDIAN_TOOLS).add(AIOTRegistry.obsidianAiot);
        this.item(ModTags.Items.PAPER_TOOLS).add(AIOTRegistry.paperAiot);
        this.item(ModTags.Items.PRISMARINE_TOOLS).add(AIOTRegistry.prismarineAiot);
        this.item(ModTags.Items.QUARTZ_TOOLS).add(AIOTRegistry.quartzAiot);
        this.item(ModTags.Items.REDSTONE_TOOLS).add(AIOTRegistry.redstoneAiot);
        this.item(ModTags.Items.SLIME_TOOLS).add(AIOTRegistry.slimeAiot);
    }

    @Override
    public void defaultItemTags(Item item) {
        if (item instanceof BaseAiot) {
            this.item(TOOLS_AIOTS).add(item);
        }
    }
}
