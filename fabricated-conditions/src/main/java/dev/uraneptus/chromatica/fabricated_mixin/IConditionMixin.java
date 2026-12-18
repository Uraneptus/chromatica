package dev.uraneptus.chromatica.fabricated_mixin;

import dev.uraneptus.chromatica.ConvertibleCondition;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ICondition.class)
public interface IConditionMixin extends ConvertibleCondition {



}
