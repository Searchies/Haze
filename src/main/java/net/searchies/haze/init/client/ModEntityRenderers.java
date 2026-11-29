package net.searchies.haze.init.client;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.searchies.haze.init.ModEntityTypes;

public class ModEntityRenderers {
    public static void init() {
        EntityRenderers.register(ModEntityTypes.BAMBOOM, ThrownItemRenderer::new);
    }
}
