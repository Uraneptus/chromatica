package dev.uraneptus.chromatica_sound;

import dev.uraneptus.chromatica.sound.RegistryReadyBlockSoundType;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.Consumer;

@SuppressWarnings("unused")
public abstract class ChromaticaBlockSoundEventSystem extends ChromaticaSoundEventSystem {

    public static ChromaticaBlockSoundEventSystem INSTANCE;

    public ChromaticaBlockSoundEventSystem(PackOutput packOutput, String modId, ExistingFileHelper existingFileHelper) {
        super(packOutput, modId, existingFileHelper);
        INSTANCE = this;
    }

    public void add(RegistryReadyBlockSoundType soundType, String path) {
        add(soundType, path, c -> {
        });
    }

    public void add(RegistryReadyBlockSoundType soundType, String path, Consumer<ChromaticaBlockSoundEventBuilder> modifier) {
        var builder = ChromaticaBlockSoundEventBuilder.create(path, soundType);
        modifier.accept(builder);
        builder.addSounds();
    }

    public SoundEventBuilderBlueprint blueprint(String path) {
        return blueprint(path, c -> {
        });
    }

    public SoundEventBuilderBlueprint blueprint(String path, Consumer<ChromaticaBlockSoundEventBuilder> modifier) {
        return new SoundEventBuilderBlueprint(path, modifier);
    }

    @SuppressWarnings("UnusedReturnValue")
    public static class SoundEventBuilderBlueprint {
        protected final String path;
        protected Consumer<ChromaticaBlockSoundEventBuilder> modifier;

        public SoundEventBuilderBlueprint(String path, Consumer<ChromaticaBlockSoundEventBuilder> modifier) {
            this.path = path;
            this.modifier = modifier;
        }

        public SoundEventBuilderBlueprint modify(Consumer<ChromaticaBlockSoundEventBuilder> extraModifier) {
            modifier = modifier.andThen(extraModifier);
            return this;
        }

        public SoundEventBuilderBlueprint addAll(RegistryReadyBlockSoundType... soundTypes) {
            for (RegistryReadyBlockSoundType soundType : soundTypes) {
                add(soundType);
            }
            return this;
        }

        public SoundEventBuilderBlueprint add(RegistryReadyBlockSoundType soundType) {
            INSTANCE.add(soundType, path, modifier);
            return this;
        }

        public SoundEventBuilderBlueprint add(RegistryReadyBlockSoundType soundType, Consumer<ChromaticaBlockSoundEventBuilder> extraModifier) {
            INSTANCE.add(soundType, path, modifier.andThen(extraModifier));
            return this;
        }
    }
}