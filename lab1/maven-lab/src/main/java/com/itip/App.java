package com.itip;

import java.io.File;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.itip.JsonSerializer;
/**
 * Hello world!
 *
 */
public class App 
{
    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main( String[] args )
    {
        logger.info("Application started");
        
        String inputFilePath = "src/main/resources/person.json";

        try (Scanner scanner = new Scanner(new File(inputFilePath))) {
            String json = scanner.useDelimiter("\\Z").next();

            Person person = JsonSerializer.deserialize(json, Person.class);
            if (person != null) {
                logger.info("Deserialized person: {}", person);

                String serialized = JsonSerializer.serialize(person);
                logger.info("Person serialized to JSON: {}", serialized);
            } else {
                logger.error("Failed to deserialize person");
            }
        } catch (Exception e) {
            logger.error("Error reading file: {}", inputFilePath, e);
        }
        
        logger.info("Application finished");
    }
}