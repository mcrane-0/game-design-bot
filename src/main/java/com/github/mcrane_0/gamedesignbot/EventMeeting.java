/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.github.mcrane_0.gamedesignbot;

/**
 *
 * @author mcrane-0
 */
import java.util.Calendar;

public class EventMeeting {
    private String title;
    private Calendar start;
    private Calendar end;
    
    private Calendar parseDate(String date){
        int year = Integer.parseInt(date.substring(0,4));
        int month = (Integer.parseInt(date.substring(5,7)) - 1);
        int day = Integer.parseInt(date.substring(8,10));
        int hour = Integer.parseInt(date.substring(11,13));
        int minute = Integer.parseInt(date.substring(14,16));
        int second = Integer.parseInt(date.substring(17,19));
        
        return (new Calendar.Builder().setDate(year, month, day)
                                      .setTimeOfDay(hour, minute, second)
                                      .build());
    }
    
    public EventMeeting(){ } // default constructor
    public EventMeeting(String t, String s, String e){
        title = t;
        start = parseDate(s);
        end = parseDate(e);
    }
    
    public String getTitle(){
        return title;
    }
    public void setTitle(String t){
        title = t;
    }
    public Calendar getStartTime(){
        return start;
    }
    public String getStartTimeString(){
        String startStr = "";
        
        startStr += start.getTime().toString().substring(0, 8); // ex: "Wed Mar " from "Wed Mar 03 16:00:00 CST 2027"
        startStr += (start.get(Calendar.DAY_OF_MONTH) + ", " + start.get(Calendar.YEAR) + " at "); // "3, 2027 at "
        
        if (start.get(Calendar.HOUR) == 0){
            startStr += "12:";
        }
        else {
            startStr += (start.get(Calendar.HOUR) + ":"); // "4:"
        }
        
        if (start.get(Calendar.MINUTE) < 10){
            startStr += ("0" + start.get(Calendar.MINUTE) + " "); // "00 "
        }
        else {
            startStr += (start.get(Calendar.MINUTE) + " ");
        }
        
        if (start.get(Calendar.AM_PM) == Calendar.AM){
            startStr += "AM";
        }
        else {
            startStr += "PM";
        }
        
        return startStr;
    }
    public void setStartTime(String s){
        start = parseDate(s);
    }
    public Calendar getEndTime(){
        return end;
    }
    public void setEndTime(String e){
        end = parseDate(e);
    }
    
    @Override
    public String toString(){
        return (title + "\n" +
                "Starts at: " + start.getTime().toString() + "\n" + 
                "Ends at: " + end.getTime().toString());
    }
}
