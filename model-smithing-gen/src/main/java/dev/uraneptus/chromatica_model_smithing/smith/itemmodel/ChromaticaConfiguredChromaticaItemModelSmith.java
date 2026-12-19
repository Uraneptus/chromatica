package dev.uraneptus.chromatica_model_smithing.smith.itemmodel;

import dev.uraneptus.chromatica_model_smithing.ChromaticaModelSmithingCommons;
import dev.uraneptus.chromatica_model_smithing.provider.item.ChromaticaItemModelSystem;
import net.minecraft.world.item.Item;

import java.util.function.Consumer;
import java.util.function.UnaryOperator;

/**
 * A configured instance of an ItemModelSmith
 */
public class ChromaticaConfiguredChromaticaItemModelSmith extends ChromaticaItemModelSmith {

    private Consumer<ChromaticaItemModelSmithResult> resultModifier;
    private UnaryOperator<String> texturePathModifier;
    private UnaryOperator<String> modelParentModifier;
    private UnaryOperator<String> modelPathModifier;

    public ChromaticaConfiguredChromaticaItemModelSmith(ChromaticaItemModelSmith.ItemModelSupplier modelSupplier) {
        super(modelSupplier);
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith modifyResult(Consumer<ChromaticaItemModelSmithResult> modifier) {
        this.resultModifier = modifier;
        return this;
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith addModelParentAffix(String affix) {
        return modifyModelParent(s -> s + affix);
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith modifyModelParent(UnaryOperator<String> modelParentModifier) {
        this.modelParentModifier = modelParentModifier;
        return this;
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith addTextureNameAffix(String affix) {
        return modifyTexturePath(s -> s + affix);
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith modifyTexturePath(UnaryOperator<String> textureNameModifier) {
        this.texturePathModifier = textureNameModifier;
        return this;
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith addModelPathAffix(String affix) {
        return modifyModelPath(s -> s + affix);
    }

    @Override
    public ChromaticaConfiguredChromaticaItemModelSmith modifyModelPath(UnaryOperator<String> modelPathModifier) {
        this.modelPathModifier = modelPathModifier;
        return this;
    }

    @Override
    protected void preDatagen(ChromaticaItemModelSystem provider, Item item) {
        ChromaticaModelSmithingCommons.MODEL_PARENT.modify(modelParentModifier);

        ChromaticaModelSmithingCommons.ITEM_MODEL.modify(modelPathModifier);
        ChromaticaModelSmithingCommons.BLOCK_MODEL.modify(modelPathModifier);
        ChromaticaModelSmithingCommons.ITEM_TEXTURE.modify(texturePathModifier);
        ChromaticaModelSmithingCommons.BLOCK_TEXTURE.modify(texturePathModifier);
    }

    @Override
    protected void postDatagen(ChromaticaItemModelSmithResult result) {
        if (resultModifier != null) {
            result.applyModifier(resultModifier);
        }
        ChromaticaModelSmithingCommons.MODEL_PARENT.clearModifier();

        ChromaticaModelSmithingCommons.ITEM_MODEL.clearModifier();
        ChromaticaModelSmithingCommons.BLOCK_MODEL.clearModifier();
        ChromaticaModelSmithingCommons.ITEM_TEXTURE.clearModifier();
        ChromaticaModelSmithingCommons.BLOCK_TEXTURE.clearModifier();
    }
}