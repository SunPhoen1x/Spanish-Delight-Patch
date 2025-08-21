package com.phoen1x.mixin;

import com.phoen1x.impl.block.SpanishDelightBaseFactoryBlock;
import com.phoen1x.impl.block.SpanishDelightStatePolymerBlock;
import com.phoen1x.impl.item.SpanishDelightPolyBaseItem;
import eu.pb4.factorytools.api.block.model.generic.BlockStateModelManager;
import eu.pb4.polymer.blocks.api.BlockModelType;
import eu.pb4.polymer.core.api.block.PolymerBlock;
import eu.pb4.polymer.core.api.item.PolymerItem;
import eu.pb4.polymer.virtualentity.api.BlockWithElementHolder;
import io.github.macuguita.SpanishDelightRefabricated;
import io.github.macuguita.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Function;

@Mixin(ModBlocks.class)
public class SpanishDelightBlockRegistryMixin {
    @Inject(method = "registerBlock(Ljava/lang/String;Ljava/util/function/Function;Lnet/minecraft/block/AbstractBlock$Settings;Z)Lnet/minecraft/block/Block;", at = @At("TAIL"))
    private static void polymerify(String name, Function<net.minecraft.block.AbstractBlock.Settings, Block> blockFactory, net.minecraft.block.AbstractBlock.Settings settings, boolean shouldRegisterItem, CallbackInfoReturnable<Block> cir) {
        Block block = cir.getReturnValue();
        polymerifyBlock(name, block);
    }

    @Inject(method = "registerBlock(Ljava/lang/String;Ljava/util/function/Function;Lnet/minecraft/block/AbstractBlock$Settings;Z)Lnet/minecraft/block/Block;", at = @At("TAIL"))
    private static void polymerifyItem(String name, Function<net.minecraft.block.AbstractBlock.Settings, Block> blockFactory, net.minecraft.block.AbstractBlock.Settings settings, boolean shouldRegisterItem, CallbackInfoReturnable<Block> cir) {
        if (shouldRegisterItem) {
            Item item = Registries.ITEM.get(Identifier.of(SpanishDelightRefabricated.MOD_ID, name));
            if (item != null) {
                PolymerItem polymerItem = new SpanishDelightPolyBaseItem(item);
                PolymerItem.registerOverlay(item, polymerItem);
            }
        }
    }

    private static void polymerifyBlock(String name, Block block) {
        Identifier blockId = Identifier.of(SpanishDelightRefabricated.MOD_ID, name);
        BlockStateModelManager.addBlock(blockId, block);
        PolymerBlock overlay = SpanishDelightStatePolymerBlock.of(block, BlockModelType.BIOME_PLANT_BLOCK);

        PolymerBlock.registerOverlay(block, overlay);
        if (overlay instanceof BlockWithElementHolder blockWithElementHolder) {
            BlockWithElementHolder.registerOverlay(block, blockWithElementHolder);
        }
    }
}