package fuzs.metalbundles.common.init;

import fuzs.metalbundles.common.MetalBundles;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> BUNDLES_ITEM_TAG = register("bundles");
        public static final TagKey<Item> COPPER_BUNDLES_ITEM_TAG = register("copper_bundles");
        public static final TagKey<Item> IRON_BUNDLES_ITEM_TAG = register("iron_bundles");
        public static final TagKey<Item> GOLDEN_BUNDLES_ITEM_TAG = register("golden_bundles");
        public static final TagKey<Item> DIAMOND_BUNDLES_ITEM_TAG = register("diamond_bundles");
        public static final TagKey<Item> NETHERITE_BUNDLES_ITEM_TAG = register("netherite_bundles");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, MetalBundles.id(name));
        }
    }
}
