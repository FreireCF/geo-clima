package br.com.geoclima;

import br.com.geoclima.Services.OpenWeatherService;
import br.com.geoclima.Services.ViaCepService;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        var openWeatherService = new OpenWeatherService();
        var viaCepService = new ViaCepService();
        var scanner = new Scanner(System.in);

        System.out.println("\nCep para pesquisa: ");
        var cep = scanner.nextLine();

        var viaCepResponse = viaCepService.response(cep);
        viaCepResponse.getPlace();

        System.out.println(viaCepResponse);
        System.out.println(openWeatherService.response(viaCepResponse.getPlace()));
    }
}