package com.linglan.lencey;

import com.linglan.lencey.datagen.*;
import com.linglan.lencey.datagen.langs.ModEnUsLangProvider;
import com.linglan.lencey.datagen.langs.ModJaJpLangProvider;
import com.linglan.lencey.datagen.langs.ModKoKrLangProvider;
import com.linglan.lencey.datagen.langs.ModZhCnLangProvider;
import com.linglan.lencey.datagen.ModModelsProvider;
import com.linglan.lencey.datagen.sounds.ModJukeboxSongsProvider;
import com.linglan.lencey.datagen.ModRecipesProvider;
import com.linglan.lencey.datagen.sounds.ModSoundsProvider;
import com.linglan.lencey.datagen.tags.ModBlockTagsProvider;
import com.linglan.lencey.datagen.tags.ModItemTagsProvider;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = LenceyMod.MOD_ID)
public class LenceyModDataGenerator {
    // Datapack registry entries are gathered before GatherDataEvent and NeoForge resolves the
    // world/reloadable layer itself: JUKEBOX_SONG is a world registry, RECIPE and LOOT_TABLE are reloadable.
    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.JUKEBOX_SONG, ModJukeboxSongsProvider::bootstrap)
                .recipe(ModRecipesProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(
                        ModBlockLootTablesProvider::new,
                        LootContextParamSets.BLOCK
                ));
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(ModBlockTagsProvider::new);
        event.createProvider(ModItemTagsProvider::new);
        event.createProvider(ModEnUsLangProvider::new);
        event.createProvider(ModZhCnLangProvider::new);
        event.createProvider(ModJaJpLangProvider::new);
        event.createProvider(ModKoKrLangProvider::new);
        event.createProvider(ModSoundsProvider::new);
        event.createProvider(ModModelsProvider::new);
    }
}
