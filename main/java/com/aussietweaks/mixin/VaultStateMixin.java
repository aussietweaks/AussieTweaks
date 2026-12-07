package com.aussietweaks.mixin;

import com.aussietweaks.vault.CustomVaultStates;

import java.util.*;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.vault.VaultConfig;
import net.minecraft.world.level.block.entity.vault.VaultServerData;
import net.minecraft.world.level.block.entity.vault.VaultSharedData;
import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;



@Mixin(VaultState.class)
public abstract class VaultStateMixin {

    @Shadow
    @Final
    @Mutable
    private static VaultState[] $VALUES;

    @Invoker("<init>")
    private static VaultState createVaultState(String enumName, int ordinal, String serializedName, VaultState.LightLevel lightLevel) {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void addCustomVaultState(CallbackInfo ci) {
        List<VaultState> values = new ArrayList<>(Arrays.asList($VALUES));

        VaultState oceanActive = createVaultState(
                "OCEAN_ACTIVE",
                values.size(),
                "ocean_active",
                VaultState.LightLevel.LIT
        );
        values.add(oceanActive);

        VaultState oceanInactive = createVaultState(
                "OCEAN_INACTIVE",
                values.size(),
                "ocean_inactive",
                VaultState.LightLevel.HALF_LIT
        );
        values.add(oceanInactive);

        $VALUES = values.toArray(new VaultState[0]);
        CustomVaultStates.OCEAN_ACTIVE = oceanActive;
        CustomVaultStates.OCEAN_INACTIVE = oceanInactive;
    }

    @Inject(method = "tickAndGetNext", at = @At("HEAD"), cancellable = true)
    private void handleCustomTickAndGetNext(
            ServerLevel level,
            BlockPos pos,
            VaultConfig config,
            VaultServerData serverData,
            VaultSharedData sharedData,
            CallbackInfoReturnable<VaultState> cir
    ) {
        VaultState self = (VaultState) (Object) this;

        if (self == CustomVaultStates.OCEAN_INACTIVE) {
            VaultState next = VaultState.INACTIVE.tickAndGetNext(level, pos, config, serverData, sharedData);
            cir.setReturnValue(next == VaultState.ACTIVE ? CustomVaultStates.OCEAN_ACTIVE : CustomVaultStates.OCEAN_INACTIVE);
            return;
        }

        if (self == CustomVaultStates.OCEAN_ACTIVE) {
            VaultState next = VaultState.ACTIVE.tickAndGetNext(level, pos, config, serverData, sharedData);
            cir.setReturnValue(next == VaultState.ACTIVE ? CustomVaultStates.OCEAN_ACTIVE : CustomVaultStates.OCEAN_INACTIVE);
            return;
        }

        if (CustomVaultStates.isCustomVault(config)
                && self == VaultState.EJECTING
                && ((VaultServerDataAccessor) serverData).invokeGetItemsToEject().isEmpty()) {
            Set<UUID> connectedPlayers = ((VaultSharedDataAccessor) sharedData).invokeGetConnectedPlayers();
            cir.setReturnValue(connectedPlayers.isEmpty() ? CustomVaultStates.OCEAN_INACTIVE : CustomVaultStates.OCEAN_ACTIVE);
        }
    }

    @Shadow
    protected abstract void onEnter(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean isOminous);

    @Shadow
    protected abstract void onExit(ServerLevel level, BlockPos pos, VaultConfig config, VaultSharedData sharedData);

    @Inject(method = "onEnter", at = @At("HEAD"), cancellable = true)
    private void handleCustomOnEnter(
            ServerLevel level,
            BlockPos pos,
            VaultConfig config,
            VaultSharedData sharedData,
            boolean isOminous,
            CallbackInfo ci
    ) {
        if ((Object) this == CustomVaultStates.OCEAN_INACTIVE) {
            ((VaultStateMixin) (Object) VaultState.INACTIVE).onEnter(level, pos, config, sharedData, isOminous);
            ci.cancel();
        } else if ((Object) this == CustomVaultStates.OCEAN_ACTIVE) {
            ((VaultStateMixin) (Object) VaultState.ACTIVE).onEnter(level, pos, config, sharedData, isOminous);
            ci.cancel();
        }
    }

    @Inject(method = "onExit", at = @At("HEAD"), cancellable = true)
    private void handleCustomOnExit(
            ServerLevel level,
            BlockPos pos,
            VaultConfig config,
            VaultSharedData sharedData,
            CallbackInfo ci
    ) {
        if ((Object) this == CustomVaultStates.OCEAN_INACTIVE) {
            ((VaultStateMixin) (Object) VaultState.INACTIVE).onExit(level, pos, config, sharedData);
            ci.cancel();
        } else if ((Object) this == CustomVaultStates.OCEAN_ACTIVE) {
            ((VaultStateMixin) (Object) VaultState.ACTIVE).onExit(level, pos, config, sharedData);
            ci.cancel();
        }
    }
}