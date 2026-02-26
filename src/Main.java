import br.com.geoclima.Services.GeoCodingService;
import br.com.geoclima.Services.ViaCepService;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        //System.out.println("Hello, World!");

        var scanner = new Scanner(System.in);

        System.out.println("\nCep para pesquisa: ");
        var cep = scanner.nextLine();

        var viaCepService = new ViaCepService();
        var viaCepResponse = viaCepService.response(cep);

        viaCepResponse.getPlace();
        System.out.println(viaCepResponse);

        var geoCodingService = new GeoCodingService();
        var geoCodingResponse = geoCodingService.response(viaCepResponse.getPlace());
        System.out.println(geoCodingService);

        //OPEN WEATHER
        var lat = geoCodingService.getLatitude();
        var lon = geoCodingService.getLongitude();
    }
}