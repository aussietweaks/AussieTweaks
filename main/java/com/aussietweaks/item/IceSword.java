package com.aussietweaks.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class IceSword extends Item {
    public IceSword(Properties properties) {
        super(properties);
    }

    @Override
    public void hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level().isClientSide()) {
            target.addEffect(new MobEffectInstance(MobEffects.FREEZING, 160, 0));
            target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 0));
        }
        super.hurtEnemy(stack, target, attacker);
    }
    
}
