package com.linglan.lencey.item;

import com.linglan.lencey.LenceyMod;
import com.linglan.lencey.sounds.ModJukeboxSongs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LenceyMod.MOD_ID);

    public static final DeferredItem<Item> LENCEY = ITEMS.registerSimpleItem("lencey",
            p -> p);

    // Genshin Impact
    public static final DeferredItem<Item> GENSHIN_IMPACT_ICON = ITEMS.registerSimpleItem("mihoyo/genshin/icon");

    public static final DeferredItem<Item> MUSIC_DISC_RADIANT_SPINCRYSTAL = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/radiant_spincrystal",
            p -> p.stacksTo(1).rarity(Rarity.RARE));

    public static final DeferredItem<Item> MUSIC_DISC_MAIN_THEME = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/main_theme",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.MAIN_THEME));
    public static final DeferredItem<Item> MUSIC_DISC_DREAM_ARIA = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/dream_aria",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.DREAM_ARIA));
    public static final DeferredItem<Item> THE_ROAD_NOT_TAKEN = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/the_road_not_taken",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.THE_ROAD_NOT_TAKEN));

    // 4th Anniversary Theme Song
    public static final DeferredItem<Item> PASSING_MEMORIES_ZH = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/passing_memories_zh",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.PASSING_MEMORIES_ZH));
    public static final DeferredItem<Item> PASSING_MEMORIES_EN = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/passing_memories_en",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.PASSING_MEMORIES_EN));
    public static final DeferredItem<Item> PASSING_MEMORIES_JA = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/passing_memories_ja",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.PASSING_MEMORIES_JA));

    // 5th Anniversary Theme Song
    public static final DeferredItem<Item> MUSIC_DISC_THE_LONG_WAY_HOME_ZH = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/the_long_way_home_zh",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.THE_LONG_WAY_HOME_ZH));
    public static final DeferredItem<Item> MUSIC_DISC_THE_LONG_WAY_HOME_EN = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/the_long_way_home_en",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.THE_LONG_WAY_HOME_EN));

    // 6th Anniversary Theme Song
    public static final DeferredItem<Item> MUSIC_DISC_A_LETTER_FROM_THE_WIND_ZH = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/a_letter_from_the_wind_zh",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.A_LETTER_FROM_THE_WIND_ZH));
    public static final DeferredItem<Item> MUSIC_DISC_A_LETTER_FROM_THE_WIND_EN = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/a_letter_from_the_wind_en",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.A_LETTER_FROM_THE_WIND_EN));
    public static final DeferredItem<Item> MUSIC_DISC_A_LETTER_FROM_THE_WIND_JA = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/a_letter_from_the_wind_ja",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.A_LETTER_FROM_THE_WIND_JA));
    public static final DeferredItem<Item> MUSIC_DISC_A_LETTER_FROM_THE_WIND_KO = ITEMS.registerSimpleItem("mihoyo/genshin/music_disc/a_letter_from_the_wind_ko",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.A_LETTER_FROM_THE_WIND_KO));

    // Honkai Star Rail
    public static final DeferredItem<Item> HONKAI_STAR_RAIL_ICON = ITEMS.registerSimpleItem("mihoyo/hsr/icon");

    public static final DeferredItem<Item> MUSIC_DISC_DISK = ITEMS.registerSimpleItem("mihoyo/hsr/music_disc/disk",
            p -> p.stacksTo(1).rarity(Rarity.RARE));

    // 2nd Anniversary Theme Song
    public static final DeferredItem<Item> MUSIC_DISC_WHITE_NIGHT_ZH = ITEMS.registerSimpleItem("mihoyo/hsr/music_disc/white_night_zh",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.WHITE_NIGHT_ZH));
    public static final DeferredItem<Item> MUSIC_DISC_WHITE_NIGHT_EN = ITEMS.registerSimpleItem("mihoyo/hsr/music_disc/white_night_en",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.WHITE_NIGHT_EN));
    public static final DeferredItem<Item> MUSIC_DISC_WHITE_NIGHT_JA = ITEMS.registerSimpleItem("mihoyo/hsr/music_disc/white_night_ja",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.WHITE_NIGHT_JA));
    public static final DeferredItem<Item> MUSIC_DISC_WHITE_NIGHT_KO = ITEMS.registerSimpleItem("mihoyo/hsr/music_disc/white_night_ko",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.WHITE_NIGHT_KO));

    // Zenless Zone Zero
    public static final DeferredItem<Item> ZENLESS_ZONE_ZERO_ICON = ITEMS.registerSimpleItem("mihoyo/zzz/icon");

    public static final DeferredItem<Item> RANDOM_PLAY = ITEMS.registerSimpleItem("mihoyo/zzz/music_disc/random_play",
            p -> p.stacksTo(1).rarity(Rarity.RARE));

    public static final DeferredItem<Item> MUSIC_DISC_COME_ALIVE = ITEMS.registerSimpleItem("mihoyo/zzz/music_disc/come_alive",
            p -> p.stacksTo(1).rarity(Rarity.RARE).jukeboxPlayable(ModJukeboxSongs.COME_ALIVE));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        LenceyMod.LOGGER.info("Registering Mod Items for " + LenceyMod.MOD_ID);
    }
}


