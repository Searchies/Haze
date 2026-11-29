package net.searchies.haze;

import net.fabricmc.api.ClientModInitializer;
import net.searchies.haze.init.client.ModEntityRenderers;

public class HazeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModEntityRenderers.init();
    }
}
