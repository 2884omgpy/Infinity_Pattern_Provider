package com._2884omgpy.infinitypatternprovider.mixin;

import net.minecraft.world.item.component.ItemContainerContents;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemContainerContents.class)
public abstract class ItemContainerContentsMixin
{
    @Shadow
    @Final
    @Mutable
    private static int MAX_SIZE;

    @ModifyConstant(method = "<init>(Lnet/minecraft/core/NonNullList;)V", constant = @Constant(intValue = 256))
    private int infinityPatternProvider$cancelConstructorLimit(int original)
    {
        return Integer.MAX_VALUE;
    }

    @ModifyConstant(method = "<clinit>", constant = @Constant(intValue = 256))
    private static int infinityPatternProvider$cancelCodecLimits(int original)
    {
        return Integer.MAX_VALUE;
    }

    @Inject(method = "<clinit>", at = @At("RETURN"))
    private static void infinityPatternProvider$cancelMaxSizeField(CallbackInfo ci)
    {
        MAX_SIZE = Integer.MAX_VALUE;
    }
}
