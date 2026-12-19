package dev.uraneptus.chromatica_model_smithing.smith.itemmodel.data;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class ChromaticaDatagenItemQuery {

    protected final List<Item> items = new ArrayList<>();

    public static ChromaticaDatagenItemQuery fromList(ItemLike... items) {
        return new ChromaticaDatagenItemQuery(Arrays.stream(items).map(ItemLike::asItem));
    }

    public ChromaticaDatagenItemQuery(Stream<Item> items) {
        items.forEach(this.items::add);
    }

    public List<Item> getItems() {
        return items;
    }
}
