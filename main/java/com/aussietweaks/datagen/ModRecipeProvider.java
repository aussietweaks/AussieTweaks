package com.aussietweaks.datagen;

import com.aussietweaks.AussieTweaks;
import com.aussietweaks.item.ModItems;
import com.aussietweaks.tags.ModTags;
import com.azure.json.models.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.client.color.item.Potion;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.predicates.PotionsPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.client.color.item.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        BootstrapContext<Advancement> BootstrapContext = advancements;
        return new RecipeProvider(recipes, BootstrapContext) {
            @Override
            public void buildRecipes() {

                oreSmelting(
                        List.of(ModItems.AXOLOTL_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.FRIED_AXOLOTL, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                        Ingredient.of(ModItems.AXOLOTL_MEAT),
                        RecipeCategory.FOOD,
                        ModItems.FRIED_AXOLOTL,
                        0.1f,
                        600
                        )
                        .unlockedBy(getHasName(ModItems.AXOLOTL_MEAT), has(ModItems.AXOLOTL_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "fried_axolotl_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.AXOLOTL_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.FRIED_AXOLOTL,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.FRIED_AXOLOTL), has(ModItems.FRIED_AXOLOTL))
                        .save(output, AussieTweaks.id("fried_axolotl_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.ARMADILLO_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.COOKED_ARMADILLO_MEAT, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.ARMADILLO_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_ARMADILLO_MEAT,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.ARMADILLO_MEAT), has(ModItems.ARMADILLO_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "cooked_armadillo_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.ARMADILLO_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_ARMADILLO_MEAT,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.ARMADILLO_MEAT), has(ModItems.ARMADILLO_MEAT))
                        .save(output, AussieTweaks.id("cooked_armadillo_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.BAT_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.COOKED_BAT_MEAT, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.BAT_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_BAT_MEAT,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.BAT_MEAT), has(ModItems.BAT_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "cooked_bat_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.BAT_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_BAT_MEAT,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.BAT_MEAT), has(ModItems.BAT_MEAT))
                        .save(output, AussieTweaks.id("cooked_bat_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.CAMEL_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.CAMEL_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.CAMEL_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.CAMEL_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.CHERRY_AXE), has(ModItems.CAMEL_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "camel_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.CAMEL_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.CAMEL_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.CAMEL_MEAT), has(ModItems.CAMEL_MEAT))
                        .save(output, AussieTweaks.id("cooked_camel_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.GOAT_MUTTON), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.COOKED_GOAT_MUTTON, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.GOAT_MUTTON),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_GOAT_MUTTON,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.GOAT_MUTTON), has(ModItems.GOAT_MUTTON))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "cooked_goat_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.GOAT_MUTTON),
                                RecipeCategory.FOOD,
                                ModItems.COOKED_GOAT_MUTTON,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.GOAT_MUTTON), has(ModItems.GOAT_MUTTON))
                        .save(output, AussieTweaks.id("cooked_goat_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.LLAMA_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.LLAMA_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.LLAMA_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.LLAMA_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.LLAMA_MEAT), has(ModItems.LLAMA_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "llama_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.LLAMA_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.LLAMA_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.LLAMA_MEAT), has(ModItems.LLAMA_MEAT))
                        .save(output, AussieTweaks.id("cooked_llama_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.NAUTILUS_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.FRIED_NAUTILUS_MEAT, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.NAUTILUS_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.FRIED_NAUTILUS_MEAT,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.NAUTILUS_MEAT), has(ModItems.NAUTILUS_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "fried_nautilus_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.NAUTILUS_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.FRIED_NAUTILUS_MEAT,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.NAUTILUS_MEAT), has(ModItems.NAUTILUS_MEAT))
                        .save(output, AussieTweaks.id("cooked_nautilus_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.SQUID_TENTACLES), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.FRIED_SQUID, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.SQUID_TENTACLES),
                                RecipeCategory.FOOD,
                                ModItems.FRIED_SQUID,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.SQUID_TENTACLES), has(ModItems.FRIED_SQUID))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "fried_squid_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.SQUID_TENTACLES),
                                RecipeCategory.FOOD,
                                ModItems.FRIED_SQUID,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.SQUID_TENTACLES), has(ModItems.SQUID_TENTACLES))
                        .save(output, AussieTweaks.id("cooked_squid_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.PANDA_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.PANDA_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.PANDA_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.PANDA_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.PANDA_MEAT), has(ModItems.PANDA_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "panda_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.PANDA_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.PANDA_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.PANDA_MEAT), has(ModItems.PANDA_MEAT))
                        .save(output, AussieTweaks.id("cooked_panda_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.POLAR_BEAR_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.POLAR_BEAR_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.POLAR_BEAR_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.POLAR_BEAR_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.POLAR_BEAR_MEAT), has(ModItems.POLAR_BEAR_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "polar_bear_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.POLAR_BEAR_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.POLAR_BEAR_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.POLAR_BEAR_MEAT), has(ModItems.POLAR_BEAR_MEAT))
                        .save(output, AussieTweaks.id("cooked_polar_bear_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.SNIFFER_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.SNIFFER_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.SNIFFER_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.SNIFFER_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.SNIFFER_MEAT), has(ModItems.SNIFFER_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "sniffer_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.SNIFFER_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.SNIFFER_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.SNIFFER_MEAT), has(ModItems.SNIFFER_MEAT))
                        .save(output, AussieTweaks.id("cooked_sniffer_meat_from_smoking").toString());
                oreSmelting(
                        List.of(ModItems.STALLION_MEAT), // Inputs
                        RecipeCategory.FOOD, // Category
                        CookingBookCategory.FOOD, // Category
                        ModItems.STALLION_STEAK, // Output
                        0.1f, // Experience
                        200, // Cooking time
                        "" // group
                );
                SimpleCookingRecipeBuilder.campfireCooking(
                                Ingredient.of(ModItems.STALLION_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.STALLION_STEAK,
                                0.1f,
                                600
                        )
                        .unlockedBy(getHasName(ModItems.STALLION_MEAT), has(ModItems.STALLION_MEAT))
                        .save(this.output, ResourceKey.create(Registries.RECIPE,
                                Identifier.fromNamespaceAndPath("aussietweaks", "stallion_steak_food_from_campfire_cooking")));
                SimpleCookingRecipeBuilder.smoking(
                                Ingredient.of(ModItems.STALLION_MEAT),
                                RecipeCategory.FOOD,
                                ModItems.STALLION_STEAK,
                                0.35f,
                                100
                        )
                        .unlockedBy(getHasName(ModItems.STALLION_MEAT), has(ModItems.STALLION_MEAT))
                        .save(output, AussieTweaks.id("cooked_stallion_meat_from_smoking").toString());
                shapeless(RecipeCategory.FOOD, ModItems.NETHER_STAR_STEAK) // You can also specify an int to produce more than one
                        .requires(ModItems.NETHER_STAR_DUST) // You can also specify an int to require more than one, or a tag to accept multiple things
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .requires(ModTags.Items.COOKED_MEATS)
                        .unlockedBy(getHasName(ModItems.NETHER_STAR_DUST), has(ModItems.NETHER_STAR_DUST))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SALMON_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SALMON), has(Items.SALMON))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_SALMON_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SALMON), has(Items.SALMON))
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.AXOLOTL_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_AXOLOTL)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.AXOLOTL_MEAT), has(ModItems.AXOLOTL_MEAT))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_AXOLOTL_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_AXOLOTL)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.AXOLOTL_MEAT), has(ModItems.AXOLOTL_MEAT))
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.NAUTILUS_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_NAUTILUS_MEAT)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.NAUTILUS_MEAT), has(ModItems.NAUTILUS_MEAT))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_NAUTILUS_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_NAUTILUS_MEAT)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.NAUTILUS_MEAT), has(ModItems.NAUTILUS_MEAT))
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SQUID_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_SQUID)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.SQUID_TENTACLES), has(ModItems.SQUID_TENTACLES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_SQUID_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_SQUID)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .unlockedBy(getHasName(ModItems.SQUID_TENTACLES), has(ModItems.SQUID_TENTACLES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.STRIDER_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.STRIDER_LEG)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.STRIDER_LEG), has(ModItems.STRIDER_LEG))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_STRIDER_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.STRIDER_LEG)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.STRIDER_LEG), has(ModItems.STRIDER_LEG))
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.EVERYTHING_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_NAUTILUS_MEAT)
                        .requires(ModItems.FRIED_AXOLOTL)
                        .requires(ModItems.FRIED_SQUID)
                        .requires(Items.DRIED_KELP)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SALMON), has(Items.SALMON))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SPICY_EVERYTHING_ROLL) // You can also specify an int to produce more than one
                        .requires(Items.SALMON)
                        .requires(ModItems.FRIED_NAUTILUS_MEAT)
                        .requires(ModItems.FRIED_AXOLOTL)
                        .requires(ModItems.FRIED_SQUID)
                        .requires(Items.DRIED_KELP)
                        .requires(Items.MAGMA_CREAM)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SALMON), has(Items.SALMON))
                        .unlockedBy(getHasName(Items.MAGMA_CREAM), has(Items.MAGMA_CREAM))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.TURTLE_SOUP) // You can also specify an int to produce more than one
                        .requires(Items.BOWL)
                        .requires(ModItems.TURTLE_MEAT)
                        .requires(ItemTags.MUSHROOMS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.TURTLE_MEAT), has(ModItems.TURTLE_MEAT))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.APPLE_PIE) // You can also specify an int to produce more than one
                        .requires(Items.SUGAR)
                        .requires(Items.APPLE)
                        .requires(ItemTags.EGGS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SWEET_BERRY_PIE) // You can also specify an int to produce more than one
                        .requires(Items.SUGAR)
                        .requires(Items.SWEET_BERRIES)
                        .requires(Items.SWEET_BERRIES)
                        .requires(ItemTags.EGGS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.APPLE_JUICE) // You can also specify an int to produce more than one
                        .requires(Items.GLASS_BOTTLE)
                        .requires(Items.APPLE)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.APPLE), has(Items.APPLE))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.SWEET_BERRY_JUICE) // You can also specify an int to produce more than one
                        .requires(Items.GLASS_BOTTLE)
                        .requires(Items.SWEET_BERRIES)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.SWEET_BERRIES), has(Items.SWEET_BERRIES))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.NETHER_STAR_DUST, 2) // You can also specify an int to produce more than one
                        .requires(Items.NETHER_STAR)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(Items.NETHER_STAR), has(Items.NETHER_STAR))
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.ACACIA_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_sword")
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.BAMBOO_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_sword")
                        .save(output);

                shaped(RecipeCategory.COMBAT, ModItems.BIRCH_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.CHERRY_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.DARK_OAK_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.JUNGLE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.CRIMSON_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.MANGROVE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PALE_OAK_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.POPLAR_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.SPRUCE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.WARPED_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.DEEPSLATE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.BLACKSTONE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.SULFUR_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.POTENT_SULFUR)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POTENT_SULFUR), has(Items.POTENT_SULFUR))
                        .group("stone_sword")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ICE_SWORD)
                        .pattern("R")
                        .pattern("R")
                        .pattern("X")
                        .define('R', Items.BLUE_ICE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLUE_ICE), has(Items.BLUE_ICE))
                        .group("stone_sword")
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_IRON_WEAPONS, 2)
                        .requires(Items.IRON_INGOT)
                        .requires(Items.IRON_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_IRON_WEAPONS)
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_IRON_WEAPONS), has(ModItems.COMPENDIUM_IRON_WEAPONS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_IRON_TOOLS, 2) // You can also specify an int to produce more than one
                        .requires(Items.IRON_INGOT)
                        .requires(Items.IRON_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_IRON_TOOLS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_IRON_TOOLS), has(ModItems.COMPENDIUM_IRON_TOOLS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_IRON_ARMOR, 2) // You can also specify an int to produce more than one
                        .requires(Items.IRON_INGOT)
                        .requires(Items.IRON_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_IRON_ARMOR)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_IRON_ARMOR), has(ModItems.COMPENDIUM_IRON_ARMOR))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_GOLD_WEAPONS, 2) // You can also specify an int to produce more than one
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_GOLD_WEAPONS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_GOLD_WEAPONS), has(ModItems.COMPENDIUM_GOLD_WEAPONS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_GOLD_TOOLS, 2) // You can also specify an int to produce more than one
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_GOLD_TOOLS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_GOLD_TOOLS), has(ModItems.COMPENDIUM_GOLD_TOOLS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_GOLD_ARMOR, 2) // You can also specify an int to produce more than one
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.GOLD_INGOT)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_GOLD_ARMOR)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_GOLD_ARMOR), has(ModItems.COMPENDIUM_GOLD_ARMOR))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_DIAMOND_WEAPONS, 2) // You can also specify an int to produce more than one
                        .requires(Items.DIAMOND)
                        .requires(Items.DIAMOND)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_DIAMOND_WEAPONS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_DIAMOND_WEAPONS), has(ModItems.COMPENDIUM_DIAMOND_WEAPONS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_DIAMOND_TOOLS, 2) // You can also specify an int to produce more than one
                        .requires(Items.DIAMOND)
                        .requires(Items.DIAMOND)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_DIAMOND_TOOLS)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_DIAMOND_TOOLS), has(ModItems.COMPENDIUM_DIAMOND_TOOLS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_DIAMOND_ARMOR, 2) // You can also specify an int to produce more than one
                        .requires(Items.DIAMOND)
                        .requires(Items.DIAMOND)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_DIAMOND_ARMOR)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_DIAMOND_ARMOR), has(ModItems.COMPENDIUM_DIAMOND_ARMOR))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_RANGED, 2) // You can also specify an int to produce more than one
                        .requires(Items.STRING)
                        .requires(Items.STICK)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_RANGED)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_RANGED), has(ModItems.COMPENDIUM_RANGED))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_WINDSWEPT_MACE, 2) // You can also specify an int to produce more than one
                        .requires(Items.BREEZE_ROD)
                        .requires(Items.BREEZE_ROD)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_WINDSWEPT_MACE)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_WINDSWEPT_MACE), has(ModItems.COMPENDIUM_WINDSWEPT_MACE))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_TRIDENT, 2) // You can also specify an int to produce more than one
                        .requires(Items.PRISMARINE_SHARD)
                        .requires(Items.DIAMOND)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_TRIDENT)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_TRIDENT), has(ModItems.COMPENDIUM_TRIDENT))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModItems.COMPENDIUM_ICEBALL, 2) // You can also specify an int to produce more than one
                        .requires(Items.BLUE_ICE)
                        .requires(Items.BLUE_ICE)
                        .requires(Items.BOOK)
                        .requires(ModItems.COMPENDIUM_ICEBALL)
                        // Create an advancement that gives you the recipe
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_ICEBALL), has(ModItems.COMPENDIUM_ICEBALL))
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DISPENSER_MECHANISM)
                        .pattern(" RS")
                        .pattern(" RS")
                        .pattern(" RS")
                        .define('R', Items.STICK)
                        .define('S', Items.STRING)
                        .unlockedBy(getHasName(Items.STRING), has(Items.STRING))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.HANDLE)
                        .pattern("  R")
                        .pattern(" R ")
                        .pattern("R  ")
                        .define('R', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_BLADE)
                        .pattern(" R ")
                        .pattern(" R ")
                        .pattern("RRR")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("blade")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_BLADE)
                        .pattern(" R ")
                        .pattern(" R ")
                        .pattern("RRR")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("blade")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_BLADE)
                        .pattern(" R ")
                        .pattern(" R ")
                        .pattern("RRR")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("blade")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_BLADE)
                        .pattern(" R ")
                        .pattern(" R ")
                        .pattern("RRR")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("blade")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_SPEAR_HEAD)
                        .pattern(" R ")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("spear_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_SPEAR_HEAD)
                        .pattern(" R ")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("spear_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_SPEAR_HEAD)
                        .pattern(" R ")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("spear_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_SPEAR_HEAD)
                        .pattern(" R ")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("spear_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_PICKAXE_HEAD)
                        .pattern("RRR")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("pickaxe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_PICKAXE_HEAD)
                        .pattern("RRR")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("pickaxe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_PICKAXE_HEAD)
                        .pattern("RRR")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("pickaxe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_PICKAXE_HEAD)
                        .pattern("RRR")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("pickaxe_head")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ARMADILLO_HELMET)
                        .pattern("RRR")
                        .pattern("R R")
                        .define('R', Items.ARMADILLO_SCUTE)
                        .unlockedBy(getHasName(Items.ARMADILLO_SCUTE), has(Items.ARMADILLO_SCUTE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ARMADILLO_CHESTPLATE)
                        .pattern("R R")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R', Items.ARMADILLO_SCUTE)
                        .unlockedBy(getHasName(Items.ARMADILLO_SCUTE), has(Items.ARMADILLO_SCUTE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ARMADILLO_LEGGINGS)
                        .pattern("RRR")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.ARMADILLO_SCUTE)
                        .unlockedBy(getHasName(Items.ARMADILLO_SCUTE), has(Items.ARMADILLO_SCUTE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ARMADILLO_BOOTS)
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.ARMADILLO_SCUTE)
                        .unlockedBy(getHasName(Items.ARMADILLO_SCUTE), has(Items.ARMADILLO_SCUTE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PHANTOM_HELMET)
                        .pattern("RRR")
                        .pattern("R R")
                        .define('R', Items.PHANTOM_MEMBRANE)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PHANTOM_CHESTPLATE)
                        .pattern("R R")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R', Items.PHANTOM_MEMBRANE)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PHANTOM_LEGGINGS)
                        .pattern("RRR")
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.PHANTOM_MEMBRANE)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PHANTOM_BOOTS)
                        .pattern("R R")
                        .pattern("R R")
                        .define('R', Items.PHANTOM_MEMBRANE)
                        .unlockedBy(getHasName(Items.PHANTOM_MEMBRANE), has(Items.PHANTOM_MEMBRANE))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.COPPER_MACE)
                        .pattern("R")
                        .pattern("S")
                        .define('R', ModItems.COPPER_CORE)
                        .define('S', ModItems.HANDLE)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_CORE)
                        .pattern(" R ")
                        .pattern("RRR")
                        .pattern(" R ")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("core")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.IRON_MACE)
                        .pattern("R")
                        .pattern("S")
                        .pattern("X")
                        .define('R', ModItems.IRON_CORE)
                        .define('S', ModItems.HANDLE)
                        .define('X', ModItems.COMPENDIUM_IRON_WEAPONS)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_CORE)
                        .pattern(" R ")
                        .pattern("RRR")
                        .pattern(" R ")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("core")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.GOLD_MACE)
                        .pattern("R")
                        .pattern("S")
                        .pattern("X")
                        .define('R', ModItems.GOLD_CORE)
                        .define('S', ModItems.HANDLE)
                        .define('X', ModItems.COMPENDIUM_GOLD_WEAPONS)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_CORE)
                        .pattern(" R ")
                        .pattern("RRR")
                        .pattern(" R ")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("core")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.DIAMOND_MACE)
                        .pattern("R")
                        .pattern("S")
                        .pattern("X")
                        .define('R', ModItems.DIAMOND_CORE)
                        .define('S', ModItems.HANDLE)
                        .define('X', ModItems.COMPENDIUM_DIAMOND_WEAPONS)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_CORE)
                        .pattern(" R ")
                        .pattern("RRR")
                        .pattern(" R ")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("core")
                        .save(output);
                SmithingTransformRecipeBuilder.smithing(
                                Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                                Ingredient.of(ModItems.DIAMOND_MACE),
                                Ingredient.of(Items.NETHERITE_INGOT),
                                RecipeCategory.COMBAT,
                                ModItems.NETHERITE_MACE
                        );
                shaped(RecipeCategory.MISC, ModItems.COPPER_AXE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .pattern("  R")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("axe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_AXE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .pattern("  R")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("axe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_AXE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .pattern("  R")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("axe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_AXE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .pattern("  R")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("axe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_SHOVEL_HEAD)
                        .pattern(" R ")
                        .pattern(" RR")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("shovel_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_SHOVEL_HEAD)
                        .pattern(" R ")
                        .pattern(" RR")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("shovel_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_SHOVEL_HEAD)
                        .pattern(" R ")
                        .pattern(" RR")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("shovel_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_SHOVEL_HEAD)
                        .pattern(" R ")
                        .pattern(" RR")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("shovel_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.COPPER_HOE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .define('R', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("hoe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.IRON_HOE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .define('R', Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .group("hoe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.GOLD_HOE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .define('R', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("hoe_head")
                        .save(output);
                shaped(RecipeCategory.MISC, ModItems.DIAMOND_HOE_HEAD)
                        .pattern("RRR")
                        .pattern("  R")
                        .define('R', Items.DIAMOND)
                        .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                        .group("hoe_head")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.ACACIA_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BAMBOO_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BIRCH_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CHERRY_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DARK_OAK_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.JUNGLE_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CRIMSON_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.MANGROVE_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.PALE_OAK_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.POPLAR_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.SPRUCE_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.WARPED_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DEEPSLATE_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BLACKSTONE_PICKAXE)
                        .pattern("RRR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_pickaxe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.ACACIA_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BAMBOO_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BIRCH_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CHERRY_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DARK_OAK_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.JUNGLE_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CRIMSON_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.MANGROVE_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.PALE_OAK_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.POPLAR_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.SPRUCE_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.WARPED_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DEEPSLATE_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BLACKSTONE_AXE)
                        .pattern(" RR")
                        .pattern(" XR")
                        .pattern(" X ")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_axe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.ACACIA_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BAMBOO_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BIRCH_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CHERRY_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DARK_OAK_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.JUNGLE_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CRIMSON_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.MANGROVE_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.PALE_OAK_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.POPLAR_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.SPRUCE_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.WARPED_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DEEPSLATE_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BLACKSTONE_SHOVEL)
                        .pattern(" R ")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_shovel")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.ACACIA_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BAMBOO_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BIRCH_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CHERRY_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DARK_OAK_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.JUNGLE_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.CRIMSON_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.MANGROVE_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.PALE_OAK_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.POPLAR_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.SPRUCE_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.WARPED_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.DEEPSLATE_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_hoe")
                        .save(output);
                shaped(RecipeCategory.TOOLS, ModItems.BLACKSTONE_HOE)
                        .pattern(" RR")
                        .pattern(" X ")
                        .pattern(" X ")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_hoe")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.ACACIA_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.ACACIA_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.ACACIA_PLANKS), has(Items.ACACIA_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.BAMBOO_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.BAMBOO_PLANKS)
                        .define('X', Items.BAMBOO)
                        .unlockedBy(getHasName(Items.BAMBOO_PLANKS), has(Items.BAMBOO_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.BIRCH_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.BIRCH_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BIRCH_PLANKS), has(Items.BIRCH_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.CHERRY_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.CHERRY_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CHERRY_PLANKS), has(Items.CHERRY_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.DARK_OAK_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.DARK_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.DARK_OAK_PLANKS), has(Items.DARK_OAK_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.JUNGLE_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.JUNGLE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.JUNGLE_PLANKS), has(Items.JUNGLE_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.CRIMSON_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.CRIMSON_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.CRIMSON_PLANKS), has(Items.CRIMSON_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.MANGROVE_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.MANGROVE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.MANGROVE_PLANKS), has(Items.MANGROVE_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.PALE_OAK_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.PALE_OAK_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.PALE_OAK_PLANKS), has(Items.PALE_OAK_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.POPLAR_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.POPLAR_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.POPLAR_PLANKS), has(Items.POPLAR_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.SPRUCE_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.SPRUCE_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.SPRUCE_PLANKS), has(Items.SPRUCE_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.WARPED_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.WARPED_PLANKS)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.WARPED_PLANKS), has(Items.WARPED_PLANKS))
                        .group("wooden_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.BLACKSTONE_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.BLACKSTONE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.BLACKSTONE), has(Items.BLACKSTONE))
                        .group("stone_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.DEEPSLATE_SPEAR)
                        .pattern("  R")
                        .pattern(" X ")
                        .pattern("X  ")
                        .define('R', Items.COBBLED_DEEPSLATE)
                        .define('X', Items.STICK)
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .group("stone_spear")
                        .save(output);
                shaped(RecipeCategory.COMBAT, ModItems.COPPER_SHIELD)
                        .pattern("RXR")
                        .pattern("RRR")
                        .pattern(" R ")
                        .define('R', ItemTags.WOODEN_TOOL_MATERIALS)
                        .define('X', Items.COPPER_INGOT)
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("shield")
                        .save(output);
                shaped(RecipeCategory.COMBAT, Items.TRIDENT)
                        .pattern("XXX")
                        .pattern(" R ")
                        .pattern(" RC")
                        .define('R', Items.DIAMOND)
                        .define('X', Items.PRISMARINE_SHARD)
                        .define('C', ModItems.COMPENDIUM_TRIDENT)
                        .unlockedBy(getHasName(Items.PRISMARINE_SHARD), has(Items.PRISMARINE_SHARD))
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_TRIDENT), has(ModItems.COMPENDIUM_TRIDENT))
                        .group("")
                        .save(output);
                shapeless(RecipeCategory.COMBAT, Items.ICE_BALL, 8)
                        .requires(Items.BLUE_ICE)
                        .requires(ModItems.COMPENDIUM_ICEBALL)
                        .unlockedBy(getHasName(Items.ICE_BALL), has(Items.ICE_BALL))
                        .unlockedBy(getHasName(ModItems.COMPENDIUM_ICEBALL), has(ModItems.COMPENDIUM_ICEBALL))
                        .save(output);

                BuiltInRegistries.POTION.listElements().forEach(potionHolder -> {
                    if (potionHolder.is(Potions.LUCK)) {
                        return;
                    }

                    Identifier id = potionHolder.key().identifier();
                    String path = id.getPath();

                    PotionIngredient input = new PotionIngredient(
                            Ingredient.of(Items.SPLASH_POTION),
                            Optional.of(PotionsPredicate.ofPotion(potionHolder))
                    );

                    PotionIngredient reagent = new PotionIngredient(
                            Ingredient.of(Items.POTENT_SULFUR),
                            Optional.empty()
                    );

                    ItemStackTemplate result = new ItemStackTemplate(
                            Items.LINGERING_POTION.builtInRegistryHolder(),
                            1,
                            DataComponentPatch.builder()
                                    .set(DataComponents.POTION_CONTENTS, new PotionContents(potionHolder))
                                    .build()
                    );

                    Identifier vanillaId = Identifier.withDefaultNamespace(
                            "brewing/splash_potion_" + path + "_dragon_breath"
                    );

                    this.output.accept(
                            ResourceKey.create(Registries.RECIPE, vanillaId),
                            new BrewingRecipe(input, reagent, result),
                            null
                    );
                });
            }
        };
    }

    @Override
    public String getName() {
        return "Potent Sulfur Lingering Brewing Recipes";
    }
}