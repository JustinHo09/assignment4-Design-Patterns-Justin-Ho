package eventlogger;

public interface LogDestination {

    /**
     * Writes the log message
     * @param log The log to write
     */
    public void logMessage(String log);

}
