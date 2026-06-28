package domain;

public class PalindromeValidator {
    public static boolean validate(String texto) {
        for (int i = 0; i < texto.length() / 2 ; i++) {
            // Primeira palavra e ultima diferentes
            if (texto.charAt(i) != texto.charAt(texto.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
