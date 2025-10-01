package vpp.vac.gptchat.util;

import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class Logger {

	private String prefix;
	private ICommandSender sender;

	public Logger(String prefix) {
		this.prefix = prefix;
	}

	public Logger(String prefix, ICommandSender sender) {
		this.prefix = prefix;
		this.sender = sender;
	}

	public void print(String x) {
		System.out.println(prefix + " " + x);
	}

	public void print(int x) {
		System.out.println(prefix + " " + x);
	}

	public void print(double x) {
		System.out.println(prefix + " " + x);
	}

	public void print(float x) {
		System.out.println(prefix + " " + x);
	}

	public void print(long x) {
		System.out.println(prefix + " " + x);
	}

	public void print(boolean x) {
		System.out.println(prefix + " " + x);
	}

	public void print(char x) {
		System.out.println(prefix + " " + x);
	}

	public void print(byte x) {
		System.out.println(prefix + " " + x);
	}

	public void print(String[] x) {
		System.out.println(prefix + " " + x);
	}

	public void sendClientChatMessage(String x) {
		sender.addChatMessage(new ChatComponentText(prefix + " " + x));
	}

	public void sendClientChatMessageNoPrefix(String x) {
		sender.addChatMessage(new ChatComponentText(" " + x));
	}

}
