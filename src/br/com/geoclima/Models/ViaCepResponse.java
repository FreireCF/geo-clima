package br.com.geoclima.Models;

public record ViaCepResponse(String logradouro, String bairro, String localidade, String uf){
    public String getPlace(){
        var mensagem = localidade+","+uf;
        return mensagem;
    }

    @Override
    public String toString(){
        String result = "";

        if(logradouro != null){
            result += "\nLogradouro: "+logradouro;
        }

        if(bairro!=null){
            result += "\nBairro: "+bairro;
        }

        result+="\nCidade: "+localidade
                +"\nEstado: "+uf;

        return result;
    }
}