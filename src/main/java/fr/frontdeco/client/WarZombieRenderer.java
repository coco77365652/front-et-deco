package fr.frontdeco.client;

import fr.frontdeco.ModContent;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class WarZombieRenderer extends ZombieRenderer {
    private final Identifier texture;

    public WarZombieRenderer(EntityRendererProvider.Context context, String name) {
        super(context);
        this.texture = ModContent.id("textures/entity/" + name + ".png");
    }

    @Override
    public Identifier getTextureLocation(ZombieRenderState state) {
        return texture;
    }
}
