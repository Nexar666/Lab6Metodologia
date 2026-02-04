package citasmedicas.controller;

import citasmedicas.model.Database;
import citasmedicas.model.Schedule;
import citasmedicas.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleControllerTest {
    
    private ScheduleController scheduleController;
    private Database database;
    
    @BeforeEach
    void setUp() throws Exception {
        java.lang.reflect.Field instanceField = Database.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
        
        database = Database.getInstance();
        scheduleController = new ScheduleController();
    }
    
    @Test
    @DisplayName("createSchedule exitoso como admin")
    void testCreateScheduleExitosoAdmin() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "Medicina General", fechaFutura, 
            "09:00", "12:00", 30, true);
        
        assertTrue(resultado, "Admin debería poder crear horarios");
        
        List<Schedule> schedules = scheduleController.getAllSchedules();
        assertTrue(schedules.size() >= 6);
    }
    
    @Test
    @DisplayName("createSchedule falla si no es admin")
    void testCreateScheduleNoAdmin() {
        database.setCurrentUser(new User("U2", "Paciente", "paciente@mail.com", "123456", "patient"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "General", fechaFutura, "09:00", "12:00", 30, true);
        
        assertFalse(resultado, "Paciente no debería crear horarios");
    }
    
    @Test
    @DisplayName("createSchedule falla con fecha pasada")
    void testCreateScheduleFechaPasada() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -7);
        Date fechaPasada = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "General", fechaPasada, "09:00", "12:00", 30, true);
        
        assertFalse(resultado, "No debería crear horario en fecha pasada");
    }
    
    @Test
    @DisplayName("createSchedule falla con hora inválida")
    void testCreateScheduleHoraInvalida() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "General", fechaFutura, "25:00", "12:00", 30, true);
        
        assertFalse(resultado, "No debería crear con hora inválida");
    }
    
    @Test
    @DisplayName("createSchedule falla con duración inválida")
    void testCreateScheduleDuracionInvalida() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "General", fechaFutura, "09:00", "12:00", 32, true);
        
        assertFalse(resultado, "No debería crear con duración inválida");
    }
    
    @Test
    @DisplayName("createSchedule con campos vacíos falla")
    void testCreateScheduleCamposVacios() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "", "General", fechaFutura, "09:00", "12:00", 30, true);
        
        assertFalse(resultado, "No debería crear con nombre vacío");
    }
    
    @Test
    @DisplayName("createSchedule con especialidad vacía falla")
    void testCreateScheduleEspecialidadVacia() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fechaFutura = cal.getTime();
        
        boolean resultado = scheduleController.createSchedule(
            "Dr. Test", "", fechaFutura, "09:00", "12:00", 30, true);
        
        assertFalse(resultado, "No debería crear con especialidad vacía");
    }
    
    @Test
    @DisplayName("updateSchedule exitoso como admin")
    void testUpdateScheduleExitoso() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fecha = cal.getTime();
        
        boolean creado = scheduleController.createSchedule(
            "Dr. Original", "General", fecha, "09:00", "12:00", 30, true);
        assertTrue(creado);
        
        List<Schedule> schedules = scheduleController.getAllSchedules();
        Schedule ultimo = schedules.get(schedules.size() - 1);
        String scheduleId = ultimo.getId();
        
        boolean resultado = scheduleController.updateSchedule(
            scheduleId, "Dr. Actualizado", "Pediatría", fecha, 
            "10:00", "13:00", 45, false);
        
        assertTrue(resultado, "Debería actualizar exitosamente");
        
        Schedule actualizado = database.getScheduleById(scheduleId);
        assertEquals("Dr. Actualizado", actualizado.getDoctorName());
        assertEquals("Pediatría", actualizado.getSpecialty());
        assertEquals("10:00", actualizado.getStartTime());
        assertFalse(actualizado.isAvailable());
    }
    
    @Test
    @DisplayName("deleteSchedule exitoso como admin")
    void testDeleteScheduleExitoso() {
        database.setCurrentUser(new User("U1", "Admin", "admin@mail.com", "admin123", "admin"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fecha = cal.getTime();
        
        boolean creado = scheduleController.createSchedule(
            "Dr. Eliminar", "General", fecha, "09:00", "12:00", 30, true);
        assertTrue(creado);
        
        List<Schedule> antes = scheduleController.getAllSchedules();
        Schedule ultimo = antes.get(antes.size() - 1);
        String scheduleId = ultimo.getId();
        
        boolean resultado = scheduleController.deleteSchedule(scheduleId);
        
        assertTrue(resultado, "Debería eliminar exitosamente");
        
        assertNull(database.getScheduleById(scheduleId));
    }
    
    @Test
    @DisplayName("getSchedulesByDate retorna lista correcta")
    void testGetSchedulesByDate() {
        Date hoy = new Date();
        
        List<Schedule> schedules = scheduleController.getSchedulesByDate(hoy);
        
        assertNotNull(schedules);
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String hoyStr = sdf.format(hoy);
        for (Schedule s : schedules) {
            assertEquals(hoyStr, sdf.format(s.getDate()));
        }
    }
    
    @Test
    @DisplayName("getSchedulesByDate con null retorna lista vacía")
    void testGetSchedulesByDateNull() {
        List<Schedule> schedules = scheduleController.getSchedulesByDate(null);
        
        assertNotNull(schedules);
        assertTrue(schedules.isEmpty());
    }
    
    @Test
    @DisplayName("getSchedulesBySpecialty retorna especialidad correcta")
    void testGetSchedulesBySpecialty() {
        String especialidad = "Medicina General";
        
        List<Schedule> schedules = scheduleController.getSchedulesBySpecialty(especialidad);
        
        assertNotNull(schedules);
        
        for (Schedule s : schedules) {
            assertEquals(especialidad, s.getSpecialty());
            assertTrue(s.isAvailable());
        }
    }
    
    @Test
    @DisplayName("getSchedulesBySpecialty con null retorna lista vacía")
    void testGetSchedulesBySpecialtyNull() {
        List<Schedule> schedules = scheduleController.getSchedulesBySpecialty(null);
        
        assertNotNull(schedules);
        assertTrue(schedules.isEmpty());
    }
    
    @Test
    @DisplayName("getSchedulesBySpecialty con string vacío retorna lista vacía")
    void testGetSchedulesBySpecialtyEmpty() {
        List<Schedule> schedules = scheduleController.getSchedulesBySpecialty("");
        
        assertNotNull(schedules);
        assertTrue(schedules.isEmpty());
    }
    
    @Test
    @DisplayName("getSchedulesByDoctor retorna médico correcto")
    void testGetSchedulesByDoctor() {
        String doctor = "Carlos";
        
        List<Schedule> schedules = scheduleController.getSchedulesByDoctor(doctor);
        
        assertNotNull(schedules);
        
        for (Schedule s : schedules) {
            assertTrue(s.getDoctorName().toLowerCase().contains(doctor.toLowerCase()));
            assertTrue(s.isAvailable());
        }
    }
    
    @Test
    @DisplayName("getSchedulesByDoctor con null retorna lista vacía")
    void testGetSchedulesByDoctorNull() {
        List<Schedule> schedules = scheduleController.getSchedulesByDoctor(null);
        
        assertNotNull(schedules);
        assertTrue(schedules.isEmpty());
    }
    
    @Test
    @DisplayName("generateTimeSlots genera slots correctamente")
    void testGenerateTimeSlots() {
        Schedule schedule = database.getSchedules().get(0);
        String scheduleId = schedule.getId();
        
        List<String> slots = scheduleController.generateTimeSlots(scheduleId);
        
        assertNotNull(slots);
        assertFalse(slots.isEmpty());
        
        for (String slot : slots) {
            assertTrue(slot.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$"),
                     "Slot debe ser HH:MM: " + slot);
        }
    }
    
    @Test
    @DisplayName("generateTimeSlots con ID no existente retorna lista vacía")
    void testGenerateTimeSlotsIdNoExistente() {
        String idNoExistente = "NO_EXISTE_123";
        
        List<String> slots = scheduleController.generateTimeSlots(idNoExistente);
        
        assertNotNull(slots);
        assertTrue(slots.isEmpty());
    }
    
    @Test
    @DisplayName("getAllSchedules retorna lista completa")
    void testGetAllSchedules() {
        List<Schedule> schedules = scheduleController.getAllSchedules();
        
        assertNotNull(schedules);
        assertFalse(schedules.isEmpty());
        assertTrue(schedules.size() >= 5);
    }
    
    @Test
    @DisplayName("updateSchedule sin permisos de admin falla")
    void testUpdateScheduleNoAdmin() {
        database.setCurrentUser(new User("U2", "Paciente", "paciente@mail.com", "123456", "patient"));
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 7);
        Date fecha = cal.getTime();
        
        boolean resultado = scheduleController.updateSchedule(
            "S1", "Dr. Actualizado", "Pediatría", fecha, 
            "10:00", "13:00", 45, false);
        
        assertFalse(resultado, "No admin no debería actualizar horarios");
    }
    
    @Test
    @DisplayName("deleteSchedule sin permisos de admin falla")
    void testDeleteScheduleNoAdmin() {
        database.setCurrentUser(new User("U2", "Paciente", "paciente@mail.com", "123456", "patient"));
        
        boolean resultado = scheduleController.deleteSchedule("S1");
        
        assertFalse(resultado, "No admin no debería eliminar horarios");
    }
}