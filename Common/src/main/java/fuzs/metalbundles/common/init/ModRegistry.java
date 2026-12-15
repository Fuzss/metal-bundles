package fuzs.metalbundles.common.init;

import fuzs.iteminteractions.common.api.v2.world.item.storage.ItemStorage;
import fuzs.iteminteractions.common.api.v2.world.item.storage.ItemStorageType;
import fuzs.metalbundles.common.MetalBundles;
import fuzs.metalbundles.common.world.item.storage.MetalBundleContentsStorage;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.item.CreativeModeTab;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(MetalBundles.MOD_ID);
    public static final Holder.Reference<ItemStorageType<?>> METAL_BUNDLE_ITEM_STORAGE_TYPE = REGISTRIES.register(
            ItemStorage.REGISTRY_KEY,
            "metal_bundle",
            () -> new ItemStorageType<>(MetalBundleContentsStorage.CODEC));
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            ModItems.DYED_GOLDEN_BUNDLE_ITEM.red());

    public static void bootstrap() {
        // NO-OP
    }
}
