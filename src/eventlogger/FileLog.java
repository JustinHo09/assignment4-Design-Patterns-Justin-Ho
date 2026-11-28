package eventlogger;

import java.io.FileWriter;
import java.io.IOException;

public class FileLog implements LogDestination {

    @Override
    public void logMessage(String log) {
        try (FileWriter writer = new FileWriter("log.txt",true)){
            writer.write("\n" + log);
        } catch (IOException e) {
            System.out.println("Error writing the log: "+ e);
        }
    }
}
