package dev.uraneptus.chromatica_model_smithing.smith.blockstate;

import dev.uraneptus.chromatica_model_smithing.provider.block.ChromaticaBlockStateSystem;
import dev.uraneptus.chromatica_model_smithing.smith.ChromaticaItemModelSmithTypes;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class ChromaticaBlockStateWithPropertySmith<T extends Block> extends ChromaticaAbstractBlockStateSmith<T> {
    protected final SmithStatePropertySupplier<T> stateSupplier;
    protected final ChromaticaItemModelSmith defaultItemModelSmith;

    public ChromaticaBlockStateWithPropertySmith(Class<T> blockClass, SmithStatePropertySupplier<T> stateSupplier) {
        this(blockClass, ChromaticaItemModelSmithTypes.BLOCK_MODEL_ITEM, stateSupplier);
    }

    public ChromaticaBlockStateWithPropertySmith(Class<T> blockClass, ChromaticaItemModelSmith defaultItemModelSmith, SmithStatePropertySupplier<T> stateSupplier) {
        super(blockClass);
        this.stateSupplier = stateSupplier;
        this.defaultItemModelSmith = defaultItemModelSmith;
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, Property<?> property, Supplier<? extends Block>... blocks) {
        act(data, property, List.of(blocks));
    }

    @SafeVarargs
    public final void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith smith, Property<?> property, Supplier<? extends Block>... blocks) {
        act(data, smith, property, List.of(blocks));
    }

    public void act(ChromaticaBlockStateSystemData<?> data, Property<?> property, Collection<Supplier<? extends Block>> blocks) {
        act(data, defaultItemModelSmith, property, blocks);
    }

    public void act(ChromaticaBlockStateSystemData<?> data, ChromaticaItemModelSmith smith, Property<?> property, Collection<Supplier<? extends Block>> blocks) {
        for (Supplier<? extends Block> block : blocks) {
            tryAct(data, smith, block, (b, system) -> stateSupplier.act(b, property, system));
        }
    }

    public interface SmithStatePropertySupplier<T extends Block> {
        void act(T block, Property<?> property, ChromaticaBlockStateSystem provider);
    }
}
