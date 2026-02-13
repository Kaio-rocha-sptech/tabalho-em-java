package com.sptech.school;

public class Main {
    public static void main(String[] args){
        System.out.println("Fazendo teste pra ver se o projeto ta funcionando!");
        System.out.println("Exercicio 1:");
        System.out.println("Quantidade de numeros: " + verificar1());
        System.out.println("Exercicio 2:");
    }
    public static int verificar1(){
        int limite = 2000;
        int qtdTotal = 0;
        for(int i = 1000; i < limite; i++){
            if(i % 11 == 5){
                qtdTotal++;
            }
        }
        return qtdTotal;
    }

    public static void tabuada(){
        int tabuadaAtual = 1;
        String mensagem = "Tabuadas: ";
        for(int i = 0; i <= 10; i++){
            if(i < 10) {
                tabuadaAtual++;
                System.out.println(tabuadaAtual + " X " + i);
                if(tabuadaAtual == 10 && i == 10){
                    break;
                }
            }
        }
    }


}
