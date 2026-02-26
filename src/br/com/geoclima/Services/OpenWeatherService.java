package br.com.geoclima.Services;

import br.com.geoclima.Calculations.ConvertKevinToCelsius;
import br.com.geoclima.Models.OpenWeatherResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OpenWeatherService {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public OpenWeatherResponse response(String place) throws IOException, InterruptedException {
        var convertKtoC = new ConvertKevinToCelsius();
        var openWeatherApiKey = System.getenv("OPEN_WEATHER_API_KEY");

        var adress = "https://api.openweathermap.org/data/2.5/weather?q="+String.valueOf(place.replace(" ", "+"))+",BR&APPID="+openWeatherApiKey;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(adress)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        //System.out.println(response.body());
        var openWeatherResponse = gson.fromJson(response.body(), OpenWeatherResponse.class);

        System.out.printf("%.2f",convertKtoC.convert(openWeatherResponse.tempMax()));

        return openWeatherResponse;
    }
}