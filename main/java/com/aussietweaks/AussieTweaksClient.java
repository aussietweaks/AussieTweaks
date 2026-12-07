package com.aussietweaks;

import com.aussietweaks.client.render.CopperShieldRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class AussieTweaksClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Registry.register(
                BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
                Identifier.fromNamespaceAndPath("aussietweaks", "copper_shield"),
                CopperShieldRenderer.Unbaked.MAP_CODEC

        );


    }
}