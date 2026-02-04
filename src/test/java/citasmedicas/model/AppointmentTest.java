package citasmedicas.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {
    
    private Date fechaEjemplo;
    
    @BeforeEach
    void setUp() {
        fechaEjemplo = new Date(); // Fecha actual
    }
    
    @Test
    @DisplayName("Crear cita con constructor vacío")
    void testConstructorVacio() {
        // Arrange & Act
        Appointment cita = new Appointment();
        
        // Assert
        assertNotNull(cita, "La cita no debería ser null");
        assertNull(cita.getId(), "El ID debería ser null inicialmente");
        assertNull(cita.getPatientId(), "El ID del paciente debería ser null inicialmente");
        assertNull(cita.getPatientName(), "El nombre del paciente debería ser null inicialmente");
        assertNull(cita.getDoctorName(), "El nombre del doctor debería ser null inicialmente");
        assertNull(cita.getSpecialty(), "La especialidad debería ser null inicialmente");
        assertNull(cita.getDate(), "La fecha debería ser null inicialmente");
        assertNull(cita.getTime(), "La hora debería ser null inicialmente");
        assertNull(cita.getStatus(), "El estado debería ser null inicialmente");
        assertNull(cita.getReason(), "El motivo debería ser null inicialmente");
    }
    
    @Test
    @DisplayName("Crear cita con constructor completo")
    void testConstructorCompleto() {
        // Arrange
        String id = "A001";
        String patientId = "P001";
        String patientName = "Juan Pérez";
        String doctorName = "Dr. Carlos López";
        String specialty = "Medicina General";
        Date fecha = fechaEjemplo;
        String time = "10:30";
        String status = "confirmado";
        String reason = "Control rutinario";
        
        // Act
        Appointment cita = new Appointment(id, patientId, patientName, doctorName, 
                                          specialty, fecha, time, status, reason);
        
        // Assert
        assertEquals(id, cita.getId(), "El ID debería coincidir");
        assertEquals(patientId, cita.getPatientId(), "El ID del paciente debería coincidir");
        assertEquals(patientName, cita.getPatientName(), "El nombre del paciente debería coincidir");
        assertEquals(doctorName, cita.getDoctorName(), "El nombre del doctor debería coincidir");
        assertEquals(specialty, cita.getSpecialty(), "La especialidad debería coincidir");
        assertEquals(fecha, cita.getDate(), "La fecha debería coincidir");
        assertEquals(time, cita.getTime(), "La hora debería coincidir");
        assertEquals(status, cita.getStatus(), "El estado debería coincidir");
        assertEquals(reason, cita.getReason(), "El motivo debería coincidir");
    }
    
    @Test
    @DisplayName("Getters y Setters funcionan correctamente")
    void testGettersYSetters() {
        // Arrange
        Appointment cita = new Appointment();
        Date nuevaFecha = new Date(fechaEjemplo.getTime() + 86400000); // Mañana
        
        // Act
        cita.setId("A002");
        cita.setPatientId("P002");
        cita.setPatientName("María González");
        cita.setDoctorName("Dra. Ana Martínez");
        cita.setSpecialty("Pediatría");
        cita.setDate(nuevaFecha);
        cita.setTime("15:45");
        cita.setStatus("completado");
        cita.setReason("Vacunación");
        
        // Assert
        assertEquals("A002", cita.getId(), "El ID debería actualizarse");
        assertEquals("P002", cita.getPatientId(), "El ID del paciente debería actualizarse");
        assertEquals("María González", cita.getPatientName(), "El nombre del paciente debería actualizarse");
        assertEquals("Dra. Ana Martínez", cita.getDoctorName(), "El nombre del doctor debería actualizarse");
        assertEquals("Pediatría", cita.getSpecialty(), "La especialidad debería actualizarse");
        assertEquals(nuevaFecha, cita.getDate(), "La fecha debería actualizarse");
        assertEquals("15:45", cita.getTime(), "La hora debería actualizarse");
        assertEquals("completado", cita.getStatus(), "El estado debería actualizarse");
        assertEquals("Vacunación", cita.getReason(), "El motivo debería actualizarse");
    }
    
    @Test
    @DisplayName("Método toString devuelve representación correcta")
    void testToString() {
        // Arrange
        Appointment cita = new Appointment("A003", "P003", "Carlos López", 
                                          "Dr. Roberto Sánchez", "Cardiología", 
                                          fechaEjemplo, "11:00", "confirmado", 
                                          "Chequeo cardíaco");
        
        // Act
        String resultado = cita.toString();
        
        // Assert
        assertNotNull(resultado, "toString no debería devolver null");
        assertTrue(resultado.contains("A003"), "Debería contener el ID");
        assertTrue(resultado.contains("Carlos López"), "Debería contener el nombre del paciente");
        assertTrue(resultado.contains("Dr. Roberto Sánchez"), "Debería contener el nombre del doctor");
        assertTrue(resultado.contains("Cardiología"), "Debería contener la especialidad");
        assertTrue(resultado.contains("confirmado"), "Debería contener el estado");
    }
    
    @Test
    @DisplayName("Cita con estado confirmado")
    void testCitaConfirmada() {
        // Arrange
        Appointment cita = new Appointment();
        
        // Act
        cita.setStatus("confirmado");
        
        // Assert
        assertEquals("confirmado", cita.getStatus(), "El estado debería ser 'confirmado'");
    }
    
    @Test
    @DisplayName("Cita con estado cancelado")
    void testCitaCancelada() {
        // Arrange
        Appointment cita = new Appointment();
        
        // Act
        cita.setStatus("cancelado");
        
        // Assert
        assertEquals("cancelado", cita.getStatus(), "El estado debería ser 'cancelado'");
    }
    
    @Test
    @DisplayName("Cita con estado completado")
    void testCitaCompletada() {
        // Arrange
        Appointment cita = new Appointment();
        
        // Act
        cita.setStatus("completado");
        
        // Assert
        assertEquals("completado", cita.getStatus(), "El estado debería ser 'completado'");
    }
    
    @Test
    @DisplayName("Comparar dos citas iguales")
    void testCitasIguales() {
        // Arrange
        Appointment cita1 = new Appointment("A001", "P001", "Juan", "Dr. Carlos", 
                                           "General", fechaEjemplo, "10:00", 
                                           "confirmado", "Control");
        Appointment cita2 = new Appointment("A001", "P001", "Juan", "Dr. Carlos", 
                                           "General", fechaEjemplo, "10:00", 
                                           "confirmado", "Control");
        
        // Act & Assert
        assertEquals(cita1.getId(), cita2.getId(), "Los IDs deberían ser iguales");
        assertEquals(cita1.getPatientId(), cita2.getPatientId(), "Los IDs de paciente deberían ser iguales");
        assertEquals(cita1.getDoctorName(), cita2.getDoctorName(), "Los nombres de doctor deberían ser iguales");
        assertEquals(cita1.getDate(), cita2.getDate(), "Las fechas deberían ser iguales");
        assertEquals(cita1.getTime(), cita2.getTime(), "Las horas deberían ser iguales");
        assertEquals(cita1.getStatus(), cita2.getStatus(), "Los estados deberían ser iguales");
    }
    
    @Test
    @DisplayName("Comparar dos citas diferentes")
    void testCitasDiferentes() {
        // Arrange
        Appointment cita1 = new Appointment("A001", "P001", "Juan", "Dr. Carlos", 
                                           "General", fechaEjemplo, "10:00", 
                                           "confirmado", "Control");
        Appointment cita2 = new Appointment("A002", "P002", "María", "Dra. Ana", 
                                           "Pediatría", new Date(), "15:00", 
                                           "completado", "Vacuna");
        
        // Act & Assert
        assertNotEquals(cita1.getId(), cita2.getId(), "Los IDs deberían ser diferentes");
        assertNotEquals(cita1.getPatientId(), cita2.getPatientId(), "Los IDs de paciente deberían ser diferentes");
        assertNotEquals(cita1.getDoctorName(), cita2.getDoctorName(), "Los nombres de doctor deberían ser diferentes");
        assertNotEquals(cita1.getSpecialty(), cita2.getSpecialty(), "Las especialidades deberían ser diferentes");
    }
    
    @Test
    @DisplayName("Actualizar estado de cita")
    void testActualizarEstado() {
        // Arrange
        Appointment cita = new Appointment();
        cita.setStatus("confirmado");
        
        // Act - Cambiar estado
        cita.setStatus("completado");
        
        // Assert
        assertEquals("completado", cita.getStatus(), "El estado debería actualizarse");
        assertNotEquals("confirmado", cita.getStatus(), "El estado no debería ser el anterior");
    }
    
    @Test
    @DisplayName("Cita con motivo largo")
    void testCitaMotivoLargo() {
        // Arrange
        String motivoLargo = "Control de rutina anual para verificar niveles de colesterol, " +
                           "presión arterial y realizar electrocardiograma preventivo";
        
        Appointment cita = new Appointment();
        
        // Act
        cita.setReason(motivoLargo);
        
        // Assert
        assertEquals(motivoLargo, cita.getReason(), "El motivo debería aceptar texto largo");
        assertTrue(cita.getReason().length() > 50, "El motivo debería tener más de 50 caracteres");
    }
}