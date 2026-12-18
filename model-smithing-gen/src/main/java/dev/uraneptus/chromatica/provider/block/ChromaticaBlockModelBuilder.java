package dev.uraneptus.chromatica.provider.block;

import com.google.gson.JsonObject;
import dev.uraneptus.chromatica.ChromaticaModelSmithingCommons;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

@SuppressWarnings("NullableProblems")
public class ChromaticaBlockModelBuilder extends BlockModelBuilder {

    public ChromaticaBlockModelBuilder(ResourceLocation outputLocation, ExistingFileHelper existingFileHelper) {
        super(outputLocation, existingFileHelper);
    }

    @Override
    public BlockModelBuilder texture(String key, ResourceLocation path) {
        var modified = ChromaticaModelSmithingCommons.modifyTexturePath(path);
        ChromaticaModelSmithingCommons.writeBlockTextureFromBlockModel(key, modified);
        return super.texture(key, modified);
    }

    @Override
    public BlockModelBuilder parent(ModelFile parent) {
        var location = parent.getLocation();
        var modified = ChromaticaModelSmithingCommons.modifyModelParentPath(location);
        return super.parent(new UncheckedModelFile(modified));
    }

    @Override
    public JsonObject toJson() {

        return super.toJson();
    }
}
