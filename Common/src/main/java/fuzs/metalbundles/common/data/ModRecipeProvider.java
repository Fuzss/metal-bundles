package fuzs.metalbundles.common.data;

import fuzs.metalbundles.common.MetalBundles;
import fuzs.metalbundles.common.init.ModItems;
import fuzs.metalbundles.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.recipes.AbstractRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.TransmuteRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.ColorCollection;

public class ModRecipeProvider extends AbstractRecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    public void buildRecipes() {
        this.bundleRecipes(ModTags.Items.COPPER_BUNDLES_ITEM_TAG,
                Items.COPPER_INGOT,
                Items.BUNDLE.builtInRegistryHolder(),
                ModItems.COPPER_BUNDLE_ITEM,
                Items.DYED_BUNDLE.map(Item::builtInRegistryHolder),
                ModItems.DYED_COPPER_BUNDLE_ITEM);
        this.bundleRecipes(ModTags.Items.IRON_BUNDLES_ITEM_TAG,
                Items.IRON_INGOT,
                ModItems.COPPER_BUNDLE_ITEM,
                ModItems.IRON_BUNDLE_ITEM,
                ModItems.DYED_COPPER_BUNDLE_ITEM,
                ModItems.DYED_IRON_BUNDLE_ITEM);
        this.bundleRecipes(ModTags.Items.GOLDEN_BUNDLES_ITEM_TAG,
                Items.GOLD_INGOT,
                ModItems.IRON_BUNDLE_ITEM,
                ModItems.GOLDEN_BUNDLE_ITEM,
                ModItems.DYED_IRON_BUNDLE_ITEM,
                ModItems.DYED_GOLDEN_BUNDLE_ITEM);
        this.bundleRecipes(ModTags.Items.DIAMOND_BUNDLES_ITEM_TAG,
                Items.DIAMOND,
                ModItems.GOLDEN_BUNDLE_ITEM,
                ModItems.DIAMOND_BUNDLE_ITEM,
                ModItems.DYED_GOLDEN_BUNDLE_ITEM,
                ModItems.DYED_DIAMOND_BUNDLE_ITEM);
        this.bundleRecipes(ModTags.Items.NETHERITE_BUNDLES_ITEM_TAG,
                Items.NETHERITE_INGOT,
                ModItems.DIAMOND_BUNDLE_ITEM,
                ModItems.NETHERITE_BUNDLE_ITEM,
                ModItems.DYED_DIAMOND_BUNDLE_ITEM,
                ModItems.DYED_NETHERITE_BUNDLE_ITEM);
    }

    private void bundleRecipes(TagKey<Item> tag, Item ingredient, Holder.Reference<Item> bundle, Holder.Reference<Item> result, ColorCollection<Holder.Reference<Item>> dyedBundle, ColorCollection<Holder.Reference<Item>> dyedResult) {
        this.bundleRecipes(tag.location().getPath(), ingredient, bundle, result, dyedBundle, dyedResult);
        this.bundleRecipes(tag, dyedResult);
    }

    private void bundleRecipes(String recipeGroup, Item ingredient, Holder.Reference<Item> bundle, Holder.Reference<Item> result, ColorCollection<Holder.Reference<Item>> dyedBundle, ColorCollection<Holder.Reference<Item>> dyedResult) {
        this.bundleRecipe(recipeGroup, ingredient, bundle, result);
        ColorCollection.zipApply(dyedBundle,
                dyedResult,
                (Holder.Reference<Item> bundleItem, Holder.Reference<Item> resultItem) -> {
                    this.bundleRecipe(recipeGroup, ingredient, bundleItem, resultItem);
                });
    }

    private void bundleRecipe(String recipeGroup, Item ingredient, Holder.Reference<Item> bundle, Holder.Reference<Item> result) {
        TransmuteRecipeBuilder.transmute(RecipeCategory.TOOLS,
                        Ingredient.of(bundle.value()),
                        Ingredient.of(ingredient),
                        result.value())
                .group(recipeGroup)
                .unlockedBy(getHasName(ingredient), this.has(ingredient))
                .save(this.output);
    }

    private void bundleRecipes(TagKey<Item> tag, ColorCollection<Holder.Reference<Item>> dyedBundle) {
        ColorCollection.zipApply(Items.DYE, dyedBundle, (Item dyeItem, Holder.Reference<Item> bundleItem) -> {
            this.dyedBundleRecipe(tag, dyeItem, bundleItem);
        });
    }

    /**
     * @see net.minecraft.data.recipes.RecipeProvider#dyedBundleRecipe(Item, Item)
     */
    private void dyedBundleRecipe(TagKey<Item> tag, Item dyeItem, Holder<Item> bundleItem) {
        TransmuteRecipeBuilder.transmute(RecipeCategory.TOOLS,
                        this.tag(tag),
                        Ingredient.of(dyeItem),
                        bundleItem.value())
                .group(tag.location().getPath())
                .unlockedBy(getHasName(dyeItem), this.has(dyeItem))
                .save(this.output,
                        ResourceKey.create(Registries.RECIPE,
                                MetalBundles.id(getItemName(bundleItem.value()) + "_from_dying")));
    }
}
