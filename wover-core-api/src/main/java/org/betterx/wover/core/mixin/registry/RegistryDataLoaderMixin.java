package org.betterx.wover.core.mixin.registry;

import net.minecraft.resources.RegistryDataLoader;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(RegistryDataLoader.class)
public class RegistryDataLoaderMixin {
    @Accessor("WORLDGEN_REGISTRIES")
    @Mutable
    static void wt_set_WORLDGEN_REGISTRIES(List<RegistryDataLoader.RegistryData<?>> list) {
        //SHADOWED
    }

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void wover_init(CallbackInfo ci) {
        // Intentionally no-op: avoid referencing split module classes from injected MC code in datagen/dev.
    }

    //loadContentsFromManager was removed in 26.2 (registry loading was split into RegistryLoadTask
    //subclasses); the bootstrap now happens in RegistryLoadTaskMixin#wover_bootstrapBeforeFreeze

    //we moved this over to the register Method in MappedRegistryMixin to catch all registered values, even those
    //that are registered at run time and not loaded from a datapack
//    @ModifyArg(
//            method = "loadElementFromResource",
//            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/WritableRegistry;register(Lnet/minecraft/resources/ResourceKey;Ljava/lang/Object;Lnet/minecraft/core/RegistrationInfo;)Lnet/minecraft/core/Holder$Reference;")
//    )
//    private static <T> T wover_loadElementFromResource(
//            ResourceKey<T> resourceKey,
//            T value,
//            RegistrationInfo registrationInfo
//    ) {
//        DatapackLoadElementImpl.didLoadFromDatapack(resourceKey, value);
//        return value;
//    }

}
