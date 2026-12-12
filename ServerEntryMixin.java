package de.serverbanmarker.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import de.serverbanmarker.BanTracker;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiplayerServerListWidget.ServerEntry.class)
public abstract class ServerEntryMixin {
	@Shadow @Final private ServerInfo server;

	/** Servername: fett + rot, wenn gebannt. Nur LESEN des Feldes (GETFIELD), nicht Schreiben. */
	@ModifyExpressionValue(method = "render",
			at = @At(value = "FIELD", opcode = Opcodes.GETFIELD,
					target = "Lnet/minecraft/client/network/ServerInfo;name:Ljava/lang/String;"))
	private String serverbanmarker$name(String original) {
		BanTracker.BanRecord r = BanTracker.get(this.server.address);
		if (r == null || original == null) return original;
		return "\u00a7c\u00a7l" + Formatting.strip(original) + "\u00a7r";
	}

	/** MOTD-Bereich: zeigt Bann-Status und Restdauer. Nur LESEN des Feldes (GETFIELD). */
	@ModifyExpressionValue(method = "render",
			at = @At(value = "FIELD", opcode = Opcodes.GETFIELD,
					target = "Lnet/minecraft/client/network/ServerInfo;label:Lnet/minecraft/text/Text;"))
	private Text serverbanmarker$label(Text original) {
		BanTracker.BanRecord r = BanTracker.get(this.server.address);
		if (r == null) return original;
		return Text.literal(BanTracker.describe(r)).formatted(Formatting.RED);
	}
}
