package com.tr13exe.yaoshuifumo;

import com.mojang.logging.LogUtils;
import com.tr13exe.yaoshuifumo.enchantment.FuMoZunCe;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

import javax.print.attribute.SetOfIntegerSyntax;
import java.util.Map;

import static com.tr13exe.yaoshuifumo.enchantment.FuMoZunCe.*;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(YaoShuiFuMo.MODID)
public class YaoShuiFuMo
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "yaoshuifumo";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public YaoShuiFuMo(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
        FuMoZunCe.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);


        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
    @SubscribeEvent
    public void listenToAnvilCrafting(AnvilUpdateEvent event)
    {
        ItemStack huoquzuo = event.getLeft();
        ItemStack huoquyou = event.getRight();
        if (huoquzuo.is(Items.ENCHANTED_BOOK) && huoquyou.is(Items.NETHER_STAR))
        {
            Map<Enchantment, Integer > fumo = EnchantmentHelper.getEnchantments(huoquzuo);
            Enchantment zhongdufumo = ZHONGDUFUMO.get();
            Enchantment diaolingfumo = DIAOLINGFUMO.get();
            if (fumo.containsKey(zhongdufumo))
            {
                ItemStack diaoling = new ItemStack(Items.ENCHANTED_BOOK);
                EnchantedBookItem.addEnchantment(diaoling, new EnchantmentInstance(diaolingfumo, 1));
                event.setOutput(diaoling);
                event.setCost(5);
                event.setMaterialCost(1);
            }
        }
    }
    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent wanjiajiance)
    {
        Player player = wanjiajiance.player;
        ItemStack itemstack = player.getItemBySlot(EquipmentSlot.FEET);
        int modeling = EnchantmentHelper.getItemEnchantmentLevel(XUNJIEFUMO.get(), itemstack);
        if (modeling > 0)
        {
            int xiaoguodengji = modeling - 1;
                    player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED,10, xiaoguodengji, false,false,true));
        }
    }
}
