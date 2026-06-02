package com.exceptions;

public class MenorIgualZeroException extends Exception{

    private Integer valor;
    
    public MenorIgualZeroException(Integer valor){
        this.valor = valor;
    }

    public String getMessage(){
        return "A quantia de moedas: " + valor + " é menor ou igual a zero, portanto é impossivel processar!";
    }
}
