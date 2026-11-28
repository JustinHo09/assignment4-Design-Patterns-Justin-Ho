package eventlogger;

public class ConsoleLog implements LogDestination{

    @Override
    public void logMessage(String log){
        System.out.println(log);
    }
}
