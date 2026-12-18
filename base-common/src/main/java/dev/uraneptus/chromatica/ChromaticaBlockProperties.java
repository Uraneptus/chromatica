package dev.uraneptus.chromatica;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/**
 * An extension of Block Properties designed to interface with {@link ChromaticaDatagenBlockData}
 * Some of these values are optional; they only get added during datagen.
 */
@SuppressWarnings({"UnusedReturnValue", "unused"})
public class ChromaticaBlockProperties extends BlockBehaviour.Properties {

    public enum BlockRenderType {
        SOLID("solid"),
        CUTOUT("cutout"),
        CUTOUT_MIPPED("cutout_mipped"),
        CUTOUT_MIPPED_ALL("cutout_mipped_all"), //Mipped All is a neo only thing refer to NamedRenderTypeManager
        TRANSLUCENT("translucent"),
        TRIPWIRE("tripwire");

        private final ResourceLocation location;

        BlockRenderType(String name) {
            this.location = ResourceLocation.withDefaultNamespace(name);
        }

        public ResourceLocation getLocation() {
            return location;
        }
    }

    public BlockRenderType blockRenderType = BlockRenderType.SOLID;

    public ChromaticaBlockProperties() {
        super();
    }

    public static ChromaticaBlockProperties of() {
        return new ChromaticaBlockProperties();
    }

    public ChromaticaBlockProperties copy() {
        return copy(this);
    }

    public static ChromaticaBlockProperties copy(BlockBehaviour behaviour) {
        return copy(behaviour.properties);
    }

    public static ChromaticaBlockProperties copy(BlockBehaviour.Properties properties) {
        ChromaticaBlockProperties copy = ChromaticaBlockProperties.of();
        copy.destroyTime = properties.destroyTime;
        copy.explosionResistance = properties.explosionResistance;
        copy.hasCollision = properties.hasCollision;
        copy.isRandomlyTicking = properties.isRandomlyTicking;
        copy.lightEmission = properties.lightEmission;
        copy.mapColor = properties.mapColor;
        copy.soundType = properties.soundType;
        copy.friction = properties.friction;
        copy.speedFactor = properties.speedFactor;
        copy.dynamicShape = properties.dynamicShape;
        copy.canOcclude = properties.canOcclude;
        copy.isAir = properties.isAir;
        copy.requiresCorrectToolForDrops = properties.requiresCorrectToolForDrops;
        copy.jumpFactor = properties.jumpFactor;
        copy.drops = properties.drops;
        copy.ignitedByLava = properties.ignitedByLava;
        copy.forceSolidOn = properties.forceSolidOn;
        copy.pushReaction = properties.pushReaction;
        copy.spawnTerrainParticles = properties.spawnTerrainParticles;
        copy.instrument = properties.instrument;
        copy.replaceable = properties.replaceable;
        copy.isValidSpawn = properties.isValidSpawn;
        copy.isRedstoneConductor = properties.isRedstoneConductor;
        copy.isSuffocating = properties.isSuffocating;
        copy.isViewBlocking = properties.isViewBlocking;
        copy.emissiveRendering = properties.emissiveRendering;
        copy.requiredFeatures = properties.requiredFeatures;
        copy.offsetFunction = properties.offsetFunction;
        copy.hasPostProcess = properties.hasPostProcess;

        if (properties instanceof ChromaticaBlockProperties from) {
            from.copyDatagenDataTo(copy);
            copy.blockRenderType = from.blockRenderType;
        }

        return copy;
    }


    public ChromaticaBlockProperties offsetFunction(BlockBehaviour.OffsetFunction offsetFunction) {
        this.offsetFunction = offsetFunction;
        return this;
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties offsetType(@NotNull BlockBehaviour.OffsetType pOffsetType) {
        return (ChromaticaBlockProperties) super.offsetType(pOffsetType);
    }

    @DatagenOnly
    public ChromaticaBlockProperties addDatagenData(Consumer<ChromaticaDatagenBlockData> function) {
        if (ChromaticaCore.PLAT_HELPER.isDuringDatagen()) {
            function.accept(getDatagenData());
        }
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties copyDatagenDataTo(ChromaticaBlockProperties to) {
        if (ChromaticaCore.PLAT_HELPER.isDuringDatagen()) {
            ChromaticaDatagenBlockData.copyDatagenDataFrom(this, to);
        }
        return this;
    }

    @DatagenOnly
    public ChromaticaDatagenBlockData getDatagenData() {
        return ChromaticaDatagenBlockData.getDatagenData(this);
    }

    @DatagenOnly
    public ChromaticaBlockProperties addTag(TagKey<Block> tag) {
        addDatagenData(d -> d.addTag(tag));
        return this;
    }

    @DatagenOnly
    @SafeVarargs
    public final ChromaticaBlockProperties addTags(TagKey<Block>... tags) {
        addDatagenData(d -> d.addTags(tags));
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties addTag(ChromaticaBlockItemTagBundle tag) {
        addDatagenData(d -> d.addTag(tag));
        return this;
    }

    @DatagenOnly
    public final ChromaticaBlockProperties addTags(ChromaticaBlockItemTagBundle... tags) {
        addDatagenData(d -> d.addTags(tags));
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties noLootDatagen() {
        addDatagenData(ChromaticaDatagenBlockData::noLootDatagen);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties lootDropSelf() {
        addDatagenData(ChromaticaDatagenBlockData::lootDropSelf);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsPickaxe() {
        addDatagenData(ChromaticaDatagenBlockData::needsPickaxe);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsAxe() {
        addDatagenData(ChromaticaDatagenBlockData::needsAxe);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsShovel() {
        addDatagenData(ChromaticaDatagenBlockData::needsShovel);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsHoe() {
        addDatagenData(ChromaticaDatagenBlockData::needsHoe);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsStone() {
        addDatagenData(ChromaticaDatagenBlockData::needsStone);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsIron() {
        addDatagenData(ChromaticaDatagenBlockData::needsIron);
        return this;
    }

    @DatagenOnly
    public ChromaticaBlockProperties needsDiamond() {
        addDatagenData(ChromaticaDatagenBlockData::needsDiamond);
        return this;
    }

    public ChromaticaBlockProperties setCutout() {
        return setRenderType(BlockRenderType.CUTOUT);
    }

    public ChromaticaBlockProperties setTranslucent() {
        return setRenderType(BlockRenderType.TRANSLUCENT);
    }

    public ChromaticaBlockProperties setRenderType(BlockRenderType renderType) {
        addDatagenData(d -> d.setRenderType(renderType));
        this.blockRenderType = renderType;
        return this;
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties noCollission() {
        return (ChromaticaBlockProperties) super.noCollission();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties noOcclusion() {
        return (ChromaticaBlockProperties) super.noOcclusion();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties friction(float friction) {
        return (ChromaticaBlockProperties) super.friction(friction);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties speedFactor(float factor) {
        return (ChromaticaBlockProperties) super.speedFactor(factor);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties jumpFactor(float factor) {
        return (ChromaticaBlockProperties) super.jumpFactor(factor);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties sound(@NotNull SoundType type) {
        return (ChromaticaBlockProperties) super.sound(type);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties lightLevel(@NotNull ToIntFunction<BlockState> lightMap) {
        return (ChromaticaBlockProperties) super.lightLevel(lightMap);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties strength(float destroyTime, float explosionResistance) {
        return (ChromaticaBlockProperties) super.strength(destroyTime, explosionResistance);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties instabreak() {
        return (ChromaticaBlockProperties) super.instabreak();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties strength(float strength) {
        return (ChromaticaBlockProperties) super.strength(strength);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties randomTicks() {
        return (ChromaticaBlockProperties) super.randomTicks();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties dynamicShape() {
        return (ChromaticaBlockProperties) super.dynamicShape();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties noLootTable() {
        noLootDatagen();
        return (ChromaticaBlockProperties) super.noLootTable();
    }

    @Override
    @NotNull
    //@SuppressWarnings("deprecation")
    public ChromaticaBlockProperties dropsLike(@NotNull Block block) {
        noLootDatagen();
        return (ChromaticaBlockProperties) super.dropsLike(block);
    }

    /* Is a neoforge thing
    @Override
    @NotNull
    public LodestoneBlockProperties lootFrom(@NotNull Supplier<? extends Block> blockIn) {
        noLootDatagen();
        return (LodestoneBlockProperties) super.lootFrom(blockIn);
    }

     */

    @Override
    @NotNull
    public ChromaticaBlockProperties air() {
        return (ChromaticaBlockProperties) super.air();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties isValidSpawn(@NotNull BlockBehaviour.StateArgumentPredicate<EntityType<?>> predicate) {
        return (ChromaticaBlockProperties) super.isValidSpawn(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties isRedstoneConductor(@NotNull BlockBehaviour.StatePredicate predicate) {
        return (ChromaticaBlockProperties) super.isRedstoneConductor(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties isSuffocating(@NotNull BlockBehaviour.StatePredicate predicate) {
        return (ChromaticaBlockProperties) super.isSuffocating(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties isViewBlocking(@NotNull BlockBehaviour.StatePredicate predicate) {
        return (ChromaticaBlockProperties) super.isViewBlocking(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties hasPostProcess(@NotNull BlockBehaviour.StatePredicate predicate) {
        return (ChromaticaBlockProperties) super.hasPostProcess(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties emissiveRendering(@NotNull BlockBehaviour.StatePredicate predicate) {
        return (ChromaticaBlockProperties) super.emissiveRendering(predicate);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties requiresCorrectToolForDrops() {
        return (ChromaticaBlockProperties) super.requiresCorrectToolForDrops();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties mapColor(@NotNull Function<BlockState, MapColor> p_285406_) {
        return (ChromaticaBlockProperties) super.mapColor(p_285406_);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties mapColor(@NotNull DyeColor p_285331_) {
        return (ChromaticaBlockProperties) super.mapColor(p_285331_);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties mapColor(@NotNull MapColor p_285137_) {
        return (ChromaticaBlockProperties) super.mapColor(p_285137_);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties destroyTime(float destroyTime) {
        return (ChromaticaBlockProperties) super.destroyTime(destroyTime);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties explosionResistance(float explosionResistance) {
        return (ChromaticaBlockProperties) super.explosionResistance(explosionResistance);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties ignitedByLava() {
        return (ChromaticaBlockProperties) super.ignitedByLava();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties liquid() {
        return (ChromaticaBlockProperties) super.liquid();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties forceSolidOn() {
        return (ChromaticaBlockProperties) super.forceSolidOn();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties pushReaction(@NotNull PushReaction p_278265_) {
        return (ChromaticaBlockProperties) super.pushReaction(p_278265_);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties noTerrainParticles() {
        return (ChromaticaBlockProperties) super.noTerrainParticles();
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties requiredFeatures(FeatureFlag @NotNull ... pRequiredFeatures) {
        return (ChromaticaBlockProperties) super.requiredFeatures(pRequiredFeatures);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties instrument(@NotNull NoteBlockInstrument p_282170_) {
        return (ChromaticaBlockProperties) super.instrument(p_282170_);
    }

    @Override
    @NotNull
    public ChromaticaBlockProperties replaceable() {
        return (ChromaticaBlockProperties) super.replaceable();
    }
}