package dev.uraneptus.chromatica.fabricated_mixin;

import dev.uraneptus.chromatica.ConvertibleCondition;
import dev.uraneptus.chromatica.fake_fabric.FabricAnyModsLoadedCondition;
import dev.uraneptus.chromatica.fake_fabric.FakeFabricCondition;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

@Mixin(ModLoadedCondition.class)
public abstract class ModLoadedConditionMixin implements ConvertibleCondition {

    @Shadow
    public abstract String modid();

    @Override
    public FakeFabricCondition fabricatedconditions_convert() {
        //TODO check if there's a way to respect parent or condition
        return new FabricAnyModsLoadedCondition(List.of(modid()));
    }
}
