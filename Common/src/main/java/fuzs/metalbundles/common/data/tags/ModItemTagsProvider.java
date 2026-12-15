package fuzs.metalbundles.common.data.tags;

import fuzs.metalbundles.common.init.ModItems;
import fuzs.metalbundles.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagAppender;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.ColorCollection;

public class ModItemTagsProvider extends AbstractTagsProvider<Item> {

    public ModItemTagsProvider(DataProviderContext context) {
        super(Registries.ITEM, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        // Do not add to the vanilla bundles item tag, it is used for the custom bundle mouse action.
        this.tag(ModTags.Items.BUNDLES_ITEM_TAG)
                .addTag(ModTags.Items.COPPER_BUNDLES_ITEM_TAG)
                .addTag(ModTags.Items.IRON_BUNDLES_ITEM_TAG)
                .addTag(ModTags.Items.GOLDEN_BUNDLES_ITEM_TAG)
                .addTag(ModTags.Items.DIAMOND_BUNDLES_ITEM_TAG)
                .addTag(ModTags.Items.NETHERITE_BUNDLES_ITEM_TAG);
        this.addMetalBundleTag(ModTags.Items.COPPER_BUNDLES_ITEM_TAG,
                ModItems.COPPER_BUNDLE_ITEM,
                ModItems.DYED_COPPER_BUNDLE_ITEM);
        this.addMetalBundleTag(ModTags.Items.IRON_BUNDLES_ITEM_TAG,
                ModItems.IRON_BUNDLE_ITEM,
                ModItems.DYED_IRON_BUNDLE_ITEM);
        this.addMetalBundleTag(ModTags.Items.GOLDEN_BUNDLES_ITEM_TAG,
                ModItems.GOLDEN_BUNDLE_ITEM,
                ModItems.DYED_GOLDEN_BUNDLE_ITEM);
        this.addMetalBundleTag(ModTags.Items.DIAMOND_BUNDLES_ITEM_TAG,
                ModItems.DIAMOND_BUNDLE_ITEM,
                ModItems.DYED_DIAMOND_BUNDLE_ITEM);
        this.addMetalBundleTag(ModTags.Items.NETHERITE_BUNDLES_ITEM_TAG,
                ModItems.NETHERITE_BUNDLE_ITEM,
                ModItems.DYED_NETHERITE_BUNDLE_ITEM);
        this.tag("inventoryessentials:bundles").addTag(ModTags.Items.BUNDLES_ITEM_TAG);
    }

    private void addMetalBundleTag(TagKey<Item> key, Holder.Reference<Item> bundleItem, ColorCollection<Holder.Reference<Item>> dyedBundleItem) {
        AbstractTagAppender<Item> tag = this.tag(key);
        tag.add(bundleItem);
        dyedBundleItem.forEach(tag::add);
    }
}
