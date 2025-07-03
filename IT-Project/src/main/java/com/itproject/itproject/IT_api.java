package com.itproject.itproject;

import java.util.*;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class IT_api
{
    IT_constants constants = new IT_constants();

    private String generateWord() throws IOException, InterruptedException // method to generate a random word (private)
    {
        String randomWord = "0";

        HttpClient client = HttpClient.newHttpClient(); // creating new http client
        HttpRequest request = HttpRequest.newBuilder() // creating new request builder
                .uri(URI.create("https://random-word-api.herokuapp.com/word?length=5")) // backup api https://random-word-api.vercel.app/api?words=1&length=5
                .GET()
                .build();

        try
        {
            HttpResponse<String> randomBody = client.send(request, HttpResponse.BodyHandlers.ofString());

            String responseBody = randomBody.body();
            System.out.printf("API Response (Word generation): %s\n", responseBody); //debug

            randomWord = responseBody.substring(2, 7);
            System.out.printf("Generated Word: %s\n", randomWord); //debug

            if (responseBody.contains("Could not initialize")) // if api generation fails
                randomWord = generateLocal();

        } catch (IOException | InterruptedException e) // if api generates any unresolved error code
        {
            e.printStackTrace();

            randomWord = generateLocal();
        }

        randomWord = randomWord.toUpperCase();

        return randomWord;
    }

    private String generateLocal() // method to pick random Word locally incase api fails
    {
        Random rand = new Random();
        int rn = rand.nextInt(constants.localWordArraySize);

        System.out.printf("API request (Word generation) failed! Taking words from local array...\n"); // falls api nicht geht, local (debug)

        String word = constants.localWordArray[rn];

        return word;
    }

    private boolean verifyWord(String inputWord) throws IOException, InterruptedException // method to verify if userinput is a real word (private)
    {
        boolean validWord = false;

        HttpClient client = HttpClient.newHttpClient(); // creating new http client
        HttpRequest request = HttpRequest.newBuilder() // creating new request builder
                .uri(URI.create("https://api.dictionaryapi.dev/api/v2/entries/en/" + inputWord))
                .GET()
                .build();


        try
        {
            HttpResponse<String> randomBody = client.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = randomBody.body();

            if (responseBody.contains("No Definitions Found")) // check if api does not find a definition
                validWord = false;
            else
                validWord = true;
        } catch (IOException | InterruptedException e)
        {
            e.printStackTrace();
            System.out.printf("API request (check word) failed! Taking words from local array...\n"); // falls api nicht geht, local (debug)

            for (int i = 0; i < constants.localWordArraySize; i++)
            {
                if (inputWord == constants.localWordArray[i])
                {
                    validWord = true;
                    break;
                }
            }
        }

        return validWord;
    }

    public boolean checkWord(String input) throws IOException, InterruptedException // call method to check if word is an actual word (public)
    {   return verifyWord(input);   }

    public String getWord() throws IOException, InterruptedException // call method to generate a random Word (public)
    {   return generateWord();  }
}