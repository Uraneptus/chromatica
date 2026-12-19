package dev.uraneptus.chromatica_model_smithing.smith.itemmodel.data;

import dev.uraneptus.chromatica_model_smithing.provider.item.ChromaticaItemModelSystem;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaEmptyChromaticaItemModelSmith;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmithResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class ChromaticaItemModelSystemData {
    private final ChromaticaItemModelSystem provider;
    private final Set<Item> items;

    public ChromaticaItemModelSystemData(ChromaticaItemModelSystem provider, DeferredRegister.Items items) {
        this(provider, items.getEntries());
    }

    public ChromaticaItemModelSystemData(ChromaticaItemModelSystem provider, Collection<? extends Supplier<? extends Item>> items) {
        this.provider = provider;
        this.items = items.stream().map(Supplier::get).filter(i -> !(i instanceof BlockItem)).collect(Collectors.toSet());
    }

    public ChromaticaItemModelSystem provider() {
        return provider;
    }

    public Set<Item> items() {
        return items;
    }

    public ChromaticaDatagenItemQuery ofClass(Class<? extends Item> clazz) {
        return new ChromaticaDatagenItemQuery(items.stream().filter(clazz::isInstance));
    }

    public ChromaticaDatagenItemQuery allRemaining() {
        return new ChromaticaDatagenItemQuery(items.stream());
    }

    public Optional<ChromaticaItemModelSmithResult> approveAct(ChromaticaItemModelSmith smith, Item item) {
        if (smith instanceof ChromaticaEmptyChromaticaItemModelSmith) {
            return Optional.empty();
        }
        var result = smith.act(provider, item);
        items.remove(item);
        return Optional.of(result);
    }
}