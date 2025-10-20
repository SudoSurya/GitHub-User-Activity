package com.ojas;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.ojas.models.Event;

public class Main {

    public static String callEventApi(String username){
        StringBuilder response = new StringBuilder();
        try {
            URL url = new URL("https://api.github.com/users/%s/events".replace("%s", username));

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new java.io.InputStreamReader(connection.getInputStream())
            );
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Parse the JSON array response directly with Jackson
            String responseString = response.toString();

            connection.disconnect();
        } catch (MalformedURLException ex) {
            System.out.println("Malformed URL: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println("IO Exception: " + ex.getMessage());
        }
        return response.toString();
    }


    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Please provide a GitHub username as a command-line argument.");
            return;
        }

        if(args[0].isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        if(args[0].length() < 3) {
            System.out.println("Username must be at least 3 characters long.");
            return;
        }

        if(args[0].length() > 39) {
            System.out.println("Username cannot be longer than 39 characters.");
            return;
        }

        if(args.length > 1) {
            System.out.println("Please provide only one GitHub username.");
            return;
        }   


        String responseString = callEventApi(args[0]);
        ObjectMapper objectMapper = new ObjectMapper();
        // auto-register modules (if any) and map snake_case JSON fields to camelCase Java fields
        objectMapper.findAndRegisterModules();
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        // ignore unknown properties present in GitHub events we don't model
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        Event[] eventObjects = null;
        try {
            eventObjects = objectMapper.readValue(responseString, Event[].class);
        } catch (JsonProcessingException e) {
            System.out.println("JSON Processing Exception: " + e.getMessage());
        }
        for (Event eventObj : eventObjects) {
            System.out.println("---------------------------------");
            System.out.println(eventObj);
            System.out.println("---------------------------------");
        }


    }
}