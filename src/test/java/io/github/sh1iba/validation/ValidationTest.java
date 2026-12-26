package io.github.sh1iba.validation;

import io.github.sh1iba.exception.IncorrectRequestException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ValidationTest {

    @Test
    void shouldAcceptValidCurrencyCode() {
        assertDoesNotThrow(() -> Validation.codeValidation("USD"));
    }


    @ParameterizedTest
    @ValueSource(strings = {"US", "USDD", "usd", "123", "U1D", ""})
    void shouldRejectInvalidCurrencyCode(String code) {
        assertThrows(
                IncorrectRequestException.class,
                () -> Validation.codeValidation(code)
        );
    }
}
