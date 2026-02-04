package citasmedicas.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilTest {
    
    @ParameterizedTest
    @CsvSource({
        "usuario@mail.com, true",
        "nombre.apellido@dominio.com, true",
        "user123@empresa.co, true",
        "a@b.c, true",
        "usuario@sub.dominio.com, true"
    })
    @DisplayName("Validar emails correctos")
    void testIsValidEmailCorrectos(String email, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidEmail(email));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "  ", "\t", "\n"})
    @DisplayName("Validar emails vacíos o blancos")
    void testIsValidEmailVacios(String email) {
        assertFalse(ValidationUtil.isValidEmail(email));
    }
    
    @ParameterizedTest
    @CsvSource({
        "sinarroba, false",
        "@sinusuario.com, false",
        "usuario@, false",
        "usuario@.com, false",
        "usuario@com, false"
    })
    @DisplayName("Validar emails incorrectos")
    void testIsValidEmailIncorrectos(String email, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidEmail(email));
    }
    
    @ParameterizedTest
    @CsvSource({
        "Juan, true",
        "María José, true",
        "Ana María, true",
        "Carlos Alberto, true",
        "Jorge Luis, true"
    })
    @DisplayName("Validar nombres correctos")
    void testIsValidNameCorrectos(String name, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidName(name));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "  ", "A", "1", "123", "@#$"})
    @DisplayName("Validar nombres incorrectos")
    void testIsValidNameIncorrectos(String name) {
        assertFalse(ValidationUtil.isValidName(name));
    }
    
    @ParameterizedTest
    @ValueSource(strings = {"123456", "password", "contraseña123", "abcdef"})
    @DisplayName("Validar contraseñas correctas")
    void testIsValidPasswordCorrectas(String password) {
        assertTrue(ValidationUtil.isValidPassword(password));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "123", "12345"})
    @DisplayName("Validar contraseñas incorrectas")
    void testIsValidPasswordIncorrectas(String password) {
        assertFalse(ValidationUtil.isValidPassword(password));
    }
    
    @ParameterizedTest
    @CsvSource({
        "00:00, true",
        "08:00, true",
        "12:30, true",
        "23:59, true",
        "14:15, true"
    })
    @DisplayName("Validar horas correctas")
    void testIsValidTimeCorrectas(String time, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidTime(time));
    }
    
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "25:00", "12:60", "8:00", "08:0", "abc"})
    @DisplayName("Validar horas incorrectas")
    void testIsValidTimeIncorrectas(String time) {
        assertFalse(ValidationUtil.isValidTime(time));
    }
    
    @ParameterizedTest
    @CsvSource({
        "08:00, 12:00, true",
        "09:00, 09:30, true",
        "14:00, 18:30, true",
        "10:00, 10:01, true"
    })
    @DisplayName("Validar rangos de tiempo correctos")
    void testIsValidTimeRangeCorrectos(String start, String end, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidTimeRange(start, end));
    }
    
    @ParameterizedTest
    @CsvSource({
        "12:00, 08:00, false",
        "09:00, 09:00, false",
        "10:00, 09:59, false",
        "14:00, 13:59, false"
    })
    @DisplayName("Validar rangos de tiempo incorrectos")
    void testIsValidTimeRangeIncorrectos(String start, String end, boolean expected) {
        assertEquals(expected, ValidationUtil.isValidTimeRange(start, end));
    }
    
    @Test
    @DisplayName("Validar rango con horas inválidas")
    void testIsValidTimeRangeHorasInvalidas() {
        assertFalse(ValidationUtil.isValidTimeRange("25:00", "26:00"));
        assertFalse(ValidationUtil.isValidTimeRange("08:00", "25:00"));
        assertFalse(ValidationUtil.isValidTimeRange(null, "12:00"));
        assertFalse(ValidationUtil.isValidTimeRange("08:00", null));
        assertFalse(ValidationUtil.isValidTimeRange("", "12:00"));
        assertFalse(ValidationUtil.isValidTimeRange("08:00", ""));
    }
    
    @ParameterizedTest
    @ValueSource(ints = {15, 20, 30, 45, 60, 75, 90, 105, 120})
    @DisplayName("Validar duraciones correctas")
    void testIsValidDurationCorrectas(int duration) {
        assertTrue(ValidationUtil.isValidDuration(duration));
    }
    
    @ParameterizedTest
    @ValueSource(ints = {0, 5, 10, 14, 121, 130})
    @DisplayName("Validar duraciones fuera de rango")
    void testIsValidDurationFueraRango(int duration) {
        assertFalse(ValidationUtil.isValidDuration(duration));
    }
    
    @ParameterizedTest
    @ValueSource(ints = {16, 22, 31, 44, 61})
    @DisplayName("Validar duraciones no múltiplo de 5")
    void testIsValidDurationNoMultiplo5(int duration) {
        assertFalse(ValidationUtil.isValidDuration(duration));
    }
    
    @Test
    @DisplayName("Validar null en todos los métodos")
    void testAllMethodsWithNull() {
        assertFalse(ValidationUtil.isValidEmail(null));
        assertFalse(ValidationUtil.isValidName(null));
        assertFalse(ValidationUtil.isValidPassword(null));
        assertFalse(ValidationUtil.isValidTime(null));
        assertFalse(ValidationUtil.isValidTimeRange(null, "12:00"));
        assertFalse(ValidationUtil.isValidTimeRange("12:00", null));
        assertFalse(ValidationUtil.isValidTimeRange(null, null));
    }
    
    @Test
    @DisplayName("Validar strings con solo espacios")
    void testAllMethodsWithSpaces() {
        assertFalse(ValidationUtil.isValidEmail("   "));
        assertFalse(ValidationUtil.isValidName("   "));
        assertFalse(ValidationUtil.isValidPassword("   "));
        assertFalse(ValidationUtil.isValidTime("   "));
        assertFalse(ValidationUtil.isValidTimeRange("   ", "12:00"));
        assertFalse(ValidationUtil.isValidTimeRange("12:00", "   "));
    }
    
    @Test
    @DisplayName("Validar extremos de rango de duración")
    void testDurationExtremos() {
        assertTrue(ValidationUtil.isValidDuration(15));
        assertTrue(ValidationUtil.isValidDuration(120));
        assertFalse(ValidationUtil.isValidDuration(14));
        assertFalse(ValidationUtil.isValidDuration(121));
    }
    
    @Test
    @DisplayName("Validar formatos de hora límite")
    void testTimeFormatoLimite() {
        assertTrue(ValidationUtil.isValidTime("00:00"));
        assertTrue(ValidationUtil.isValidTime("23:59"));
        assertFalse(ValidationUtil.isValidTime("24:00"));
        assertFalse(ValidationUtil.isValidTime("23:60"));
    }
}