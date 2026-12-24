package fr.frontdeco.client;

import fr.frontdeco.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.zombie.Zombie;

public class FrontDecoClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        register(ModEntities.SOLDAT, "zombie_soldat");
        register(ModEntities.BLINDE, "zombie_blinde");
        register(ModEntities.COUREUR, "zombie_coureur");
        register(ModEntities.GENERAL, "zombie_general");
    }

    private static void register(EntityType<Zombie> type, String texture) {
        EntityRenderers.register(type, context -> new WarZombieRenderer(context, texture));
    }
}
