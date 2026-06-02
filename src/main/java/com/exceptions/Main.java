package com.exceptions;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Integer valor;

        try{
            System.out.println("Digite a quantas moedas de 1 R$ você deseja: ");
            
            valor = scanner.nextInt();
            if(valor <= 0){
                throw new MenorIgualZeroException(valor);
            }

            System.out.println("Entregando " + valor + " moedas de 1 R$");

        }catch(MenorIgualZeroException e){
            System.out.println(e.getMessage());
        }catch(Exception e){
            System.out.println("Houve um erro desconhecido, sua operação não foi processada!");
        }finally{
            System.out.println("Operação finalizada!");
            scanner.close();
        }
    }
}