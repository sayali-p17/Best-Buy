
package com.parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
    private static final Properties property = new Properties();

    public static void loadProperties() {
        FileInputStream fis = null;
        try {
            File file = new File("src\\test\\resource\\PropertyFile\\Data.properties");
            fis = new FileInputStream(file);
            
         // Load all properties into the 'property' object
            property.load(fis);
        } 
        catch (IOException e) {
        	// If file not found or cannot be read, throw runtime exception
            throw new RuntimeException("Failed to load properties from Data.properties", e);
        } 
        finally {
        	// Ensure the file stream is closed even if an error occurs
            if (fis != null) {
                try {
                    fis.close();
                } 
                catch (IOException ignored) {
                }
            }
        }
    }


    //Fetches the value for a given key from the loaded properties and return The value as String, 
    //or null if key not found.
    public static String getData(String key) {
        return property.getProperty(key);
    }
}
