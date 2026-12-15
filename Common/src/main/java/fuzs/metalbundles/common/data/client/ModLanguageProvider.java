package fuzs.metalbundles.common.data.client;

import fuzs.metalbundles.common.MetalBundles;
import fuzs.metalbundles.common.init.ModItems;
import fuzs.metalbundles.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.data.v3.language.AbstractLanguageProvider;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.ColorCollection;

public class ModLanguageProvider extends AbstractLanguageProvider {
    public static final ColorCollection<String> NAMES = new ColorCollection<>("White",
            "Orange",
            "Magenta",
            "Light Blue",
            "Yellow",
            "Lime",
            "Pink",
            "Gray",
            "Light Gray",
            "Cyan",
            "Purple",
            "Blue",
            "Brown",
            "Green",
            "Red",
            "Black");

    public ModLanguageProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addTranslations() {
        this.add(ModRegistry.CREATIVE_MODE_TAB.value(), MetalBundles.MOD_NAME);
        this.addMetalBundles(ModItems.COPPER_BUNDLE_ITEM,
                ModItems.DYED_COPPER_BUNDLE_ITEM,
                "Copper Bundle");
        this.addMetalBundles(ModItems.IRON_BUNDLE_ITEM,
                ModItems.DYED_IRON_BUNDLE_ITEM,
                "Iron Bundle");
        this.addMetalBundles(ModItems.GOLDEN_BUNDLE_ITEM,
                ModItems.DYED_GOLDEN_BUNDLE_ITEM,
                "Golden Bundle");
        this.addMetalBundles(ModItems.DIAMOND_BUNDLE_ITEM,
                ModItems.DYED_DIAMOND_BUNDLE_ITEM,
                "Diamond Bundle");
        this.addMetalBundles(ModItems.NETHERITE_BUNDLE_ITEM,
                ModItems.DYED_NETHERITE_BUNDLE_ITEM,
                "Netherite Bundle");
    }

    private void addMetalBundles(Holder.Reference<Item> bundleItem, ColorCollection<Holder.Reference<Item>> dyedBundleItem, String itemName) {
        this.addItem(bundleItem, itemName);
        ColorCollection.zipApply(NAMES, dyedBundleItem, (String color, Holder.Reference<Item> item) -> {
            this.addItem(item, color + " " + itemName);
        });
    }
}
