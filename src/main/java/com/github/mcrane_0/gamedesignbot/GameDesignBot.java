/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.github.mcrane_0.gamedesignbot;

/**
 *
 * @author mcrane-0
 */
import javax.security.auth.login.LoginException;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class GameDesignBot extends ListenerAdapter {
    
    private static String botPrefix = "gbot.";
    private static String botToken = "token";
    private static long timeBotStarted;

    public static void main(String[] args) throws Exception {
        JDA api = JDABuilder.createDefault(botToken).enableIntents(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS) // enable privileged intents
                .setActivity(Activity.playing("gaming")) // user activity
                .addEventListeners(new GameDesignBot())
                .build();
        timeBotStarted = System.currentTimeMillis();
    }
    
    @Override
    public void onMessageReceived(MessageReceivedEvent event)
    {
        if (event.getAuthor().isBot()) return;
        // We don't want to respond to other bot accounts, including ourself

        String message = event.getMessage().getContentRaw(); 

        // commands
        if (message.length() >= botPrefix.length() && message.substring(0, botPrefix.length()).equals(botPrefix)) { // if the message starts with the bot prefix,
            String command = message.substring(botPrefix.length()); // ex: command from "gbot.ping" is "ping"
            
            if (command.equals("ping")) {
                long pingTime = event.getJDA().getGatewayPing();
                event.getChannel().sendMessage("Pong! " + pingTime + " ms").queue();
            }
            else if (command.equals("dispensemelatonin")) {
                event.getChannel().sendMessage("https://i5.walmartimages.com/seo/Spring-Valley-Melatonin-Tablets-Dietary-Supplement-5-mg-120-Count_96e681f2-49c4-4f7a-8b86-4701b5019db7.7e6d706fe4b867b52c0979884151be43.jpeg").queue();
            }
            else {
                event.getChannel().sendMessage("that command doesnt exist or isnt supported yet sorry :(").queue();
            }
        }
        
        // silly things
        else if (message.equals(":3")){
            event.getChannel().sendMessage(":3").queue();
        }
        else if (message.substring(0,40).equals("Game Design Bot, what is your opinion on")){
            event.getChannel().sendMessage("i think that the").queue();
        }
        else if (message.equals("woah you can't say that")){
            event.getChannel().sendMessage("yes i can").queue();
        }
    }
}
