package fuzs.metalbundles.common.init;

import fuzs.metalbundles.common.world.item.ItemStorageBundleItem;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.block.ColorCollection;

import java.util.function.Supplier;

public class ModItems {
    public static final Holder.Reference<Item> COPPER_BUNDLE_ITEM = registerMetalBundleItem("copper_bundle");
    public static final ColorCollection<Holder.Reference<Item>> DYED_COPPER_BUNDLE_ITEM = registerMetalBundleItems(
            "copper_bundle");
    public static final Holder.Reference<Item> IRON_BUNDLE_ITEM = registerMetalBundleItem("iron_bundle");
    public static final ColorCollection<Holder.Reference<Item>> DYED_IRON_BUNDLE_ITEM = registerMetalBundleItems(
            "iron_bundle");
    public static final Holder.Reference<Item> GOLDEN_BUNDLE_ITEM = registerMetalBundleItem("golden_bundle");
    public static final ColorCollection<Holder.Reference<Item>> DYED_GOLDEN_BUNDLE_ITEM = registerMetalBundleItems(
            "golden_bundle");
    public static final Holder.Reference<Item> DIAMOND_BUNDLE_ITEM = registerMetalBundleItem("diamond_bundle");
    public static final ColorCollection<Holder.Reference<Item>> DYED_DIAMOND_BUNDLE_ITEM = registerMetalBundleItems(
            "diamond_bundle");
    public static final Holder.Reference<Item> NETHERITE_BUNDLE_ITEM = registerMetalBundleItem("netherite_bundle",
            () -> new Item.Properties().fireResistant());
    public static final ColorCollection<Holder.Reference<Item>> DYED_NETHERITE_BUNDLE_ITEM = registerMetalBundleItems(
            "netherite_bundle",
            () -> new Item.Properties().fireResistant());

    private static ColorCollection<Holder.Reference<Item>> registerMetalBundleItems(String name) {
        return registerMetalBundleItems(name, Item.Properties::new);
    }

    private static ColorCollection<Holder.Reference<Item>> registerMetalBundleItems(String name, Supplier<Item.Properties> itemPropertiesSupplier) {
        return ColorCollection.NAMES.map((String color) -> {
            return color + "_" + name;
        }).map((String itemName) -> {
            return registerMetalBundleItem(itemName, itemPropertiesSupplier);
        });
    }

    private static Holder.Reference<Item> registerMetalBundleItem(String name) {
        return registerMetalBundleItem(name, Item.Properties::new);
    }

    private static Holder.Reference<Item> registerMetalBundleItem(String name, Supplier<Item.Properties> itemPropertiesSupplier) {
        return ModRegistry.REGISTRIES.registerItem(name,
                ItemStorageBundleItem::new,
                () -> itemPropertiesSupplier.get()
                        .stacksTo(1)
                        .component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY));
    }
}
