package domain;

import java.text.Normalizer;

public class TextNormalizer {
    public static String normalize(String texto) {
        return Normalizer
                .normalize(texto, Normalizer.Form.NFD)
                .toLowerCase()
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", "");
    }
}
