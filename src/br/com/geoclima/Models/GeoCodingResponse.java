package br.com.geoclima.Models;

import java.util.Map;

public record GeoCodingResponse(Map<String, String> place){
    // Map<String, Map<String, Double>> dados = gson.fromJson(json, Map.class);

    public String getLatitude(){
    var latitude = place.keySet() //pega as chaves do Map
              .stream() //tranforma as chaves em .stream para usar o .filter
              .filter(k -> k.equals("latitude")) //pega apenas o que é latitude
              .findFirst() //pega o primeiro elemnto da stream após o filtro
              .orElse("Desconhecida"); //se n existe;
     return latitude;
  }

  public String getLongitude(){
  var longitude = place.keySet()
              .stream()
              .filter(k -> k.equals("longitude"))
              .findFirst()
              .orElse("Desconhecida");
     return longitude;
  }

    @Override
    public String toString(){
        //String mensagem =
        return  "\nLatitude: "+getLatitude()
                +"\nLongitude: "+getLongitude();
        //return mensagem;
    }
}