package dev.uraneptus.chromatica_model_smithing.provider.block;

import dev.uraneptus.chromatica_model_smithing.ChromaticaModelSmithingCommons;
import dev.uraneptus.chromatica_model_smithing.IModelSmithingPathfinder;
import dev.uraneptus.chromatica_model_smithing.provider.item.ChromaticaItemModelSystem;
import dev.uraneptus.chromatica_model_smithing.smith.blockstate.ChromaticaModularBlockStateSmith;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.VariantBlockStateBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.BiFunction;

@SuppressWarnings({"unused", "NullableProblems"})
public abstract class ChromaticaBlockStateSystem extends BlockStateProvider implements IModelSmithingPathfinder {

    private final String modId;
    private final ChromaticaBlockModelProvider blockModels;
    public final ChromaticaItemModelSystem itemModelProvider;

    public ChromaticaBlockStateSystem(PackOutput output, String modId, ExistingFileHelper exFileHelper, ChromaticaItemModelSystem itemModelProvider) {
        super(output, modId, exFileHelper);
        this.modId = modId;
        this.itemModelProvider = itemModelProvider;
        this.blockModels = new ChromaticaBlockModelProvider(output, modId, exFileHelper);
    }

    @Override
    public String getModId() {
        return modId;
    }

    @Override
    public String getFolder() {
        return "";
    }

    @Override
    public ChromaticaBlockModelProvider models() {
        return blockModels;
    }

    @Override
    public ChromaticaItemModelSystem itemModels() {
        return itemModelProvider;
    }

    public void setTexturePath(String folder) {
        ChromaticaModelSmithingCommons.BLOCK_TEXTURE.setFolder(folder);
    }

    public ChromaticaModularBlockStateSmith.ModelFileSupplier fromFunction(BiFunction<String, ResourceLocation, ModelFile> modelFileFunction) {
        return b -> {
            var name = getBlockName(b);
            return modelFileFunction.apply(name, getBlockTexture(name));
        };
    }

    public void varyingRotationBlock(Block block, ModelFile model) {
        ConfiguredModel.Builder<VariantBlockStateBuilder> builder = getVariantBuilder(block).partialState().modelForState()
                .modelFile(model)
                .nextModel().modelFile(model).rotationY(90)
                .nextModel().modelFile(model).rotationY(180)
                .nextModel().modelFile(model).rotationY(270);
        simpleBlock(block, builder.build());
    }

    //Checks if the property is present and returns the value
    public <T extends Comparable<T>> T getPropertyValue(BlockState state, Property<T> property) {
        if (!state.hasProperty(property)) {
            throw new IllegalArgumentException("Block {" + state.getBlock() + "} does not contain given Property: " + property.toString());
        }
        return state.getValue(property);
    }

    public int getIntProperty(BlockState state, Property<?> property) {
        if (!(property instanceof IntegerProperty prop)) {
            throw new IllegalArgumentException(property + " is not an IntegerProperty");
        }

        return getPropertyValue(state, prop);
    }
}