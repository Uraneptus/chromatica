package dev.uraneptus.chromatica_model_smithing.smith.blockstate;

import dev.uraneptus.chromatica_model_smithing.smith.ChromaticaItemModelSmithTypes;
import dev.uraneptus.chromatica_model_smithing.provider.block.ChromaticaBlockStateSystem;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ModelFile;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class ChromaticaModularBlockStateSmith<T extends Block> extends ChromaticaAbstractBlockStateSmith<T> {

    public final ModularSmithStateSupplier<T> stateSupplier;

    public ChromaticaModularBlockStateSmith(Class<T> blockClass, ModularSmithStateSupplier<T> stateSupplier) {
        super(blockClass);
        this.stateSupplier = stateSupplier;
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, StateFunction<T> actor, ModelFileSupplier modelFileSupplier, Supplier<? extends Block>... blocks) {
        act(data, ChromaticaItemModelSmithTypes.BLOCK_MODEL_ITEM, actor, modelFileSupplier, blocks);
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith itemModelSmith, StateFunction<T> actor, ModelFileSupplier modelFileSupplier, Supplier<? extends Block>... blocks) {
        act(data, itemModelSmith, actor, modelFileSupplier, List.of(blocks));
    }

    public void act(ChromaticaBlockStateSystemData<?> data, StateFunction<T> actor, ModelFileSupplier modelFileSupplier, Collection<Supplier<? extends Block>> blocks) {
        act(data, ChromaticaItemModelSmithTypes.BLOCK_MODEL_ITEM, actor, modelFileSupplier, blocks);
    }

    public void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith itemModelSmith, StateFunction<T> actor, ModelFileSupplier modelFileSupplier, Collection<Supplier<? extends Block>> blocks) {
        for (Supplier<? extends Block> block : blocks) {
            tryAct(data, itemModelSmith, block, (b, p) -> stateSupplier.act(b, p, actor, modelFileSupplier));
        }
    }

    public interface ModularSmithStateSupplier<T extends Block> {
        void act(T block, ChromaticaBlockStateSystem provider, StateFunction<T> actor, ModelFileSupplier modelFileSupplier);
    }

    public interface ModelFileSupplier {
        ModelFile generateModel(Block block);
    }
}