package org.itip;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InputStream;
import java.util.Properties;

public class App {
    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        logger.info("Program started");
        
        try (InputStream input = App.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            if (input != null) {
                Properties prop = new Properties();
                prop.load(input);
                logger.info("--- Build Passport ---");
                logger.info("User: {}", prop.getProperty("build.user"));
                logger.info("OS: {}", prop.getProperty("build.os"));
                logger.info("Java: {}", prop.getProperty("build.java.version"));
                logger.info("Time: {}", prop.getProperty("build.time"));
                logger.info("Greeting: {}", prop.getProperty("build.greeting"));
                logger.info("----------------------");
            } else {
                logger.warn("build-passport.properties not found!");
            }
        } catch (Exception ex) {
            logger.error("Error reading build passport", ex);
        }

        System.out.println("Hello! Please enter a string:");
        
        String userInput = "Hello World!";
        
        String reversed = StringUtils.reverse(userInput);
        String capitalized = StringUtils.capitalize(userInput);
        
        logger.info("User input: {}", userInput);
        logger.info("Reversed string: {}", reversed);
        logger.info("Capitalized string: {}", capitalized);
        
        System.out.println("Reversed: " + reversed);
        System.out.println("Capitalized: " + capitalized);
        
        logger.info("Program completed");
    }
}