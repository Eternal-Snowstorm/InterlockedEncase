package dev.celestiacraft.interlocked.network;

import java.util.function.Supplier;

import dev.celestiacraft.interlocked.utils.InterlockHelper;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

public class ActivateStatePacket {
	private final boolean activated;

	public ActivateStatePacket(boolean activated) {
		this.activated = activated;
	}

	// 写出按键激活状态
	public static void encode(ActivateStatePacket packet, FriendlyByteBuf buffer) {
		buffer.writeBoolean(packet.activated);
	}

	// 读出按键激活状态
	public static ActivateStatePacket decode(FriendlyByteBuf buffer) {
		return new ActivateStatePacket(buffer.readBoolean());
	}

	// 服务端主线程记录发送者的激活状态
	public static void handle(ActivateStatePacket packet, Supplier<NetworkEvent.Context> contextSupplier) {
		NetworkEvent.Context context = contextSupplier.get();
		ServerPlayer sender = context.getSender();

		if (sender == null) {
			return;
		}

		InterlockHelper.setActivated(sender, packet.activated);
	}
}
