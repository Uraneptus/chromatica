package dev.uraneptus.chromatica_model_smithing.smith;

import dev.uraneptus.chromatica_model_smithing.smith.blockstate.ChromaticaBlockStateSmith;
import dev.uraneptus.chromatica_model_smithing.smith.blockstate.ChromaticaBlockStateWithPropertySmith;
import dev.uraneptus.chromatica_model_smithing.smith.blockstate.ChromaticaModularBlockStateSmith;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;

@SuppressWarnings("unused")
public class ChromaticaBlockStateSmithTypes {

    /**
     * A modular state smith, requires two separate functions, one that generates the model, and another that creates the blockstate.
     */
    public static ChromaticaModularBlockStateSmith<Block> CUSTOM_MODEL = new ChromaticaModularBlockStateSmith<>(Block.class, (block, provider, stateFunction, modelFileSupplier) -> {
        stateFunction.act(block, modelFileSupplier.generateModel(block));
    });

    /**
     * Generates a cube model and a blockstate to match.
     */
    public static ChromaticaBlockStateSmith<Block> FULL_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        provider.simpleBlock(block);
    });

    public static ChromaticaBlockStateSmith<Block> FULL_BLOCK_NO_ITEM = new ChromaticaBlockStateSmith<>(Block.class, ChromaticaItemModelSmithTypes.NO_DATAGEN, (block, provider) -> {
        provider.simpleBlock(block);
    });

    /**
     * Generates a grass block model and a blockstate to match.
     */
    public static ChromaticaBlockStateSmith<Block> GRASS_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        provider.simpleBlock(block, provider.models().grassBlockModel(block));
        provider.simpleBlock(block, provider.models().grassBlockModel(block));
    });

    /**
     * Generates a cross model, used by flowers and grass, and a blockstate to match.
     */
    public static ChromaticaBlockStateSmith<Block> CROSS_MODEL_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, ChromaticaItemModelSmithTypes.CROSS_MODEL_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        provider.simpleBlock(block, provider.models().cross(name, provider.getBlockTexture(name)));
    });

    /**
     * Generates a tall grass block model and blockstate, used by tall flowers and grass.
     */
    public static ChromaticaBlockStateSmith<Block> TALL_CROSS_MODEL_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, ChromaticaItemModelSmithTypes.BLOCK_TEXTURE_ITEM.addTextureNameAffix("_top"), (block, provider) -> {
        var name = provider.getBlockName(block);
        provider.getVariantBuilder(block).forAllStates(s -> {
            var affix = s.getValue(DoublePlantBlock.HALF).equals(DoubleBlockHalf.LOWER) ? "_bottom" : "_top";
            var affixedName = name + affix;
            return ConfiguredModel.builder().modelFile(provider.models().cross(affixedName, provider.getBlockTexture(affixedName))).build();
        });
    });

    /**
     * Generates a leaves model and blockstate to match.
     */
    public static ChromaticaBlockStateSmith<Block> LEAVES_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        provider.simpleBlock(block, provider.models().leavesBlockModel(block));
    });

    /**
     * Generates a log block model and state, or any pillar-like block really.
     */
    public static ChromaticaBlockStateSmith<RotatedPillarBlock> ROTATED_PILLAR_BLOCK = new ChromaticaBlockStateSmith<>(RotatedPillarBlock.class, (block, provider) -> {
        provider.logBlock(block);
    });

    /**
     * Generates an axis oriented block model and state.
     */
    public static ChromaticaBlockStateSmith<RotatedPillarBlock> AXIS_BLOCK = new ChromaticaBlockStateSmith<>(RotatedPillarBlock.class, (block, provider) -> {
        provider.axisBlock(block);
    });

    public static ChromaticaBlockStateSmith<Block> BOTTOM_TOP_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        provider.getVariantBuilder(block).forAllStates(state -> {
            var model = provider.models().cubeBottomTop(block);
            return ConfiguredModel.builder().modelFile(model).build();
        });
    });


    public static ChromaticaBlockStateSmith<Block> ORIENTABLE_WITH_BOTTOM_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var model = provider.models().orientableWithBottom(block, true);
        provider.horizontalBlock(block, f -> model, 180);
    });

    /**
     * Generates a wood block model and state, one of those 6-sided log blocks mainly used for building or by some tree mods for whatever reason.
     */
    public static ChromaticaBlockStateSmith<RotatedPillarBlock> WOOD_BLOCK = new ChromaticaBlockStateSmith<>(RotatedPillarBlock.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_wood", "") + "_log";
        var logTexture = provider.getBlockTexture(textureName);
        provider.axisBlock(block, logTexture, logTexture);
    });

    /**
     * Generates a directional block model and state.
     */
    public static ChromaticaBlockStateSmith<Block> DIRECTIONAL_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = provider.getBlockTexture(name);
        var directionalModel = provider.models().cubeColumnHorizontal(name, textureName, textureName.withSuffix("_top"));
        provider.directionalBlock(block, directionalModel);
    });

    /**
     * Generates a horizontal block model and state.
     */
    public static ChromaticaBlockStateSmith<Block> HORIZONTAL_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = provider.getBlockTexture(name);
        var horizontalModel = provider.models().cubeAll(name, textureName);
        provider.horizontalBlock(block, horizontalModel);
    });

    /**
     * Generates a glazed terracotta based block model and state.
     */
    public static ChromaticaBlockStateSmith<Block> GLAZED_TERRACOTTA_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = provider.getBlockTexture(name);
        var model = provider.models().withExistingParent(name, ResourceLocation.parse("block/template_glazed_terracotta")).texture("pattern", textureName);
        provider.horizontalBlock(block, model);
    });

    /**
     * Generates a carpet blockstate.
     */
    public static ChromaticaBlockStateSmith<Block> CARPET_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = provider.getBlockTexture(name.replace("_carpet", ""));
        var model = provider.models().carpet(name, textureName);
        provider.simpleBlock(block, model);
    });

    /**
     * Generates a redstone lamp based block model and state.
     */
    public static ChromaticaBlockStateSmith<Block> LAMP_BLOCK = new ChromaticaBlockStateSmith<>(Block.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        provider.getVariantBuilder(block).forAllStates(s -> {
            boolean value = s.getValue(BlockStateProperties.LIT);
            var path = name + (value ? "_lit" : "");
            var texture = provider.getBlockTexture(path);
            var model = provider.models().cubeAll(path, texture);
            return ConfiguredModel.builder().modelFile(model).build();
        });
    });

    /**
     * Generates a stairs block model and state.
     */
    public static ChromaticaBlockStateSmith<StairBlock> STAIRS_BLOCK = new ChromaticaBlockStateSmith<>(StairBlock.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_stairs", "");
        provider.stairsBlock(block, provider.getBlockTexture(textureName));
    });

    /**
     * Generates a slab block model and state.
     */
    public static ChromaticaBlockStateSmith<SlabBlock> SLAB_BLOCK = new ChromaticaBlockStateSmith<>(SlabBlock.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_slab", "");
        provider.slabBlock(block, provider.getBlockTexture(textureName), provider.getBlockTexture(textureName));
    });

    /**
     * Generates a wall block model and state.
     */
    public static ChromaticaBlockStateSmith<WallBlock> WALL_BLOCK = new ChromaticaBlockStateSmith<>(WallBlock.class, ChromaticaItemModelSmithTypes.WALL_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_wall", "");
        provider.wallBlock(block, provider.getBlockTexture(textureName));
    });

    /**
     * Generates a fence block model and state.
     */
    public static ChromaticaBlockStateSmith<FenceBlock> FENCE_BLOCK = new ChromaticaBlockStateSmith<>(FenceBlock.class, ChromaticaItemModelSmithTypes.FENCE_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_fence", "");
        provider.fenceBlock(block, provider.getBlockTexture(textureName));
    });

    /**
     * Generates a fence gate block model and state.
     */
    public static ChromaticaBlockStateSmith<FenceGateBlock> FENCE_GATE_BLOCK = new ChromaticaBlockStateSmith<>(FenceGateBlock.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_fence_gate", "");
        provider.fenceGateBlock(block, provider.getBlockTexture(textureName));
    });

    /**
     * Generates a pressure plate block model and state.
     */
    public static ChromaticaBlockStateSmith<PressurePlateBlock> PRESSURE_PLATE_BLOCK = new ChromaticaBlockStateSmith<>(PressurePlateBlock.class, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("_pressure_plate", "");
        provider.pressurePlateBlock(block, provider.getBlockTexture(textureName));
    });

    /**
     * Generates a button block model and state.
     */
    public static ChromaticaBlockStateSmith<ButtonBlock> BUTTON_BLOCK = new ChromaticaBlockStateSmith<>(ButtonBlock.class, ChromaticaItemModelSmithTypes.BUTTON_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        var texture = provider.getBlockTexture(name.replace("_button", ""));
        provider.buttonBlock(block, texture);
        provider.models().withExistingParent(name + "_inventory", ResourceLocation.parse("block/button_inventory")).texture("texture", texture);
    });

    /**
     * DOOR.
     */
    public static ChromaticaBlockStateSmith<DoorBlock> DOOR_BLOCK = new ChromaticaBlockStateSmith<>(DoorBlock.class, ChromaticaItemModelSmithTypes.GENERATED_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        provider.doorBlock(block, provider.getBlockTexture(name + "_bottom"), provider.getBlockTexture(name + "_top"));
    });

    /**
     * Generates a trapdoor block model and state.
     */
    public static ChromaticaBlockStateSmith<TrapDoorBlock> TRAPDOOR_BLOCK = new ChromaticaBlockStateSmith<>(TrapDoorBlock.class, ChromaticaItemModelSmithTypes.TRAPDOOR_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        provider.trapdoorBlock(block, provider.getBlockTexture(name), true);
    });

    /**
     * Generates a standing torch block model and state. Wall torch not included.
     */
    public static ChromaticaBlockStateSmith<TorchBlock> TORCH_BLOCK = new ChromaticaBlockStateSmith<>(TorchBlock.class, ChromaticaItemModelSmithTypes.BLOCK_TEXTURE_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        var torchModel = provider.models().torch(provider.getBlockName(block), provider.getBlockTexture(name));
        provider.getVariantBuilder(block).forAllStates(s -> ConfiguredModel.builder().modelFile(torchModel).build());
    });

    /**
     * Generates a wall torch block model and state. Standing torch not included.
     */
    public static ChromaticaBlockStateSmith<WallTorchBlock> WALL_TORCH_BLOCK = new ChromaticaBlockStateSmith<>(WallTorchBlock.class, ChromaticaItemModelSmithTypes.NO_DATAGEN, (block, provider) -> {
        var name = provider.getBlockName(block);
        var textureName = name.replace("wall_", "");
        var torchModel = provider.models().torchWall(provider.getBlockName(block), provider.getBlockTexture(textureName));
        provider.horizontalBlock(block, torchModel, 90);
    });

    /**
     * Generates a wooden sign block model and state. Works for both standing, and wall oriented signs and also for hanging sign variants
     */
    public static ChromaticaBlockStateSmith<SignBlock> WOODEN_SIGN_BLOCK = new ChromaticaBlockStateSmith<>(SignBlock.class, ChromaticaItemModelSmithTypes.GENERATED_ITEM, (block, provider) -> {
        var name = provider.getBlockName(block);
        var particleTextureName = name.replace("_wall", "").replace("_sign", "").replace("_hanging", "") + "_planks";
        provider.getVariantBuilder(block).partialState().addModels(ConfiguredModel.builder().modelFile(provider.models().sign(name, provider.getBlockTexture(particleTextureName))).build());
    });


    /**
     * Generates a crop block model, based on the provided int property.
     */
    public static ChromaticaBlockStateWithPropertySmith<Block> CROP_MODEL_BLOCK = new ChromaticaBlockStateWithPropertySmith<>(Block.class, ChromaticaItemModelSmithTypes.CROSS_MODEL_ITEM, (block, property, provider) -> {
        var name = provider.getBlockName(block);
        provider.getVariantBuilder(block).forAllStates(blockState -> {
            int propertySuffix = provider.getIntProperty(blockState, property);
            var path = name + "_" + propertySuffix;
            var texture = provider.getBlockTexture(path);
            var model = provider.models().crop(path, texture);
            return ConfiguredModel.builder().modelFile(model).build();
        });
    });

    /**
     * Generates cross block models, based on the provided int property.
     */
    public static ChromaticaBlockStateWithPropertySmith<Block> CROSS_MODEL_WITH_AGE_BLOCK = new ChromaticaBlockStateWithPropertySmith<>(Block.class, ChromaticaItemModelSmithTypes.CROSS_MODEL_ITEM, (block, property, provider) -> {
        var name = provider.getBlockName(block);
        provider.getVariantBuilder(block).forAllStates(blockState -> {
            int propertySuffix = provider.getIntProperty(blockState, property);
            var path = name + "_" + propertySuffix;
            var texture = provider.getBlockTexture(path);
            var model = provider.models().cross(path, texture);
            return ConfiguredModel.builder().modelFile(model).build();
        });
    });

    /**
     * Generates a potted plant block model and state.
     */
    public static ChromaticaBlockStateSmith<FlowerPotBlock> POTTED_PLANT = new ChromaticaBlockStateSmith<>(FlowerPotBlock.class, ChromaticaItemModelSmithTypes.NO_DATAGEN, (block, provider) -> {
        var name = provider.getBlockName(block);
        var texture = provider.getBlockTexture(name.replace("potted_", ""));
        provider.simpleBlock(block, provider.models().withExistingParent(name, ResourceLocation.withDefaultNamespace("block/flower_pot_cross")).texture("plant", texture));
    });
}