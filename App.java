//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        int opcao = -1; // valor inicial diferente de 0

        while (opcao != 0) {

            System.out.println("=== CONVERSOR DE UNIDADES ===");
            System.out.println("1 - Quilômetros para Milhas");
            System.out.println("2 - Celsius para Fahrenheit");
            System.out.println("3 - Quilogramas para Libras");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = leia.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a distância em km: ");
                    double km = leia.nextDouble();
                    double milhas = km * 0.621371;
                    System.out.printf("%.1f km = %.1f milhas\n", km, milhas);
                    break;

                case 2:
                    System.out.print("Digite a temperatura em Celsius: ");
                    double celsius = leia.nextDouble();
                    double fahrenheit = (celsius * 9/5) + 32;
                    System.out.printf("%.1f°C = %.1f°F\n", celsius, fahrenheit);
                    break;

                case 3:
                    System.out.print("Digite o peso em kg: ");
                    double kg = leia.nextDouble();
                    double libras = kg * 2.20462;
                    System.out.printf("%.1f kg = %.1f libras\n", kg, libras);
                    break;

                case 0:
                    System.out.println("Encerrando. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
    }
    }
}
