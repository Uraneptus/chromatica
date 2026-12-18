package dev.uraneptus.chromatica;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@SuppressWarnings("UnusedReturnValue")
@DatagenOnly
public class ChromaticaDatagenBlockData {

    private static HashMap<ChromaticaBlockProperties, ChromaticaDatagenBlockData> DATAGEN_DATA_CACHE;

    private final List<TagKey<Block>> tags = new ArrayList<>();

    public ResourceLocation renderType;
    public boolean noLootDatagen = false;
    public boolean lootDropSelf = false;

    public static ChromaticaDatagenBlockData copyDatagenDataFrom(ChromaticaBlockProperties from, ChromaticaBlockProperties to) {
        var copy = getDatagenData(from).copy();
        return DATAGEN_DATA_CACHE.put(to, copy);
    }

    public static ChromaticaDatagenBlockData getDatagenData(ChromaticaBlockProperties properties) {
        if (!ChromaticaCore.PLAT_HELPER.isDuringDatagen()) {
            throw new UnsupportedOperationException("Cannot access datagen data outside of datagen");
        }
        if (DATAGEN_DATA_CACHE == null) {
            DATAGEN_DATA_CACHE = new HashMap<>();
        }
        return DATAGEN_DATA_CACHE.computeIfAbsent(properties, p -> new ChromaticaDatagenBlockData());
    }

    public ChromaticaDatagenBlockData addTag(TagKey<Block> blockTagKey) {
        tags.add(blockTagKey);
        return this;
    }

    @SafeVarargs
    public final ChromaticaDatagenBlockData addTags(TagKey<Block>... blockTagKeys) {
        tags.addAll(Arrays.asList(blockTagKeys));
        return this;
    }

    public ChromaticaDatagenBlockData addTag(ChromaticaBlockItemTagBundle key) {
        addTag(key.blockTag());
        return this;
    }

    public final ChromaticaDatagenBlockData addTags(ChromaticaBlockItemTagBundle... blockTagKeys) {
        for (ChromaticaBlockItemTagBundle key : blockTagKeys) {
            addTag(key.blockTag());
        }
        return this;
    }

    public ChromaticaDatagenBlockData copy() {
        ChromaticaDatagenBlockData copy = new ChromaticaDatagenBlockData();
        copy.tags.addAll(tags);
        copy.renderType = renderType;
        copy.noLootDatagen = noLootDatagen;
        copy.lootDropSelf = lootDropSelf;
        return copy;
    }

    public List<TagKey<Block>> getTags() {
        return tags;
    }

    public ChromaticaDatagenBlockData needsPickaxe() {
        return addTag(BlockTags.MINEABLE_WITH_PICKAXE);
    }

    public ChromaticaDatagenBlockData needsAxe() {
        return addTag(BlockTags.MINEABLE_WITH_AXE);
    }

    public ChromaticaDatagenBlockData needsShovel() {
        return addTag(BlockTags.MINEABLE_WITH_SHOVEL);
    }

    public ChromaticaDatagenBlockData needsHoe() {
        return addTag(BlockTags.MINEABLE_WITH_HOE);
    }

    public ChromaticaDatagenBlockData needsStone() {
        return addTag(BlockTags.NEEDS_STONE_TOOL);
    }

    public ChromaticaDatagenBlockData needsIron() {
        return addTag(BlockTags.NEEDS_IRON_TOOL);
    }

    public ChromaticaDatagenBlockData needsDiamond() {
        return addTag(BlockTags.NEEDS_DIAMOND_TOOL);
    }

    public ChromaticaDatagenBlockData setRenderType(ChromaticaBlockProperties.BlockRenderType renderType) {
        this.renderType = renderType.getLocation();
        return this;
    }

    public ChromaticaDatagenBlockData noLootDatagen() {
        noLootDatagen = true;
        return this;
    }

    public ChromaticaDatagenBlockData lootDropSelf() {
        lootDropSelf = true;
        return this;
    }
}