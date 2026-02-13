package com.sptech.school;

public class Main {
    public static void main(String[] args) {
        System.out.println("HELLO WORlD!");
        boolean resultadoParImpar = verificar(23);
        if(resultadoParImpar == false){System.out.println("O numero informado é impar");}else{System.out.println("O numero informado é par");}
        boolean sla = validar(5);
        System.out.println(sla);
    }

//    public static void calcularIMC(String[] args) {
//        String nome = "kaio";
//        double altura = 1.80;
//        double peso = 57;
//
//        double resultado = peso / (altura * altura);
//
//        System.out.println("nome: " + nome + " altura: " + altura + " peso: " + peso);
//    }

//    public static void mensagem(String mensagem) {
//        System.out.println(mensagem);
//    }
//    public static int somar(int a, int b){
//        int resultado= a + b;
//    }

    // Criar um metodo que multiplicar que recebe dois valores inteiros
    // Faz a multiplciação e retorna oque deve ser exibido no console

//    public static int multiplicar(int c, int d){
//        double result = d * c;
//    }

    // criar um metodo que receba um numero inteiro que verifique
    // se é par ou impar e retorne true ou false e exiba "O numero informado é par"ou "O numero informado é impar".
    public static boolean verificar(int valor){
        if(valor % 2 == 0){
            return  true;
        }else {
            return false;
        }
    }


    public static boolean validar(int n){
        return n % 2 == 0;
    }
}
