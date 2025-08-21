package com.phoen1x.mixin;

import com.phoen1x.impl.item.SpanishDelightPolyBaseItem;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.core.api.other.PolymerStatusEffect;
import io.github.macuguita.item.ModItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.registry.ModEffects;

@Mixin(ModItems.class)
public class SpanishDelightItemRegistryMixin {
    @Inject(method = "registerItem(Ljava/lang/String;Ljava/util/function/Function;Lnet/minecraft/item/Item$Settings;)Lnet/minecraft/item/Item;", at = @At("TAIL"))
    private static void polymerify(String name, java.util.function.Function<Item.Settings, Item> itemFactory, Item.Settings settings, CallbackInfoReturnable<Item> cir) {
        Item item = cir.getReturnValue();
        PolymerItem polymerItem = new SpanishDelightPolyBaseItem(item);
        PolymerItem.registerOverlay(item, polymerItem);

        if (item.getComponents().get(DataComponentTypes.FOOD) != null) {
            if (name.equals("spanish_tortilla") || name.equals("croquettes") || name.equals("gazpacho") || name.equals("pantumaca")) {
                PolymerStatusEffect.registerOverlay(ModEffects.NOURISHMENT.value());
            } else if (name.equals("paella") || name.equals("pil_pil_cod") || name.equals("brava_potatoes") || name.equals("churro") || name.equals("fried_squid_ring")) {
                PolymerStatusEffect.registerOverlay(ModEffects.COMFORT.value());
            }
        }
    }
}