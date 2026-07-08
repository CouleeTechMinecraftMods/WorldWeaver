package org.betterx.wover.block.mixin;

import org.betterx.wover.block.impl.ModelProviderExclusions;

import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Block;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;
import java.util.stream.Stream;

/*
 * The vanilla Model provider will fail, if it does not include a model for every registered block
 * We provide a method to exclude blocks from that check...
 */
@Mixin(targets = "net.minecraft.client.data.models.ModelProvider$BlockStateGeneratorCollector")
public class ModelProviderMixin {
    // In 26.2 the containsKey-check moved into a lambda inside validate(), so we wrap the
    // Stream.filter call that selects blocks with missing definitions and additionally
    // drop all excluded blocks from that selection.
    @WrapOperation(method = "validate", at = @At(value = "INVOKE", target = "Ljava/util/stream/Stream;filter(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;"))
    private Stream<?> wover_notExcluded(Stream<?> instance, Predicate<Object> missingDefinition, Operation<Stream<?>> original) {
        return original.call(
                instance,
                (Predicate<Object>) (holder -> missingDefinition.test(holder)
                        && !ModelProviderExclusions.isExcluded((Block) ((Holder<?>) holder).value()))
        );
    }
}
