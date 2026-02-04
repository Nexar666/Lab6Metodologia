package citasmedicas.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleTest {
    
    private Date fechaEjemplo;
    
    @BeforeEach
    void setUp() {
        fechaEjemplo = new Date();
    }
    
    @Test
    @DisplayName("Crear horario con constructor vacío")
    void testConstructorVacio() {
        // Arrange & Act
        Schedule horario = new Schedule();
        
        // Assert
        assertNotNull(horario, "El horario no debería ser null");
        assertNull(horario.getId(), "El ID debería ser null inicialmente");
        assertNull(horario.getDoctorName(), "El nombre del doctor debería ser null inicialmente");
        assertNull(horario.getSpecialty(), "La especialidad debería ser null inicialmente");
        assertNull(horario.getDate(), "La fecha debería ser null inicialmente");
        assertNull(horario.getStartTime(), "La hora de inicio debería ser null inicialmente");
        assertNull(horario.getEndTime(), "La hora de fin debería ser null inicialmente");
        assertEquals(0, horario.getDuration(), "La duración debería ser 0 inicialmente");
        assertFalse(horario.isAvailable(), "No debería estar disponible inicialmente");
    }
    
    @Test
    @DisplayName("Crear horario con constructor completo")
    void testConstructorCompleto() {
        // Arrange
        String id = "S001";
        String doctorName = "Dr. Carlos López";
        String specialty = "Medicina General";
        Date fecha = fechaEjemplo;
        String startTime = "08:00";
        String endTime = "12:00";
        int duration = 30;
        boolean available = true;
        
        // Act
        Schedule horario = new Schedule(id, doctorName, specialty, fecha, 
                                       startTime, endTime, duration, available);
        
        // Assert
        assertEquals(id, horario.getId(), "El ID debería coincidir");
        assertEquals(doctorName, horario.getDoctorName(), "El nombre del doctor debería coincidir");
        assertEquals(specialty, horario.getSpecialty(), "La especialidad debería coincidir");
        assertEquals(fecha, horario.getDate(), "La fecha debería coincidir");
        assertEquals(startTime, horario.getStartTime(), "La hora de inicio debería coincidir");
        assertEquals(endTime, horario.getEndTime(), "La hora de fin debería coincidir");
        assertEquals(duration, horario.getDuration(), "La duración debería coincidir");
        assertTrue(horario.isAvailable(), "Debería estar disponible");
    }
    
    @Test
    @DisplayName("Getters y Setters funcionan correctamente")
    void testGettersYSetters() {
        // Arrange
        Schedule horario = new Schedule();
        Date nuevaFecha = new Date(fechaEjemplo.getTime() + 86400000); // Mañana
        
        // Act
        horario.setId("S002");
        horario.setDoctorName("Dra. Ana Martínez");
        horario.setSpecialty("Pediatría");
        horario.setDate(nuevaFecha);
        horario.setStartTime("14:00");
        horario.setEndTime("18:00");
        horario.setDuration(45);
        horario.setAvailable(true);
        
        // Assert
        assertEquals("S002", horario.getId(), "El ID debería actualizarse");
        assertEquals("Dra. Ana Martínez", horario.getDoctorName(), "El nombre del doctor debería actualizarse");
        assertEquals("Pediatría", horario.getSpecialty(), "La especialidad debería actualizarse");
        assertEquals(nuevaFecha, horario.getDate(), "La fecha debería actualizarse");
        assertEquals("14:00", horario.getStartTime(), "La hora de inicio debería actualizarse");
        assertEquals("18:00", horario.getEndTime(), "La hora de fin debería actualizarse");
        assertEquals(45, horario.getDuration(), "La duración debería actualizarse");
        assertTrue(horario.isAvailable(), "Debería estar disponible");
    }
    
    @Test
    @DisplayName("Método toString devuelve representación correcta")
    void testToString() {
        // Arrange
        Schedule horario = new Schedule("S003", "Dr. Roberto Sánchez", "Cardiología", 
                                       fechaEjemplo, "09:00", "13:00", 40, true);
        
        // Act
        String resultado = horario.toString();
        
        // Assert
        assertNotNull(resultado, "toString no debería devolver null");
        assertTrue(resultado.contains("S003"), "Debería contener el ID");
        assertTrue(resultado.contains("Dr. Roberto Sánchez"), "Debería contener el nombre del doctor");
        assertTrue(resultado.contains("Cardiología"), "Debería contener la especialidad");
        assertTrue(resultado.contains("09:00"), "Debería contener la hora de inicio");
        assertTrue(resultado.contains("13:00"), "Debería contener la hora de fin");
        assertTrue(resultado.contains("40"), "Debería contener la duración");
        assertTrue(resultado.contains("disponible=true"), "Debería indicar disponibilidad");
    }
    
    @Test
    @DisplayName("Horario disponible")
    void testHorarioDisponible() {
        // Arrange
        Schedule horario = new Schedule();
        
        // Act
        horario.setAvailable(true);
        
        // Assert
        assertTrue(horario.isAvailable(), "El horario debería estar disponible");
    }
    
    @Test
    @DisplayName("Horario no disponible")
    void testHorarioNoDisponible() {
        // Arrange
        Schedule horario = new Schedule();
        
        // Act
        horario.setAvailable(false);
        
        // Assert
        assertFalse(horario.isAvailable(), "El horario no debería estar disponible");
    }
    
    @Test
    @DisplayName("Cambiar disponibilidad del horario")
    void testCambiarDisponibilidad() {
        // Arrange
        Schedule horario = new Schedule();
        horario.setAvailable(true);
        
        // Act - Cambiar a no disponible
        horario.setAvailable(false);
        
        // Assert
        assertFalse(horario.isAvailable(), "El horario debería cambiar a no disponible");
        
        // Act - Cambiar de nuevo a disponible
        horario.setAvailable(true);
        
        // Assert
        assertTrue(horario.isAvailable(), "El horario debería cambiar a disponible");
    }
    
    @Test
    @DisplayName("Duración válida para citas")
    void testDuracionValida() {
        // Arrange
        Schedule horario = new Schedule();
        
        // Act - Establecer duración típica
        horario.setDuration(30);
        
        // Assert
        assertEquals(30, horario.getDuration(), "La duración debería ser 30 minutos");
        assertTrue(horario.getDuration() >= 15, "La duración debería ser al menos 15 minutos");
        assertTrue(horario.getDuration() <= 120, "La duración debería ser máximo 120 minutos");
    }
    
    @Test
    @DisplayName("Comparar dos horarios iguales")
    void testHorariosIguales() {
        // Arrange
        Schedule horario1 = new Schedule("S001", "Dr. Carlos", "General", 
                                        fechaEjemplo, "08:00", "12:00", 30, true);
        Schedule horario2 = new Schedule("S001", "Dr. Carlos", "General", 
                                        fechaEjemplo, "08:00", "12:00", 30, true);
        
        // Act & Assert
        assertEquals(horario1.getId(), horario2.getId(), "Los IDs deberían ser iguales");
        assertEquals(horario1.getDoctorName(), horario2.getDoctorName(), "Los nombres de doctor deberían ser iguales");
        assertEquals(horario1.getSpecialty(), horario2.getSpecialty(), "Las especialidades deberían ser iguales");
        assertEquals(horario1.getStartTime(), horario2.getStartTime(), "Las horas de inicio deberían ser iguales");
        assertEquals(horario1.getEndTime(), horario2.getEndTime(), "Las horas de fin deberían ser iguales");
        assertEquals(horario1.getDuration(), horario2.getDuration(), "Las duraciones deberían ser iguales");
        assertEquals(horario1.isAvailable(), horario2.isAvailable(), "Las disponibilidades deberían ser iguales");
    }
    
    @Test
    @DisplayName("Comparar dos horarios diferentes")
    void testHorariosDiferentes() {
        // Arrange
        Schedule horario1 = new Schedule("S001", "Dr. Carlos", "General", 
                                        fechaEjemplo, "08:00", "12:00", 30, true);
        Schedule horario2 = new Schedule("S002", "Dra. Ana", "Pediatría", 
                                        new Date(), "14:00", "18:00", 45, false);
        
        // Act & Assert
        assertNotEquals(horario1.getId(), horario2.getId(), "Los IDs deberían ser diferentes");
        assertNotEquals(horario1.getDoctorName(), horario2.getDoctorName(), "Los nombres de doctor deberían ser diferentes");
        assertNotEquals(horario1.getSpecialty(), horario2.getSpecialty(), "Las especialidades deberían ser diferentes");
        assertNotEquals(horario1.getStartTime(), horario2.getStartTime(), "Las horas de inicio deberían ser diferentes");
        assertNotEquals(horario1.getDuration(), horario2.getDuration(), "Las duraciones deberían ser diferentes");
    }
    
    @Test
    @DisplayName("Horario con duración atípica pero válida")
    void testDuracionAtipica() {
        // Arrange
        Schedule horario = new Schedule();
        
        // Act - Establecer duraciones atípicas pero válidas
        horario.setDuration(15); // Mínimo permitido
        assertEquals(15, horario.getDuration(), "Debería aceptar 15 minutos");
        
        horario.setDuration(120); // Máximo permitido
        assertEquals(120, horario.getDuration(), "Debería aceptar 120 minutos");
        
        horario.setDuration(75); // No múltiplo de 5 común
        assertEquals(75, horario.getDuration(), "Debería aceptar 75 minutos");
    }
    
    @Test
    @DisplayName("Horario con rango de tiempo completo")
    void testRangoTiempoCompleto() {
        // Arrange
        Schedule horario = new Schedule();
        
        // Act
        horario.setStartTime("08:00");
        horario.setEndTime("20:00");
        
        // Assert
        assertEquals("08:00", horario.getStartTime(), "La hora de inicio debería ser 08:00");
        assertEquals("20:00", horario.getEndTime(), "La hora de fin debería ser 20:00");
        
        // Calcular horas totales
        String[] start = horario.getStartTime().split(":");
        String[] end = horario.getEndTime().split(":");
        int startHour = Integer.parseInt(start[0]);
        int endHour = Integer.parseInt(end[0]);
        int horasTotales = endHour - startHour;
        
        assertEquals(12, horasTotales, "El horario debería cubrir 12 horas");
    }
}