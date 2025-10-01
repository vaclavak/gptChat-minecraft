package vpp.vac.gptchat.main;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import org.lwjgl.input.Keyboard;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import vpp.vac.gptchat.command.AskGpt;
import vpp.vac.gptchat.util.Config;
import vpp.vac.gptchat.util.Logger;

@Mod(modid = Main.MODID, version = Main.VERSION)
public class Main {
	public static final String MODID = "gptchat";
	public static final String VERSION = "1.0";
	public static final String PREFIX = "[GPTCHAT]";

	public static Logger log;
	public static String token;
	public static boolean isTokenSet;

	public static File mcDir;
	public static Path configPath;
	public static Config config;

	@EventHandler
	public void preInit(FMLPreInitializationEvent event) {
		log = new Logger(PREFIX);
		mcDir = Minecraft.getMinecraft().mcDataDir;

		try {
			configPath = Config.createDefaultConfigIfMissing(mcDir);
			config = new Config(configPath);
		} catch (IOException e) {
			e.printStackTrace();
			log.print("Failed to initialize config!");
		}
	}

	@EventHandler
	public void init(FMLInitializationEvent event) {
		log = new Logger(PREFIX);
		log.print("Init");

		ClientCommandHandler.instance.registerCommand(new AskGpt());

	}
}
