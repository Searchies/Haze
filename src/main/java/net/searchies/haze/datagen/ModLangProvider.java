package net.searchies.haze.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.searchies.haze.init.ModCreativeTabs;
import net.searchies.haze.init.ModItems;
import net.searchies.haze.init.datagen.ModTrimPatterns;

import java.util.concurrent.CompletableFuture;

public class ModLangProvider extends FabricLanguageProvider {
    public ModLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.BAMBOOM, "Bamboom");

        translationBuilder.add(ModItems.CROWNED_ARMOR_TRIM_SMITHING_TEMPLATE, "Crowned Smithing Template");
        translationBuilder.add(ModTrimPatterns.CROWNED.identifier(), "Crowned Trim Pattern");
        translationBuilder.add(ModCreativeTabs.CUSTOM_CREATIVE_TAB_KEY, "Haze");
    }
}
