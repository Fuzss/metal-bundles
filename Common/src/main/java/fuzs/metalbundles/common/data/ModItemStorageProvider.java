package fuzs.metalbundles.common.data;

import fuzs.iteminteractions.common.api.v2.data.ItemStorageProvider;
import fuzs.iteminteractions.common.api.v2.world.item.storage.ItemStorage;
import fuzs.metalbundles.common.init.ModItems;
import fuzs.metalbundles.common.world.item.storage.MetalBundleContentsStorage;
import net.minecraft.core.Holder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.ColorCollection;

public class ModItemStorageProvider implements ItemStorageProvider {

    @Override
    public void run(BootstrapContext<ItemStorage.Definition> output) {
        this.add(output, ModItems.COPPER_BUNDLE_ITEM, ModItems.DYED_COPPER_BUNDLE_ITEM);
        this.add(output, ModItems.IRON_BUNDLE_ITEM, ModItems.DYED_IRON_BUNDLE_ITEM);
        this.add(output, ModItems.GOLDEN_BUNDLE_ITEM, ModItems.DYED_GOLDEN_BUNDLE_ITEM);
        this.add(output, ModItems.DIAMOND_BUNDLE_ITEM, ModItems.DYED_DIAMOND_BUNDLE_ITEM);
        this.add(output, ModItems.NETHERITE_BUNDLE_ITEM, ModItems.DYED_NETHERITE_BUNDLE_ITEM);
    }

    public void add(BootstrapContext<ItemStorage.Definition> output, Holder.Reference<Item> bundleItem, ColorCollection<Holder.Reference<Item>> dyedBundleItem) {
        this.add(output, bundleItem);
        dyedBundleItem.forEach(item -> this.add(output, item));
    }

    public void add(BootstrapContext<ItemStorage.Definition> output, Holder.Reference<Item> bundleItem) {
        this.add(output, new MetalBundleContentsStorage(), bundleItem.value());
    }
}
