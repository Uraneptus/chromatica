package dev.uraneptus.chromatica_model_smithing.provider.item;

import dev.uraneptus.chromatica_model_smithing.ChromaticaModelSmithingCommons;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

@SuppressWarnings("NullableProblems")
public class ChromaticaItemModelBuilder extends ItemModelBuilder {

    public final ChromaticaItemModelSystem provider;

    public ChromaticaItemModelBuilder(ChromaticaItemModelSystem provider, ResourceLocation outputLocation, ExistingFileHelper existingFileHelper) {
        super(outputLocation, existingFileHelper);
        this.provider = provider;
    }

    @Override
    public ItemModelBuilder texture(String key, ResourceLocation path) {
        var modified = ChromaticaModelSmithingCommons.modifyTexturePath(path);
        return super.texture(key, modified);
    }

    @Override
    public ItemModelBuilder parent(ModelFile parent) {
        var location = parent.getLocation();
        var modified = ChromaticaModelSmithingCommons.modifyModelParentPath(location);
        return super.parent(new UncheckedModelFile(modified));

    }
}
