package fr.frontdeco;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class FrontDeco implements ModInitializer {
    public static final String MOD_ID = "frontdeco";

    @Override
    public void onInitialize() {
        ModContent.register();
        ModEntities.register();

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ModContent.id("nouveautes"), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.frontdeco.nouveautes"))
                .icon(() -> new ItemStack(ModContent.ALL.get(0)))
                .displayItems((parameters, output) -> ModContent.ALL.forEach(output::accept))
                .build());

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ModContent.id("admin"), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.frontdeco.admin"))
                .icon(() -> new ItemStack(ModEntities.EGGS.get(0)))
                .displayItems((parameters, output) -> ModEntities.EGGS.forEach(output::accept))
                .build());
    }
}
