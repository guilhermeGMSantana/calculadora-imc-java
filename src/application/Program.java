package application;

import entities.Imc;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-----CALCULADORA DE IMC-----");
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        System.out.print("Altura (m): ");
        double altura = sc.nextDouble();
        Imc imc = new Imc(peso, altura);

        imc.classificacaoImc();
        System.out.println();
        System.out.println(imc);

        sc.close();
    }
}
