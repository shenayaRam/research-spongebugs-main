package com.sorald;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class LoggingTest {

    public static void main(String[] args) {
        System.setProperty("java.util.logging.config.file", "config1.properties");
        Logger logger = Logger.getLogger(LoggingTest.class.getSimpleName());
        logger.info("Message 1");
        System.setProperty("java.util.logging.config.file", "config2.properties");
        LogManager logManager = LogManager.getLogManager();
        try {
            logManager.readConfiguration();//logManager.readConfiguration(new FileInputStream(new File("config2.properties")));
        } catch (IOException ex) {
            Logger.getLogger(LoggingTest.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SecurityException ex) {
            Logger.getLogger(LoggingTest.class.getName()).log(Level.SEVERE, null, ex);
        }

        logger = Logger.getLogger("NewLogger");
        logger.info("Message 2");

    }
}

