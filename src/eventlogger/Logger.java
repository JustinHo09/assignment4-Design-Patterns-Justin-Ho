package eventlogger;

import java.util.ArrayList;
import java.util.HashMap;
import java.time.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Logger {

    private static Logger loggerInstance;
    private static final String[] logLevel = {"INFO","DEBUG","ERROR"};
    private HashMap<String,ArrayList<String>> logs;
    private ArrayList<String> logQueue;
    private LogDestination destination;

    /**
     *  Constructor for the Logger Singleton
     */
    private Logger() {
        logs = new HashMap<>();
        for (int i =0; i < logLevel.length; i++) {
            logs.put(logLevel[i],new ArrayList<String>());
        }
        logQueue = new ArrayList<>();
        destination = new ConsoleLog();
    }

    /**
     * This retrieves or creates the instance so that only one is made.
     * @return
     */
    public static Logger getInstance() {
        if (loggerInstance == null) {
            loggerInstance = new Logger();
        }
        return loggerInstance;
    }

    /**
     * Creates the log using the level and message
     * @param message The message for the Log
     * @param level The level of it like ERROR
     * @return String representing the log
     */
    public String createLog(String message, String level) {
        if(logs.containsKey(level)) {
            String log = "Level: " + level + "\tTime:" + LocalDateTime.now() + "\tMessage: " + message ;
            logs.get(level).add(log);
            logQueue.add(log);
            destination.logMessage(log);
            return log;
        }
        System.out.println("Error not valid level");
        return null;
    }

    /**
     * Makes a string of the entire log history
     * @return A string with the entire log history each entry seperated by \n
     */
    public String logHistory(){
        String result = "";
        for (String s : logQueue) {
            result += "\n" + s;
        }
        return result;
    }

    /**
     * This sets the destination of the log using the interface implementations
     * @param destination The implementation of the destination which to write the results to.
     */
    public void setDestination(LogDestination destination){
        this.destination = destination;
    }

    /**
     * Creates a text file with all the logs in it.
     * @return True is successful false if not.
     */
    public boolean archiveLogs(){
        for (String s : logQueue) {
            try (FileWriter writer = new FileWriter("log" + LocalDate.now() + ".txt",true)){
                writer.write("\n" + s);
            } catch (IOException e) {
                System.out.println("Error writing the log: "+ e);
                return false;
            }
        }
        return true;
    }

    /**
     * Prints and gives a string of all the logs of a specific level
     * @param level
     */
    public void logLevelFilter(String level){
        if(logs.containsKey(level)) {
            String result = "";
            for (String s : logs.get(level)) {
                result += "\n" + s;
            }
            System.out.println(result);
        }
    }
}
