package br.com.geoclima.Services;

import br.com.geoclima.Models.GeoCodingResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GeoCodingService {
    //944f3193c0501593af3f274b5fe13765
    //private final String geoCodingApiKey = System.getenv("GEO_CODING_API_KEY");
    private final String geoCodingApiKey = "944f3193c0501593af3f274b5fe13765"; //ALTERAR PARA PEGAR COM GETENV
    private GeoCodingResponse response;
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();
    //https://api.positionstack.com/v1/forward? access_key = YOUR_ACCESS_KEY

    public GeoCodingResponse response(String place) throws IOException, InterruptedException {
        //var place = viaCepService.getPlace(cep);
        var adress = "https://api.positionstack.com/v1/forward" + "?access_key=" +geoCodingApiKey+"&query="+place;

        HttpClient client = HttpClient.newBuilder().build();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(adress)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
        var geoCodingResponse = gson.fromJson(response.body(), GeoCodingResponse.class);
        return geoCodingResponse;
    }

    public String getLatitude(){
        return response.getLatitude();
    }

    public String getLongitude(){
        return response.getLongitude();
    }
}