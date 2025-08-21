package com.phoen1x.mixin;

import eu.pb4.polymer.core.api.item.PolymerItemGroupUtils;
import io.github.macuguita.item.ModItemGroups;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ModItemGroups.class)
public class SpanishDelightCreativeTabRegistryMixin {
    @Redirect(method = "<clinit>", at = @At(value = "INVOKE", target = "Lnet/minecraft/registry/Registry;register(Lnet/minecraft/registry/Registry;Lnet/minecraft/util/Identifier;Ljava/lang/Object;)Ljava/lang/Object;"))
    private static Object polymerify(Registry<?> registry, Identifier id, Object entry) {
        if (entry instanceof ItemGroup) {
            PolymerItemGroupUtils.registerPolymerItemGroup(id, (ItemGroup) entry);
        }
        return entry;
    }
}