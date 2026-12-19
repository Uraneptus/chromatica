package dev.uraneptus.chromatica_model_smithing.smith.itemmodel;

import dev.uraneptus.chromatica_model_smithing.provider.item.ChromaticaItemModelSystem;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.data.ChromaticaDatagenItemQuery;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.data.ChromaticaItemModelSystemData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * A class responsible for generating item models when used with an ItemModelProvider
 */
public class ChromaticaItemModelSmith {

    private final ItemModelSupplier modelSupplier;

    public static ChromaticaItemModelSmith parentedItem(ResourceLocation parent, boolean useTexture) {
        return new ChromaticaItemModelSmith(((item, provider) -> {
            var name = provider.getItemName(item);
            if (useTexture) {
                return provider.createGenericModel(item, parent, provider.getItemTexture(name));
            }
            return provider.createParentedModel(item, parent);
        }));
    }

    public ChromaticaItemModelSmith(ItemModelSupplier modelSupplier) {
        this.modelSupplier = modelSupplier;
    }

    public ChromaticaConfiguredChromaticaItemModelSmith modifyResult(Consumer<ChromaticaItemModelSmithResult> modifier) {
        return configure().modifyResult(modifier);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith addModelParentAffix(String affix) {
        return configure().addModelParentAffix(affix);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith modifyModelParent(UnaryOperator<String> modelParentModifier) {
        return configure().modifyModelParent(modelParentModifier);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith addTextureNameAffix(String affix) {
        return configure().addTextureNameAffix(affix);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith modifyTexturePath(UnaryOperator<String> textureNameModifier) {
        return configure().modifyTexturePath(textureNameModifier);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith addModelPathAffix(String affix) {
        return configure().addModelPathAffix(affix);
    }

    public ChromaticaConfiguredChromaticaItemModelSmith modifyModelPath(UnaryOperator<String> modelPathModifier) {
        return configure().modifyModelPath(modelPathModifier);
    }

    protected ChromaticaConfiguredChromaticaItemModelSmith configure() {
        return new ChromaticaConfiguredChromaticaItemModelSmith(modelSupplier);
    }

    public List<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, ItemLike... items) {
        return act(data, ChromaticaDatagenItemQuery.fromList(items));
    }

    public List<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, Class<? extends Item> itemClass) {
        return act(data, d -> d.ofClass(itemClass));
    }

    public List<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, Function<ChromaticaItemModelSystemData, ChromaticaDatagenItemQuery> queried) {
        return act(data, queried.apply(data));
    }

    public List<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, ChromaticaDatagenItemQuery queried) {
        var result = new ArrayList<ChromaticaItemModelSmithResult>();
        for (Item item : queried.getItems()) {
            var entry = act(data, item);
            if (entry.isEmpty()) {
                continue;
            }
            result.add(entry.get());
        }
        return result;
    }

    public final Optional<ChromaticaItemModelSmithResult> act(ChromaticaItemModelSystemData data, Item item) {
        return data.approveAct(this, item);
    }

    public final ChromaticaItemModelSmithResult act(ChromaticaItemModelSystem provider, Item item) {
        preDatagen(provider, item);
        var model = modelSupplier.act(item, provider);
        var result = new ChromaticaItemModelSmithResult(provider, item, model);
        postDatagen(result);
        return result;
    }

    protected void preDatagen(ChromaticaItemModelSystem provider, Item item) {

    }

    protected void postDatagen(ChromaticaItemModelSmithResult result) {

    }

    public interface ItemModelSupplier {
        ItemModelBuilder act(Item item, ChromaticaItemModelSystem provider);
    }
}