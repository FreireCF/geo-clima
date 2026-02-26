package br.com.geoclima.Services;

import br.com.geoclima.Models.GeoCodingResponse;
import br.com.geoclima.Models.OpenWeatherResponse;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OpenWeatherService {
    //https://api.openweathermap.org/data/3.0/onecall?lat={lat}&lon={lon}&exclude={part}&appid={API key}

    public OpenWeatherResponse response(String lat, String lon) {
        //var geoCodingResponse = new GeoCodingResponse();;

        var openWeatherApiKey = System.getenv("OPEN_WEATHER_API_KEY");
//        var lat =  geoCodingResponse.getLatitude();
//        var lon =  geoCodingResponse.getLongitude();

        //https://api.openweathermap.org/data/2.5/weather?q=London,uk&APPID=944f8654af3701609523130b62fa2bda

        var adress = "https://api.openweathermap.org/data/3.0/onecall?lat="+lat+"&lon="+lon+"&appid={API key}";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(adress)).build();
        HttpResponse<String> response = client.send(request, OpenWeatherResponse.class);
        return null;
    }
}


//https://api.openweathermap.org/data/2.5/onecall?lat=-4.866019&lon=-43.341525&appid=944f8654af3701609523130b62fa2bda&units=metric&lang=pt_br


//https://api.openweathermap.org/data/3.0/onecall?lat=-=&lon=-43.341525&appid=&units=metric&lang=pt_br
