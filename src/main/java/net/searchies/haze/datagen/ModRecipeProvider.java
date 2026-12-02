package net.searchies.haze.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.searchies.haze.Haze;
import net.searchies.haze.init.ModItems;
import net.searchies.haze.init.datagen.ModTrimPatterns;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                shapeless(RecipeCategory.MISC, ModItems.BAMBOOM, 2)
                        .requires(Items.GUNPOWDER)
                        .requires(Items.BAMBOO)
                        .unlockedBy("has_gunpowder", has(Items.GUNPOWDER))
                        .save(exporter);

                trimSmithing(ModItems.CROWNED_ARMOR_TRIM_SMITHING_TEMPLATE, ModTrimPatterns.CROWNED, ResourceKey.create(Registries.RECIPE, Haze.id(getItemName(ModItems.CROWNED_ARMOR_TRIM_SMITHING_TEMPLATE) + "_smithing_trim")));
            }
        };
    }

    @Override
    public String getName() {
        return "ModRecipeProvider";
    }
}
