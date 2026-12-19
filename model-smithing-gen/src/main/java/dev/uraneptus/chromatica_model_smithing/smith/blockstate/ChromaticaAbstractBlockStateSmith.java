package dev.uraneptus.chromatica_model_smithing.smith.blockstate;

import dev.uraneptus.chromatica_model_smithing.ChromaticaModelSmithingCommons;
import dev.uraneptus.chromatica_model_smithing.provider.block.ChromaticaBlockStateSystem;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaEmptyChromaticaItemModelSmith;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

import java.util.function.BiConsumer;
import java.util.function.Supplier;

public abstract class ChromaticaAbstractBlockStateSmith<T extends Block> {

    public final Class<T> blockClass;

    public ChromaticaAbstractBlockStateSmith(Class<T> blockClass) {
        this.blockClass = blockClass;
    }

    protected final void tryAct(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith itemModelSmith, Supplier<? extends Block> registryObject, BiConsumer<T, ChromaticaBlockStateSystem> actor) {
        var block = registryObject.get();
        if (blockClass.isInstance(block)) {
            ChromaticaModelSmithingCommons.CURRENT_BLOCK = block;
            var provider = data.provider();
            actor.accept(blockClass.cast(block), provider);
            makeItemModel(data, itemModelSmith, block);
            data.consumer().accept(registryObject);
            ChromaticaModelSmithingCommons.clearCachedBlockTextures();
            ChromaticaModelSmithingCommons.CURRENT_BLOCK = null;
        } else {
            throw new IllegalArgumentException("Block does not match the state smith it was assigned: " + block.toString());
        }
    }

    protected final void makeItemModel(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith itemModelSmith, Block block) {
        if (itemModelSmith instanceof ChromaticaEmptyChromaticaItemModelSmith) {
            //TODO: The .act() call here should go through the item model system data thing
            return;
        }
        itemModelSmith.act(data.provider().itemModelProvider, block.asItem());
    }

    public interface StateFunction<T extends Block> {
        void act(T block, ModelFile modelFile);
    }
}