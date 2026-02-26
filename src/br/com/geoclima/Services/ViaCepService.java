package br.com.geoclima.Services;

import br.com.geoclima.Models.ViaCepResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCepService {
    //https://viacep.com.br/ws/01001000/json/
    private Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public ViaCepResponse response(String cep) throws IOException, InterruptedException {
        var adress = "https://viacep.com.br/ws/" +cep+ "/json/";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(adress)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        //System.out.println(response.body());
        var viaCepResponse = gson.fromJson(response.body(), ViaCepResponse.class);
        return viaCepResponse;
    }

//    public ViaCepGetPlace getPlace(String cep) throws IOException, InterruptedException {
//        var adress = "https://viacep.com.br/ws/" +cep+ "/json/";
//        HttpClient client = HttpClient.newHttpClient();
//        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(adress)).build();
//        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
//
//        //System.out.println(response.body());
//        var viaCepGetPlace = gson.fromJson(response.body(), ViaCepGetPlace.class);
//        return viaCepGetPlace;
//    }
}