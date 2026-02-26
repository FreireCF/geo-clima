package br.com.geoclima.Models;

import br.com.geoclima.Calculations.ConvertKevinToCelsius;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public record OpenWeatherResponse(List<Weather> weather,Main main){

    public String climaAtual() {
            return weather.get(0).main();
        }

        public double tempMax() {
            return main.tempMax();
        }

        public double tempMin() {
            return main.tempMin();
        }

        public double sensacaoTermica() {
            return main.feelsLike();
        }

        public record Weather(
                String main,
                String description
        ) {}

        public record Main(
                double temp,

                @SerializedName("feels_like")
                double feelsLike,

                @SerializedName("temp_min")
                double tempMin,

                @SerializedName("temp_max")
                double tempMax
        ) {}

    @Override
    public String toString(){
        var convertKtoC = new ConvertKevinToCelsius();

        var mensagem = """
            Temperatura atual: %.2f°C
            Sensação térmica: %.2f°C
            Temperatura mínima: %.2f°C
            Temperatura máxima: %.2f°C
            """.formatted(
                convertKtoC.convert(main.temp()),
                convertKtoC.convert(main.tempMax()),
                convertKtoC.convert(main.tempMin()),
                convertKtoC.convert(main.feelsLike())
        );
        return "\n"+mensagem;
    }
}