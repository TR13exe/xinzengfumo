package com.tr13exe.yaoshuifumo.enchantment;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.FireAspectEnchantment;

import java.util.Map;

public class DiaoLing extends Enchantment
{
    public DiaoLing(Rarity xiyoudu, EnchantmentCategory wupin, EquipmentSlot... lanwei)
    {
        super(xiyoudu, wupin, lanwei);
    }
    @Override
    public void doPostAttack(LivingEntity gongjizhe, Entity beigongjizhe, int fumodengji)
    {
        if (beigongjizhe instanceof LivingEntity keyongshengwu)
        {
            int timeBasedTrigger = 100 * fumodengji ;
            int effectLevel = fumodengji - 1 ;
            keyongshengwu.addEffect(new MobEffectInstance(MobEffects.WITHER, timeBasedTrigger, effectLevel));
        }
        super.doPostAttack(gongjizhe, beigongjizhe, fumodengji);
    }
    @Override
    public int getMaxLevel(){return 3;}
    @Override
    public int getMinCost(int zuixiaofumo) {return zuixiaofumo * 3;}
    @Override
    public int getMaxCost(int zuidafumo){return zuidafumo * 3;}
    @Override
    public boolean checkCompatibility(Enchantment huchu) {return !(huchu instanceof ZhongDu) && super.checkCompatibility(huchu);}
    @Override
    public boolean isTreasureOnly() {return true;}
    @Override
    public boolean isTradeable() {return false;}
}
