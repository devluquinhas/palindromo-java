package application;

import domain.PalindromeValidator;
import domain.TextNormalizer;

public class CheckPalindromeUseCase {
    private final PalindromeValidator validator;
    private final TextNormalizer normalizer;

    public CheckPalindromeUseCase(PalindromeValidator validator, TextNormalizer normalizer) {
        this.validator = validator;
        this.normalizer = normalizer;
    }

    public boolean execute(String texto) {
        String normalizado = normalizer.normalize(texto);
        return validator.validate(normalizado);
    }
}
