package vpp.vac.gptchat.command;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import vpp.vac.gptchat.util.HttpRequest;
import vpp.vac.gptchat.util.Logger;
import vpp.vac.gptchat.main.Main;

public class AskGpt implements ICommand {

    @Override
    public int compareTo(ICommand o) {
        return 0;
    }

    @Override
    public String getCommandName() {
        return "gpt";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "Send a prompt to chatgpt";
    }

    @Override
    public List<String> getCommandAliases() {
        List<String> commandAliases = new ArrayList<>();
        commandAliases.add("gpt");
        return commandAliases;
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        Logger log = new Logger(Main.PREFIX, sender);
        String tokenTemp = Main.config.getToken();

        if (tokenTemp == null || tokenTemp.equals("0")) {
            log.sendClientChatMessageNoPrefix(EnumChatFormatting.RED + Main.PREFIX + "ERROR! API token not set! Use /settoken <token>");
            return;
        }

        if (args.length > 0) {
            // Build the full prompt from all args
            StringBuilder promptBuilder = new StringBuilder();
            for (String arg : args) {
                promptBuilder.append(arg).append(" ");
            }
            String prompt = promptBuilder.toString().trim();

            // Run GPT request asynchronously
            new Thread(() -> {
                try {
                    String response = HttpRequest.getResponse(prompt);
                    log.sendClientChatMessageNoPrefix(response);
                } catch (Exception e) {
                    log.sendClientChatMessageNoPrefix(EnumChatFormatting.RED + "Error contacting GPT: " + e.getMessage());
                    e.printStackTrace();
                }
            }).start();

        } else {
            log.sendClientChatMessageNoPrefix(EnumChatFormatting.RED + Main.PREFIX + "Usage: /gpt <prompt>");
        }
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        return new ArrayList<>();
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return false;
    }
}
