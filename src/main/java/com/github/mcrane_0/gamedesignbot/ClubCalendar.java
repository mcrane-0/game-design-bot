/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.github.mcrane_0.gamedesignbot;

/**
 *
 * @author mcrane-0
 */
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Calendar;

public class ClubCalendar {
    private ArrayList<EventMeeting> calendar = new ArrayList<>();
    
    public ClubCalendar(String filePath){
        loadFromFile(filePath);
    }
    
    public ArrayList<EventMeeting> getCalendar(){
        return calendar;
    }
    
    public void loadFromFile(String filePath){
        System.out.println("Loading calendar data from " + filePath + "...");
        
        // Reading File
        try {
            File Obj = new File(filePath);
            Scanner Reader = new Scanner(Obj);
            
            EventMeeting evnt = new EventMeeting();
            // Traversing File Data
            while (Reader.hasNextLine()) {
                String data = Reader.nextLine();
                //System.out.println(data);
                if (data.contains("{")){
                    evnt = new EventMeeting();
                }
                else if (data.contains("\"title\"")){
                    String title = data.substring( (data.indexOf("\"title\"") + 10), data.indexOf("\",") );
                    evnt.setTitle(title);
                }
                else if (data.contains("\"start\"")){
                    String startStr = data.substring( (data.indexOf("\"start\"") + 10), data.indexOf("\",") );
                    evnt.setStartTime(startStr);
                }
                else if (data.contains("\"end\"")){
                    String endStr = data.substring( (data.indexOf("\"end\"") + 8) );
                    evnt.setEndTime(endStr);
                }
                else if (data.contains("}")){
                    calendar.add(evnt);
                }
            }
            System.out.println("Calendar data loaded!");
            Reader.close();
        }
        // Exception Cases
        catch (FileNotFoundException e) {
            System.out.println("An error has occurred.");
            e.printStackTrace();
        }
    }
//    public void saveToFile(String filePath){
//        
//    }
    
    public int eventsInMonth(int month){
        int events = 0;
        
        for (EventMeeting evnt : calendar) {
            if (evnt.getStartTime().get(Calendar.MONTH) == month){
                events++;
            }
        }

        return events;
    }
    
    public ArrayList<EventMeeting> getMonthCalendar(int month){
        ArrayList<EventMeeting> monthEvents = new ArrayList<>();
        
        for (EventMeeting evnt : calendar) {
            if (evnt.getStartTime().get(Calendar.MONTH) == month){
                monthEvents.add(evnt);
            }
        }
        
        return monthEvents;
    }
}
