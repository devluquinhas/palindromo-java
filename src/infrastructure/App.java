package infrastructure;

import application.CheckPalindromeUseCase;
import domain.PalindromeValidator;
import domain.TextNormalizer;
import presentation.Menu;

import java.util.Scanner;

public class App {

    public void run() {
        PalindromeValidator validator = new PalindromeValidator();
        TextNormalizer normalizer = new TextNormalizer();

        CheckPalindromeUseCase useCase = new CheckPalindromeUseCase(validator, normalizer);

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu(useCase, scanner);

        menu.start();
    }
}