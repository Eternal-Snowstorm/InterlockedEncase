package dev.celestiacraft.interlocked.network;

import dev.celestiacraft.interlocked.Interlocked;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class InterlockedNetwork {
	private static final String PROTOCOL_VERSION = "1";

	public static final SimpleChannel CHANNEL = NetworkRegistry.ChannelBuilder
			.named(ResourceLocation.fromNamespaceAndPath(Interlocked.MODID, "main"))
			.networkProtocolVersion(() -> PROTOCOL_VERSION)
			.clientAcceptedVersions(PROTOCOL_VERSION::equals)
			.serverAcceptedVersions(PROTOCOL_VERSION::equals)
			.simpleChannel();

	// 注册全部网络消息
	public static void register() {
		CHANNEL.messageBuilder(ActivateStatePacket.class, 0, NetworkDirection.PLAY_TO_SERVER)
				.encoder(ActivateStatePacket::encode)
				.decoder(ActivateStatePacket::decode)
				.consumerMainThread(ActivateStatePacket::handle)
				.add();
	}

	// 客户端向服务端上报按键激活状态
	public static void sendActivateState(boolean activated) {
		CHANNEL.sendToServer(new ActivateStatePacket(activated));
	}
}
