package application;

import java.util.Scanner;
import ui.Menu;
import services.Calculator;

public class Program {

    public static void main (String[] args){


        Scanner sc = new Scanner(System.in);

        Menu.mostrarMenu();

        System.out.print("> Escolha uma opção: ");

        int opcao = sc.nextInt();


        while(opcao != 0) {

            if (opcao >= 1 && opcao <= 4) {

                System.out.print("> Primeiro número: ");
                double num1 = sc.nextDouble();
                System.out.print("> Segundo número: ");
                double num2 = sc.nextDouble();
                double resultado;

                switch (opcao) {
                    case 1:
                        resultado = Calculator.soma(num1, num2);
                        Menu.cabecalhoResultado();
                        System.out.printf("%.2f + %.2f = %.2f%n", num1, num2, resultado);
                        break;
                    case 2:
                        resultado = Calculator.subtracao(num1, num2);
                        Menu.cabecalhoResultado();
                        System.out.printf("%.2f - %.2f = %.2f%n", num1, num2, resultado);
                        break;
                    case 3:
                        resultado = Calculator.multiplicacao(num1, num2);
                        Menu.cabecalhoResultado();
                        System.out.printf("%.2f * %.2f = %.2f%n", num1, num2, resultado);
                        break;
                    case 4:
                        if(num2 != 0) {
                            resultado = Calculator.divisao(num1, num2);
                            Menu.cabecalhoResultado();
                            System.out.printf("%.2f / %.2f = %.2f%n", num1, num2, resultado);
                        }else {
                            System.out.println();
                            System.out.println("Não é possível dividir por zero. ");
                            System.out.println();
                        }
                        break;
                }
            }else{
                    System.out.println();
                    System.out.println("Opção inválida. Tente novamente.");
                    System.out.println();
            }
            System.out.println();
            Menu.mostrarMenu();
            System.out.print("> Escolha uma opção: ");
            opcao = sc.nextInt();
        }

            System.out.println("Calculadora encerrada.");
        sc.close();

    }

}
