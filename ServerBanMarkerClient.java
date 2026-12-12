package de.serverbanmarker;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.network.ServerInfo;

public class ServerBanMarkerClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		BanTracker.load();

		ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
			ServerInfo info = handler.getServerInfo();
			if (info != null) {
				BanTracker.onJoined(info.address);
			}
		});

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> BanTracker.onLeftServer());

		// Erst wenn du ein paar Sekunden wirklich auf dem Server bleibst, gilt der Bann als aufgehoben.
		ClientTickEvents.END_CLIENT_TICK.register(client -> BanTracker.tick());
	}
}
