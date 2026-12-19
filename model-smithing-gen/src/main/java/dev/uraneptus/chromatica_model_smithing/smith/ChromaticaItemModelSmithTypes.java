package dev.uraneptus.chromatica_model_smithing.smith;

import dev.uraneptus.chromatica_model_smithing.ChromaticaModelSmithingCommons;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaEmptyChromaticaItemModelSmith;
import dev.uraneptus.chromatica_model_smithing.smith.itemmodel.ChromaticaItemModelSmith;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ModelFile;

public class ChromaticaItemModelSmithTypes {

    public static final ResourceLocation GENERATED = ResourceLocation.parse("item/generated");
    public static final ResourceLocation HANDHELD = ResourceLocation.parse("item/handheld");
    public static final ResourceLocation BUILTIN_ENTITY = ResourceLocation.parse("builtin/entity");
    public static final ResourceLocation SPAWN_EGG = ResourceLocation.parse("item/template_spawn_egg");

    public static ChromaticaItemModelSmith GENERATED_ITEM = ChromaticaItemModelSmith.parentedItem(GENERATED, true);
    public static ChromaticaItemModelSmith HANDHELD_ITEM = ChromaticaItemModelSmith.parentedItem(HANDHELD, true);
    public static ChromaticaItemModelSmith BUILTIN_ENTITY_ITEM = ChromaticaItemModelSmith.parentedItem(BUILTIN_ENTITY, false);
    public static ChromaticaItemModelSmith SPAWN_EGG_ITEM = ChromaticaItemModelSmith.parentedItem(SPAWN_EGG, false);


    public static ChromaticaItemModelSmith NO_DATAGEN = new ChromaticaEmptyChromaticaItemModelSmith();

    public static ChromaticaItemModelSmith BLOCK_TEXTURE_ITEM = new ChromaticaItemModelSmith(((item, provider) -> {
        String name = provider.getItemName(item);
        return provider.createGenericModel(item, GENERATED, provider.getBlockTexture(name));
    }));

    public static ChromaticaItemModelSmith BLOCK_MODEL_ITEM = new ChromaticaItemModelSmith(((item, provider) -> {
        String name = provider.getItemName(item);
        return provider.getBuilder(name).parent(new ModelFile.UncheckedModelFile(provider.modLoc("block/" + name)));
    }));

    public static ChromaticaItemModelSmith BUTTON_ITEM = BLOCK_MODEL_ITEM.addModelParentAffix("_inventory");
    public static ChromaticaItemModelSmith TRAPDOOR_ITEM = BLOCK_MODEL_ITEM.addModelParentAffix("_bottom");

    public static ChromaticaItemModelSmith CROSS_MODEL_ITEM = new ChromaticaItemModelSmith(((item, provider) -> {
        var cross = ChromaticaModelSmithingCommons.getBlockTextureFromBlockModel("cross");
        return provider.createGenericModel(item, GENERATED, cross);
    }));
    public static ChromaticaItemModelSmith WALL_ITEM = new ChromaticaItemModelSmith(((item, provider) -> {
        var name = provider.getItemName(item);
        var wall = ChromaticaModelSmithingCommons.getBlockTextureFromBlockModel("wall");
        return provider.wallInventory(name, wall);
    }));
    public static ChromaticaItemModelSmith FENCE_ITEM = new ChromaticaItemModelSmith(((item, provider) -> {
        var name = provider.getItemName(item);
        var texture = ChromaticaModelSmithingCommons.getBlockTextureFromBlockModel("texture");
        return provider.fenceInventory(name, texture);
    }));
}