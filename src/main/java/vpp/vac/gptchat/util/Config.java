package vpp.vac.gptchat.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.client.Minecraft;
import vpp.vac.gptchat.main.Main;

public class Config {

	private JsonObject jsonObject;
	private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
	private final Path configPath;

	public Config(Path configPath) throws IOException {
		this.configPath = configPath;
		File file = configPath.toFile();

		if (!file.exists()) {
			Main.log.print("Config not found!");
		}

		try (Reader reader = Files.newBufferedReader(configPath)) {
			JsonElement element = new JsonParser().parse(reader);
			if (!element.isJsonObject()) {
				throw new IllegalArgumentException("Config file must contain a JSON object.");
			}
			jsonObject = element.getAsJsonObject();
		}
	}

	public synchronized void set(String key, String value) throws IOException {
		jsonObject.addProperty(key, value);
		try (FileWriter writer = new FileWriter(configPath.toFile())) {
			gson.toJson(jsonObject, writer);
		}
	}

	public String getToken() {
		return jsonObject.has("token") ? jsonObject.get("token").getAsString() : "0";
	}




	public static Path createDefaultConfigIfMissing(File mcDir) {
	    File gptChatDir = new File(mcDir, "gptChat");
	    if (!gptChatDir.exists()) {
	        boolean created = gptChatDir.mkdirs();
	        if (created) {
	            if (Main.log != null) Main.log.print("Created gptChat directory: " + gptChatDir.getAbsolutePath());
	        }
	    }

	    File configFile = new File(gptChatDir, "gptchat.json");
	    if (!configFile.exists()) {
	        JsonObject defaults = new JsonObject();
	        defaults.addProperty("token", "0");

	        try (FileWriter writer = new FileWriter(configFile)) {
	            Gson prettyGson = new GsonBuilder().setPrettyPrinting().create();
	            prettyGson.toJson(defaults, writer);
	            if (Main.log != null) Main.log.print("Created default config at: " + configFile.getAbsolutePath());
	        } catch (IOException e) {
	            if (Main.log != null) Main.log.print("Failed to create default config: " + e.getMessage());
	        }
	    }

	    return configFile.toPath();
	}

	
}
