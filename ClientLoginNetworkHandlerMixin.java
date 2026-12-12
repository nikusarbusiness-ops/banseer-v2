package de.serverbanmarker.mixin;

import de.serverbanmarker.BanTracker;
import net.minecraft.client.network.ClientLoginNetworkHandler;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Merkt sich, zu welchem Server aus der Liste gerade verbunden wird. */
@Mixin(ClientLoginNetworkHandler.class)
public abstract class ClientLoginNetworkHandlerMixin {
	@Shadow @Final private ServerInfo serverInfo;

	@Inject(method = "<init>", at = @At("TAIL"))
	private void serverbanmarker$remember(CallbackInfo ci) {
		if (this.serverInfo != null) {
			BanTracker.setLastAddress(this.serverInfo.address);
		}
	}
}
