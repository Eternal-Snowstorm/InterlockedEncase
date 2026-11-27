package dev.celestiacraft.interlocked;

import dev.celestiacraft.interlocked.client.InterlockedClient;
import dev.celestiacraft.interlocked.config.CommonConfig;
import dev.celestiacraft.interlocked.network.InterlockedNetwork;
import dev.celestiacraft.interlocked.utils.InterlockHelper;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Interlocked.MODID)
public class Interlocked {
	public static final String MODID = "interlocked";

	public Interlocked(FMLJavaModLoadingContext context) {
		IEventBus bus = context.getModEventBus();

		DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> InterlockedClient.onCtorClient(bus));

		InterlockedNetwork.register();
		MinecraftForge.EVENT_BUS.addListener(InterlockHelper::onPlayerLoggedOut);

		context.registerConfig(ModConfig.Type.COMMON, CommonConfig.SPEC, "nebula/interlocked/common.toml");
	}
}
