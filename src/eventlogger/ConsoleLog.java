package eventlogger;

public class ConsoleLog implements LogDestination{

    /**
     * Prints the log in the console
     * @param log The log to write
     */
    @Override
    public void logMessage(String log){
        System.out.println(log);
    }
}
