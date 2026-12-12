package de.serverbanmarker.mixin;

import de.serverbanmarker.BanTracker;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.network.DisconnectionInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Jeder Rauswurf (Login, Konfiguration, Spielphase, Proxy) endet in diesem Bildschirm.
 * Hier lesen wir die Nachricht aus und pruefen, ob es ein Bann ist.
 */
@Mixin(DisconnectedScreen.class)
public abstract class DisconnectedScreenMixin {
	@Shadow @Final private DisconnectionInfo info;

	@Unique private boolean serverbanmarker$reported = false;

	@Inject(method = "init", at = @At("HEAD"))
	private void serverbanmarker$onInit(CallbackInfo ci) {
		if (this.serverbanmarker$reported) return;
		this.serverbanmarker$reported = true;
		if (this.info != null) {
			BanTracker.onDisconnect(this.info.reason());
		}
	}
}
