package presentation;

import application.CheckPalindromeUseCase;

import java.util.Scanner;

public class Menu {
    private final CheckPalindromeUseCase useCase;
    private final Scanner scanner;

    public Menu(CheckPalindromeUseCase useCase, Scanner scanner) {
        this.useCase = useCase;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.printf("[ Sistema de Palíndromo ]%nEstudando o java na prática.%n%nPara sair, digite 'sair'");
            System.out.printf("%n%nInsira uma palavra/frase para verificar: ");

            String texto = scanner.nextLine();

            if (texto.equalsIgnoreCase("sair")) { break; }
            if (texto == null || texto.trim().isEmpty()) {
                System.out.println("Digite uma palavra/frase!");
                scanner.nextLine();
                continue;
            }

            boolean resultado = useCase.execute(texto);

            if (resultado) {
                System.out.printf("A palavra/frase '%s' é um palíndromo!%n", texto);
            } else {
                System.out.printf("A palavra/frase '%s' não é um palíndromo!%n", texto);
            }

            scanner.nextLine();
        }

        scanner.close();
    }
}
