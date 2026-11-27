package dev.celestiacraft.interlocked.client;

import dev.celestiacraft.interlocked.client.key.EncaseKeyMapping;
import dev.celestiacraft.interlocked.Interlocked;
import dev.celestiacraft.interlocked.network.InterlockedNetwork;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Interlocked.MODID, value = Dist.CLIENT)
public class InterlockedClient {
	private static boolean lastActivationState = false;

	public static void onCtorClient(IEventBus bus) {
		bus.addListener(InterlockedClient::onRegisterKeys);
	}

	@SubscribeEvent
	public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
		event.register(EncaseKeyMapping.ACTIVATE);
	}

	// 每个客户端 tick 检测激活键变化并上报服务端
	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent event) {
		if (event.phase != TickEvent.Phase.END) {
			return;
		}
		Minecraft minecraft = Minecraft.getInstance();

		if (minecraft.getConnection() == null) {
			return;
		}

		boolean activated = EncaseKeyMapping.ACTIVATE.isDown();

		if (activated == lastActivationState) {
			return;
		}
		lastActivationState = activated;
		InterlockedNetwork.sendActivateState(activated);
	}
}
