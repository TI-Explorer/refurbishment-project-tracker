/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ethanharainc.refurbishment_project_tracker.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author eman
 */
public final class EnvConfig {
    private static final String ENV_FILE = ".env";
    
    private static final Map<String, String> FILE_VALUES = loadEnvFile(Paths.get(ENV_FILE));
    
    private EnvConfig() { }
    
    public static String get(String key) {
        String value = System.getenv(key);
        if (value != null && !value.isBlank()){
            return value;
        }
        return FILE_VALUES.get(key);
    }
    
    public static String require(String key) {
        String value = get(key);
        
        if (value == null || value.isBlank()){
            throw new IllegalStateException("Missing required setting '" + key + "'. Add it to the .env file");
        }
        
        return value;
    }
    
    private static Map<String, String> loadEnvFile(Path path) { 
        Map<String, String> values = new HashMap<>();
        
        if (!Files.exists(path)){
            return values;
        }
        
        List<String> lines;
        
        try{
            lines = Files.readAllLines(path);
        } catch (IOException error) {
            System.err.println("WARNING: Could not read " + path + ": " + error.getMessage());
            return values;
        }
        
        for (String Unstrippedline : lines) {
            String line = Unstrippedline.strip();
            
            if(line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            
            int equals = line.indexOf('=');
            if (equals <= 0) {
                continue;
            }
            
            String key = line.substring(0, equals).strip();
            String value = line.substring(equals + 1).strip();
            
            if(value.length() >= 2 && ((value.startsWith("\"") && value.endsWith("\"")) || (value.startsWith("'") && value.endsWith("'")))) {
               value = value.substring(1, value.length() -1);
            }
            
            values.put(key, value);
        }
        return values;
    }
}
