package br.com.geoclima.Models;

public record ViaCepResponse(String logradouro, String bairro, String localidade, String uf){
    public String getPlace(){
        var mensagem = localidade;
        return mensagem;
    }

    @Override
    public String toString(){
        var result = "";

        result+="\nCidade: "+localidade
                +"\nEstado: "+uf;

        if(!logradouro.isEmpty()){
            result += "\nLogradouro: "+logradouro;
        }

        if(!bairro.isEmpty()){
            result += "\nBairro: "+bairro;
        }
        return result;
    }
}