package eventlogger;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class LoggerTest {

    private Logger logger;

    @org.junit.jupiter.api.BeforeEach
    void setUp() throws IOException {
        logger = Logger.getInstance();
        logger.createLog("The chicken bake get 5 big booms","INFO");
        logger.createLog("The problem is in like 102","DEBUG");
        logger.createLog("Stack overflow error","ERROR");
    }

    @Test
    void createLogConsole() throws IOException {
        assertNotNull(logger.createLog("The problem is in line 405","DEBUG"));
    }

    @Test
    void createLogFile() throws IOException {
        logger.setDestination(new FileLog());
        assertNotNull(logger.createLog("Index out of bounds brother","ERROR"));
    }

    @Test
    void logHistory() throws IOException {
        assertNotNull("",logger.logHistory());
    }

    @Test
    void archieveLog(){
        assertTrue(logger.archiveLogs());
    }

    @Test
    void logFiler(){
        System.out.println("HERE:");
        logger.logLevelFilter("INFO");
        System.out.println();
        logger.logLevelFilter("DEBUG");
        System.out.println();
        logger.logLevelFilter("ERROR");
    }
}