package eventlogger;

import java.util.ArrayList;
import java.util.HashMap;
import java.time.*;

public class Logger {

    private static Logger loggerInstance;
    private static final String[] logLevel = {"INFO","DEBUG","ERROR"};
    private HashMap<String,ArrayList<String>> logs;
    private ArrayList<String> logQueue;

    private Logger() {
        logs = new HashMap<>();
        for (int i =0; i < logLevel.length; i++) {
            logs.put(logLevel[i],new ArrayList<String>());
        }
        logQueue = new ArrayList<>();
    }

    public static Logger getInstance() {
        if (loggerInstance == null) {
            loggerInstance = new Logger();
        }
        return loggerInstance;
    }

    public String createLog(String message, String level){
        if(logs.containsKey(level)) {
            String log = "Level: " + level + "\tTime:" + LocalDateTime.now() + "\tMessage: " + message ;
            logs.get(level).add(log);
            logQueue.add(log);
            return log;
        }
        System.out.println("Error not valid level");
        return null;
    }

    public String logHistory(){
        String result = "";
        for (String s : logQueue) {
            result += "\n" + s;
        }
        return result;
    }
}
