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
    private String randomWord;

    private String generateWord() throws IOException, InterruptedException
    {
        Random rand = new Random();
        String generatedWord = "0";
        HttpClient client = HttpClient.newHttpClient(); // creating new http client
        HttpRequest request = HttpRequest.newBuilder() // creating new request builder
                .uri(URI.create("https://random-word-api.herokuapp.com/word?length=5"))
                .GET()
                .build();

        try
        {
            HttpResponse<String> randomBody = client.send(request, HttpResponse.BodyHandlers.ofString());
            String responseBody = randomBody.body();
            System.out.printf("API Response: %s\n", responseBody); //debug
            generatedWord = responseBody.substring(2, 7);
            System.out.printf("API Response as Word: %s\n", generatedWord); //debug
        } catch (IOException | InterruptedException e)
        {
            e.printStackTrace();
            System.out.printf("API request failed! Taking words from local array...\n"); // falls api nicht geht, local (debug)
            int rn = rand.nextInt(constants.localWordArraySize);

            generatedWord = constants.localWordArray[rn];



        }

        return generatedWord;
    }

    public String getWord() throws IOException, InterruptedException
    {
        randomWord = generateWord();
        return randomWord;
    }
}