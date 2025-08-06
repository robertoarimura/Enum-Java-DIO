import enumeration.OperationEnum;

import java.util.Scanner;

public class Main {
    public static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {
            var option = -1;

            while(option != 5){
                System.out.println("Escolha uma opção pelo número: ");
                System.out.println("1 - Soma");
                System.out.println("2 - Subtração");
                System.out.println("3 - Multiplicação");
                System.out.println("4 - Divisão");
                System.out.println("5 - Sair");

                option = sc.nextInt();

                if (option > 5 || option < 1) {
                    System.out.println("Selecione uma opção válida");
                    continue;
                }

                if(option == 5){
                    System.out.println("Saindo...");
                    break;
                }

                var selectedOperation = OperationEnum.values()[option - 1];

                System.out.print("Digite o primeiro valor: ");
                var value1 = sc.nextDouble();
                System.out.print("Digite o segundo valor: ");
                var value2 = sc.nextDouble();

                var result = selectedOperation.getOperation().apply(value1, value2);

                System.out.printf("Resultado da operação %s: %.2f%n", selectedOperation.getSymbol(), result);


            }

            sc.close();

    }
}
