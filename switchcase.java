package com.mycompany.javaswitchcase;

import java.util.Scanner;

public class switchcase {
    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite um número de 1 a 3:");
            int resposta = scanner.nextInt();
            
            switch (resposta) {
                case 1 -> System.out.println("maçã");
                case 2 -> System.out.println("banana");
                case 3 -> System.out.println("laranja");
                default -> System.out.println("O número é inválido");
            }
            
            System.out.println("Digite um número de 1 a 5:");
            int resposta2 = scanner.nextInt();
            
            switch (resposta2) {
                case 1 -> System.out.println("Minecraft");
                case 2 -> System.out.println("FIFA");
                case 3 -> System.out.println("Fortnite");
                case 4 -> System.out.println("Call of Duty");
                case 5 -> System.out.println("The Sims");
                default -> System.out.println("Seu jogo não foi encontrado");
            }
            
            System.out.println("Digite um número de 1 a 7:");
            int resposta3 = scanner.nextInt();
            
            switch (resposta3) {
                case 1 -> System.out.println("domingo");
                case 2 -> System.out.println("segunda-feira");
                case 3 -> System.out.println("terça-feira");
                case 4 -> System.out.println("quarta-feira");
                case 5 -> System.out.println("quinta-feira");
                case 6 -> System.out.println("sexta-feira");
                case 7 -> System.out.println("sábado");
                default -> System.out.println("Dia inválido");
            }
        }
    }
}
