package com.itproject.itproject;

import java.util.*;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class IT_api // Class for all api related methods
{
    IT_constants constants = new IT_constants();

    private String generateWord() throws IOException, InterruptedException // Method to generate a random word
    {
        String randomWord = "0";

        HttpClient client = HttpClient.newHttpClient(); // Creating new http client
        HttpRequest request = HttpRequest.newBuilder() // Creating new request builder
                .uri(URI.create("https://random-word-api.herokuapp.com/word?length=5")) // Backup api (if the other one does not work) https://random-word-api.vercel.app/api?words=1&length=5
                .GET()
                .build();

        try
        {
            HttpResponse<String> randomBody = client.send(request, HttpResponse.BodyHandlers.ofString());

            String responseBody = randomBody.body();
            System.out.printf("API Response (Word generation): %s\n", responseBody);

            randomWord = responseBody.substring(2, 7);
            System.out.printf("Generated Word: %s\n", randomWord);

            if (responseBody.contains("Could not initialize")) // If api generation fails, use local generated word
                randomWord = generateLocal();

        } catch (IOException | InterruptedException e) // If api generates any unresolved error code
        {
            e.printStackTrace();

            randomWord = generateLocal(); // Use local generated word
        }

        randomWord = randomWord.toUpperCase();

        return randomWord;
    }

    private String generateLocal() // Method to pick random Word locally, when api fails
    {
        Random rand = new Random();
        int rn = rand.nextInt(constants.localWordArraySize);

        System.out.printf("API request (Word generation) failed! Taking words from local array...\n");

        String word = constants.localWordArray[rn];

        return word;
    }

    private boolean verifyWord(String inputWord) throws IOException, InterruptedException // Method to verify, if the user input is a valid word
    {
        boolean validWord = false;

        HttpClient client = HttpClient.newHttpClient(); // Creating new http client
        HttpRequest request = HttpRequest.newBuilder() // Creating new request builder
                .uri(URI.create("https://api.dictionaryapi.dev/api/v2/entries/en/" + inputWord))
                .GET()
                .build();


        try
        {
            HttpResponse<String> randomBody = client.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = randomBody.body();

            if (responseBody.contains("No Definitions Found")) // Check if api returns "No Definitions Found"
                validWord = false;
            else
                validWord = true;

        } catch (IOException | InterruptedException e)
        {
            e.printStackTrace();
            System.out.printf("API request (check word) failed! Bypass Check\n");

            validWord = true;
        }

        return validWord;
    }

    public boolean checkWord(String input) throws IOException, InterruptedException // Call method, to check if word is an actual word
    {   return verifyWord(input);   }

    public String getWord() throws IOException, InterruptedException // Call method, to get a random generated word back
    {   return generateWord();  }

}