package com.example.urlshortener.domain.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShortCodeGeneratorTest {

    @Test
    void should_generate_code_with_correct_length() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        String code = generator.generate(6);

        assertNotNull(code, "Le code ne doit pas être null");
        assertEquals(6, code.length(), "Le code doit faire 6 caractères");
    }

    @Test
    void should_generate_alphanumeric_code() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        String code = generator.generate(8);

        assertTrue(code.matches("^[a-zA-Z0-9]+$"), "Le code doit être alphanumérique");
    }

    @Test
    void should_generate_different_codes_most_of_the_time() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        String code1 = generator.generate(6);
        String code2 = generator.generate(6);

        // Ce n’est pas une garantie mathématique, mais on vérifie qu’ils ne sont *en général* pas identiques
        assertNotEquals(code1, code2, "Les codes doivent généralement être différents");
    }

    @Test
    void should_throw_exception_for_invalid_length() {
        ShortCodeGenerator generator = new ShortCodeGenerator();
        assertThrows(IllegalArgumentException.class, () -> generator.generate(0));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(-5));
    }
}
