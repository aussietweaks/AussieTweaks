package com.aussietweaks.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import com.mojang.serialization.MapCodec;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.equipment.ShieldModel;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Unit;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

@Environment(EnvType.CLIENT)
public class CopperShieldRenderer implements SpecialModelRenderer<DataComponentMap> {
    public static final Transformation DEFAULT_TRANSFORMATION = new Transformation(
            (Vector3fc) null, (Quaternionfc) null, new Vector3f(1.0F, -1.0F, -1.0F), (Quaternionfc) null
    );

    public static final SpriteId COPPER_SHIELD_BASE = new SpriteId(
            Sheets.SHIELD_SHEET,
            Identifier.fromNamespaceAndPath("aussietweaks", "entity/shield/copper_shield_base")
    );
    public static final SpriteId COPPER_SHIELD_NO_PATTERN = new SpriteId(
            Sheets.SHIELD_SHEET,
            Identifier.fromNamespaceAndPath("aussietweaks", "entity/shield/copper_shield_nopattern")
    );

    private final SpriteGetter sprites;
    private final ShieldModel model;

    public CopperShieldRenderer(final SpriteGetter sprites, final ShieldModel model) {
        this.sprites = sprites;
        this.model = model;
    }

    @Override
    public @Nullable DataComponentMap extractArgument(final ItemStack stack) {
        return stack.immutableComponents();
    }

    @Override
    public void submit(
            final @Nullable DataComponentMap components,
            final PoseStack poseStack,
            final SubmitNodeCollector submitNodeCollector,
            final int lightCoords,
            final int overlayCoords,
            final boolean hasFoil,
            final int outlineColor
    ) {
        BannerPatternLayers patterns = components != null
                ? components.getOrDefault(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY)
                : BannerPatternLayers.EMPTY;
        DyeColor baseColor = components != null ? components.get(DataComponents.BASE_COLOR) : null;
        boolean hasPatterns = !patterns.layers().isEmpty() || baseColor != null;
        SpriteId base = hasPatterns ? COPPER_SHIELD_BASE : COPPER_SHIELD_NO_PATTERN;

        if (hasFoil && !hasPatterns) {
            submitNodeCollector.submitModel(
                    this.model,
                    Unit.INSTANCE,
                    poseStack,
                    RenderTypes.entitySolidGlint(base.atlasLocation()),
                    lightCoords,
                    overlayCoords,
                    -1,
                    this.sprites.get(base),
                    outlineColor
            );
        } else {
            submitNodeCollector.submitModel(
                    this.model,
                    Unit.INSTANCE,
                    poseStack,
                    lightCoords,
                    overlayCoords,
                    -1,
                    base,
                    this.sprites,
                    outlineColor
            );
        }

        if (hasPatterns) {
            BannerRenderer.submitPatterns(
                    this.sprites,
                    poseStack,
                    submitNodeCollector,
                    lightCoords,
                    overlayCoords,
                    this.model,
                    Unit.INSTANCE,
                    false,
                    Objects.requireNonNullElse(baseColor, DyeColor.WHITE),
                    patterns
            );
            if (hasFoil) {
                submitNodeCollector.order(patterns.layers().size() + 2).submitModel(
                        this.model,
                        Unit.INSTANCE,
                        poseStack,
                        RenderTypes.patternedShieldGlint(),
                        lightCoords,
                        overlayCoords,
                        -1,
                        this.sprites.get(base),
                        0
                );
            }
        }
    }

    @Override
    public void getExtents(final Consumer<Vector3fc> output) {
        PoseStack poseStack = new PoseStack();
        this.model.root().getExtentsForGui(poseStack, output);
    }

    @Environment(EnvType.CLIENT)
    public static record Unbaked() implements SpecialModelRenderer.Unbaked<DataComponentMap> {
        public static final Unbaked INSTANCE = new Unbaked();
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public CopperShieldRenderer bake(final SpecialModelRenderer.BakingContext context) {
            return new CopperShieldRenderer(
                    context.sprites(),
                    new ShieldModel(context.entityModelSet().bakeLayer(ModelLayers.SHIELD))
            );
        }
    }
}