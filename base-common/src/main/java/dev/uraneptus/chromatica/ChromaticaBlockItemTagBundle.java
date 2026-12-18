package dev.uraneptus.chromatica;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public record ChromaticaBlockItemTagBundle(TagKey<Item> itemTag, TagKey<Block> blockTag) {

    public ChromaticaBlockItemTagBundle(ResourceLocation id) {
        this(TagKey.create(Registries.ITEM, id), TagKey.create(Registries.BLOCK, id));
    }

    public Ingredient ingredient() {
        return Ingredient.of(itemTag);
    }
}
