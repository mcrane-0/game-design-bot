/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.github.mcrane_0.gamedesignbot;

/**
 *
 * @author mcrane-0
 */
import javax.security.auth.login.LoginException;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.util.Calendar;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class GameDesignBot extends ListenerAdapter {
    
    private static String botPrefix = "gbot.";
    private static long timeBotStarted;
    
    private static ClubCalendar clubcal;
    

    public static void main(String[] args) throws Exception {
        JDA api = JDABuilder.createDefault(botToken()).enableIntents(GatewayIntent.GUILD_MESSAGES, GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS) // enable privileged intents
                .setActivity(Activity.playing("gaming")) // user activity
                .addEventListeners(new GameDesignBot())
                .build();
        timeBotStarted = System.currentTimeMillis();
        clubcal = new ClubCalendar("calendar.json");
    }
    
    
    public static String botToken(){
        System.out.println("Loading bot token...");
        
        String token = "";
        // Reading File
        try {
            File Obj = new File("token.txt");
            Scanner Reader = new Scanner(Obj);
            token = Reader.nextLine();
            Reader.close();
            System.out.println("Token loaded!");
        }
        // Exception Cases
        catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
        
        return token;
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
            
            else if (command.equals("help")) {
                String msg = ("**Game Design Discord Bot**\n\n" +
                              "Prefix: **" + botPrefix + "**\n\n" +
                              "**Commands:**\n" +
                              "ping - The bot's ping\n" +
                              "help - The help menu (you are here)\n" +
                              "calendar - View the calendar of club meetings and events\n" +
                              "guess - A little game to figure out how to do reaction stuff with this bot" +
                              "dispensemelatonin - Dispenses melatonin tablets (5mg)");
                event.getChannel().sendMessage(msg).queue();
            }
            
            else if (command.substring(0,8).equals("calendar")){
                if (command.length() < 9){ // if no argument,
                    String msg = ("**Spring 2027 Calendar**" + "\n" +
                                  "Events in **January:** " + clubcal.eventsInMonth(Calendar.JANUARY) +" \n" +
                                  "Events in **February:** " + clubcal.eventsInMonth(Calendar.FEBRUARY) + "\n" +
                                  "Events in **March:** " + clubcal.eventsInMonth(Calendar.MARCH) + "\n" +
                                  "Events in **April:** " + clubcal.eventsInMonth(Calendar.APRIL) + "\n" +
                                  "Events in **May:** " + clubcal.eventsInMonth(Calendar.MAY) + "\n\n" +
                                  "This is the calendar of meetings and events for our club. Event times and details are subject to change!\n" +
                                  "To see the events in a particular month, type **" + botPrefix + "calendar** *month* (Ex: \"" + botPrefix +"calendar january\")");
                    event.getChannel().sendMessage(msg).queue();
                }
                else {
                    String msg = "";
                    int month = -1;
                    switch (command.substring(9).toLowerCase()){ // arguments (after "calendar")
                        case ("jan"):
                        case ("january"):
                        case ("1"):
                            month = Calendar.JANUARY;
                            msg += "Events in **January:**\n\n";
                            break;
                        case ("feb"):
                        case ("february"):
                        case ("2"):
                            month = Calendar.FEBRUARY;
                            msg += "Events in **February:**\n\n";
                            break;
                        case ("mar"):
                        case ("march"):
                        case ("3"):
                            month = Calendar.MARCH;
                            msg += "Events in **March:**\n\n";
                            break;
                        case ("apr"):
                        case ("april"):
                        case ("4"):
                            month = Calendar.APRIL;
                            msg += "Events in **April:**\n\n";
                            break;
                        case ("may"):
                        case ("5"):
                            month = Calendar.MAY;
                            msg += "Events in **May:**\n\n";
                            break;
                        case ("jun"):
                        case ("june"):
                        case ("6"):
                            month = Calendar.JUNE;
                            msg += "Events in **June:**\n\n";
                            break;
                        case ("jul"):
                        case ("july"):
                        case ("7"):
                            month = Calendar.JULY;
                            msg += "Events in **July:**\n\n";
                            break;
                        case ("aug"):
                        case ("august"):
                        case ("8"):
                            month = Calendar.AUGUST;
                            msg += "Events in **August:**\n\n";
                            break;
                        case ("sep"):
                        case ("sept"):
                        case ("september"):
                        case ("9"):
                            month = Calendar.SEPTEMBER;
                            msg += "Events in **September:**\n\n";
                            break;
                        case ("oct"):
                        case ("october"):
                        case ("10"):
                            month = Calendar.OCTOBER;
                            msg += "Events in **October:**\n\n";
                            break;
                        case ("nov"):
                        case ("november"):
                        case ("11"):
                            month = Calendar.NOVEMBER;
                            msg += "Events in **November:**\n\n";
                            break;
                        case ("dec"):
                        case ("december"):
                        case ("12"):
                            month = Calendar.DECEMBER;
                            msg += "Events in **December:**\n\n";
                            break;
                    }
                    if (month == -1){ // user input did not correspond to any month
                        msg = ("\"" + command.substring(9) + "\" does not seem to match any month. Please try again.");
                    }
                    else if (clubcal.eventsInMonth(month) == 0){ // there are no events in the selected month
                        msg += "There are no meetings or events this month.";
                    }
                    else {
                        for (EventMeeting evnt : clubcal.getMonthCalendar(month)) {
                            msg += ("**" + evnt.getTitle() + "**\n");
                            msg += (evnt.getStartTimeString() + "\n\n");
                        }
                    }
                    msg += "*All times listed are in* ***Eastern Time***";
                    event.getChannel().sendMessage(msg).queue();
                }
            }
            
            else if (command.equals("guess")){
                gameGuess(event);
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
        else if (message.length() >= 40 && message.substring(0,40).equals("Game Design Bot, what is your opinion on")){
            event.getChannel().sendMessage("i think that the").queue();
        }
        else if (message.equals("woah you can't say that")){
            event.getChannel().sendMessage("yes i can").queue();
        }
    }
    
    public void gameGuess(MessageReceivedEvent event){
        event.getChannel().sendMessage("this doesnt work yet").queue();
    }
    
}
