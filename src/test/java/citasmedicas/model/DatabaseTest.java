package citasmedicas.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;

import java.lang.reflect.Field;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseTest {
    
    private Database database;
    
    @BeforeEach
    void setUp() throws Exception {
        resetDatabaseSingleton();
        database = Database.getInstance();
        database.logout();
    }
    
    private void resetDatabaseSingleton() throws Exception {
        Field instanceField = Database.class.getDeclaredField("instance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
    }
    
    @Test
    @DisplayName("Database es singleton - misma instancia")
    void testSingleton() {
        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();
        
        assertSame(db1, db2, "Debería retornar la misma instancia");
        assertNotNull(db1, "La instancia no debería ser null");
    }
    
    @Test
    @DisplayName("Inicialización de datos de prueba")
    void testInicializacionDatos() {
        List<User> usuarios = database.getUsers();
        List<Appointment> citas = database.getAppointments();
        List<Schedule> horarios = database.getSchedules();
        
        assertNotNull(usuarios, "La lista de usuarios no debería ser null");
        assertFalse(usuarios.isEmpty(), "Debería haber usuarios iniciales");
        
        assertNotNull(citas, "La lista de citas no debería ser null");
        assertFalse(citas.isEmpty(), "Debería haber citas iniciales");
        
        assertNotNull(horarios, "La lista de horarios no debería ser null");
        assertFalse(horarios.isEmpty(), "Debería haber horarios iniciales");
        
        User admin = database.getUserByEmail("admin@mail.com");
        assertNotNull(admin, "Debería existir el usuario admin");
        assertEquals("admin", admin.getRole(), "El rol debería ser admin");
        
        User paciente = database.getUserByEmail("paciente@mail.com");
        assertNotNull(paciente, "Debería existir el usuario paciente");
        assertEquals("patient", paciente.getRole(), "El rol debería ser patient");
    }
    
    @Test
    @DisplayName("Obtener usuario por email existente")
    void testGetUserByEmailExistente() {
        String emailExistente = "paciente@mail.com";
        
        User usuario = database.getUserByEmail(emailExistente);
        
        assertNotNull(usuario, "Debería encontrar el usuario");
        assertEquals(emailExistente, usuario.getEmail(), "El email debería coincidir");
        assertEquals("Juan Pérez", usuario.getNombre(), "El nombre debería coincidir");
    }
    
    @Test
    @DisplayName("getSchedulesByDate con fecha null retorna lista vacía")
    void testGetSchedulesByDateNull() {
        List<Schedule> result = database.getSchedulesByDate(null);
        
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
    
    @Test
    @DisplayName("getUserByEmail case insensitive")
    void testGetUserByEmailCaseInsensitive() {
        String email = "PACIENTE@MAIL.COM";
        
        User user = database.getUserByEmail(email);
        
        assertNotNull(user);
        assertEquals("paciente@mail.com", user.getEmail().toLowerCase());
    }
    
    @Test
    @DisplayName("getUserByEmail con email null")
    void testGetUserByEmailNull() {
        User user = database.getUserByEmail(null);
        assertNull(user);
    }
    
    @Test
    @DisplayName("getUserByEmail con email vacío")
    void testGetUserByEmailEmpty() {
        User user = database.getUserByEmail("");
        assertNull(user);
    }
    
    @Test
    @DisplayName("Obtener usuario por email no existente")
    void testGetUserByEmailNoExistente() {
        String emailNoExistente = "noexiste@mail.com";
        
        User usuario = database.getUserByEmail(emailNoExistente);
        
        assertNull(usuario, "No debería encontrar usuario con email no existente");
    }
    
    @Test
    @DisplayName("Obtener usuario por ID existente")
    void testGetUserByIdExistente() {
        String idExistente = "U1";
        
        User usuario = database.getUserById(idExistente);
        
        assertNotNull(usuario, "Debería encontrar el usuario por ID");
        assertEquals(idExistente, usuario.getId(), "El ID debería coincidir");
        assertEquals("Administrador", usuario.getNombre(), "El nombre debería coincidir");
    }
    
    @Test
    @DisplayName("getScheduleById con ID no existente retorna null")
    void testGetScheduleByIdNoExistente() {
        String idNoExistente = "NO_EXISTE_123";
        
        Schedule result = database.getScheduleById(idNoExistente);
        
        assertNull(result);
    }
    
    @Test
    @DisplayName("getScheduleById con ID null")
    void testGetScheduleByIdNull() {
        Schedule result = database.getScheduleById(null);
        assertNull(result);
    }
    
    @Test
    @DisplayName("Obtener usuario por ID no existente")
    void testGetUserByIdNoExistente() {
        String idNoExistente = "ID_NO_EXISTE";
        
        User usuario = database.getUserById(idNoExistente);
        
        assertNull(usuario, "No debería encontrar usuario con ID no existente");
    }
    
    @Test
    @DisplayName("Agregar nuevo usuario exitosamente")
    void testAddUserExitoso() {
        User nuevoUsuario = new User("U999", "Nuevo Usuario", "nuevo@mail.com", 
                                    "password123", "patient");
        
        assertNull(database.getUserByEmail("nuevo@mail.com"), 
                  "El usuario no debería existir antes de agregarlo");
        
        boolean resultado = database.addUser(nuevoUsuario);
        
        assertTrue(resultado, "Debería agregar el usuario exitosamente");
        
        User usuarioAgregado = database.getUserByEmail("nuevo@mail.com");
        assertNotNull(usuarioAgregado, "El usuario debería estar en la base de datos");
        assertEquals("Nuevo Usuario", usuarioAgregado.getNombre(), "El nombre debería coincidir");
    }
    
    @Test
    @DisplayName("Agregar usuario con email duplicado")
    void testAddUserEmailDuplicado() {
        User usuarioDuplicado = new User("U999", "Otro Nombre", "paciente@mail.com", 
                                        "otrapass", "patient");
        
        boolean resultado = database.addUser(usuarioDuplicado);
        
        assertFalse(resultado, "No debería agregar usuario con email duplicado");
        
        User usuarioOriginal = database.getUserByEmail("paciente@mail.com");
        assertEquals("Juan Pérez", usuarioOriginal.getNombre(), 
                    "El usuario original no debería cambiar");
    }
    
    @Test
    @DisplayName("addUser con usuario null")
    void testAddUserNull() {
        assertFalse(database.addUser(null));
    }
    
    @Test
    @DisplayName("Obtener cita por ID existente")
    void testGetAppointmentByIdExistente() {
        String idExistente = "A1";
        
        Appointment cita = database.getAppointmentById(idExistente);
        
        assertNotNull(cita, "Debería encontrar la cita por ID");
        assertEquals(idExistente, cita.getId(), "El ID debería coincidir");
        assertEquals("Juan Pérez", cita.getPatientName(), "El nombre del paciente debería coincidir");
    }
    
    @Test
    @DisplayName("Obtener citas por ID de paciente")
    void testGetAppointmentsByPatientId() {
        String patientId = "U2";
        
        List<Appointment> citas = database.getAppointmentsByPatientId(patientId);
        
        assertNotNull(citas, "La lista no debería ser null");
        assertFalse(citas.isEmpty(), "Debería tener citas para este paciente");
        
        for (Appointment cita : citas) {
            assertEquals(patientId, cita.getPatientId(), 
                        "Todas las citas deberían ser del paciente " + patientId);
        }
    }
    
    @Test
    @DisplayName("getAppointmentsByPatientId con ID null")
    void testGetAppointmentsByPatientIdNull() {
        List<Appointment> result = database.getAppointmentsByPatientId(null);
        
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
    
    @Test
    @DisplayName("getAppointmentsByPatientId con ID vacío")
    void testGetAppointmentsByPatientIdEmpty() {
        List<Appointment> result = database.getAppointmentsByPatientId("");
        
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
    
    @Test
    @DisplayName("Agregar nueva cita exitosamente")
    void testAddAppointment() {
        Appointment nuevaCita = new Appointment("A999", "U2", "Juan Pérez", 
                                               "Dr. Test", "Test", new Date(), 
                                               "10:00", "confirmado", "Prueba");
        
        assertNull(database.getAppointmentById("A999"), 
                  "La cita no debería existir antes de agregarla");
        
        boolean resultado = database.addAppointment(nuevaCita);
        
        assertTrue(resultado, "Debería agregar la cita exitosamente");
        
        Appointment citaAgregada = database.getAppointmentById("A999");
        assertNotNull(citaAgregada, "La cita debería estar en la base de datos");
        assertEquals("Prueba", citaAgregada.getReason(), "El motivo debería coincidir");
        assertEquals("U2", citaAgregada.getPatientId(), "El ID de paciente debería coincidir");
    }
    
    @Test
    @DisplayName("Actualizar cita existente")
    void testUpdateAppointment() {
        Appointment cita = database.getAppointmentById("A1");
        assertNotNull(cita, "Debería existir la cita A1");
        
        String estadoOriginal = cita.getStatus();
        String motivoOriginal = cita.getReason();
        
        cita.setStatus("completado");
        cita.setReason("Motivo actualizado");
        
        boolean resultado = database.updateAppointment(cita);
        
        assertTrue(resultado, "Debería actualizar la cita exitosamente");
        
        Appointment citaActualizada = database.getAppointmentById("A1");
        assertEquals("completado", citaActualizada.getStatus(), "El estado debería actualizarse");
        assertEquals("Motivo actualizado", citaActualizada.getReason(), "El motivo debería actualizarse");
        
        assertEquals("Juan Pérez", citaActualizada.getPatientName(), 
                    "El nombre del paciente no debería cambiar");
        assertEquals("Dr. Carlos López", citaActualizada.getDoctorName(), 
                    "El nombre del doctor no debería cambiar");
    }
    
    @Test
    @DisplayName("updateAppointment con cita null")
    void testUpdateAppointmentNull() {
        assertFalse(database.updateAppointment(null));
    }
    
    @Test
    @DisplayName("updateSchedule con schedule null")
    void testUpdateScheduleNull() {
        assertFalse(database.updateSchedule(null));
    }
    
    @Test
    @DisplayName("Actualizar cita no existente")
    void testUpdateAppointmentNoExistente() {
        Appointment citaNoExistente = new Appointment("NO_EXISTE", "U1", "Test", 
                                                     "Dr. Test", "Test", new Date(), 
                                                     "10:00", "confirmado", "Test");
        
        boolean resultado = database.updateAppointment(citaNoExistente);
        
        assertFalse(resultado, "No debería actualizar cita no existente");
    }
    
    @Test
    @DisplayName("Eliminar cita existente")
    void testDeleteAppointment() {
        String idCita = "A1";
        
        assertNotNull(database.getAppointmentById(idCita), 
                    "La cita debería existir antes de eliminar");
        
        int citasAntes = database.getAppointments().size();
        
        boolean resultado = database.deleteAppointment(idCita);
        
        assertTrue(resultado, "Debería eliminar la cita exitosamente");
        assertNull(database.getAppointmentById(idCita), 
                  "La cita no debería existir después de eliminar");
        
        int citasDespues = database.getAppointments().size();
        assertEquals(citasAntes - 1, citasDespues, 
                    "Debería haber una cita menos");
    }
    
    @Test
    @DisplayName("deleteAppointment con null o vacío")
    void testDeleteAppointmentInvalid() {
        assertFalse(database.deleteAppointment(null));
        assertFalse(database.deleteAppointment(""));
    }
    
    @Test
    @DisplayName("deleteSchedule con ID null")
    void testDeleteScheduleNull() {
        assertFalse(database.deleteSchedule(null));
    }
    
    @Test
    @DisplayName("Eliminar cita no existente")
    void testDeleteAppointmentNoExistente() {
        String idNoExistente = "NO_EXISTE";
        
        assertNull(database.getAppointmentById(idNoExistente), 
                  "La cita no debería existir antes");
        
        int citasAntes = database.getAppointments().size();
        
        boolean resultado = database.deleteAppointment(idNoExistente);
        
        assertFalse(resultado, "No debería eliminar cita no existente");
        
        int citasDespues = database.getAppointments().size();
        assertEquals(citasAntes, citasDespues, 
                    "No debería cambiar el número de citas");
    }
    
    @Test
    @DisplayName("Obtener horario por ID existente")
    void testGetScheduleByIdExistente() {
        String idExistente = "S1";
        
        Schedule horario = database.getScheduleById(idExistente);
        
        assertNotNull(horario, "Debería encontrar el horario por ID");
        assertEquals(idExistente, horario.getId(), "El ID debería coincidir");
        assertEquals("Dr. Carlos López", horario.getDoctorName(), "El nombre del doctor debería coincidir");
        assertTrue(horario.isAvailable(), "El horario debería estar disponible");
    }
    
    @Test
    @DisplayName("Obtener horarios por fecha")
    void testGetSchedulesByDate() {
        Schedule primerHorario = database.getSchedules().get(0);
        Date fecha = primerHorario.getDate();
        
        int totalHorarios = database.getSchedules().size();
        
        List<Schedule> horarios = database.getSchedulesByDate(fecha);
        
        assertNotNull(horarios, "La lista no debería ser null");
        assertFalse(horarios.isEmpty(), "Debería haber horarios para esta fecha");
        
        for (Schedule horario : horarios) {
            assertEquals(fecha, horario.getDate(), 
                        "Todos los horarios deberían ser de la misma fecha");
            assertTrue(horario.isAvailable(), 
                      "Todos los horarios deberían estar disponibles");
        }
        
        assertTrue(horarios.size() <= totalHorarios, 
                  "Debería haber menos o igual horarios que el total");
    }
    
    @Test
    @DisplayName("Agregar nuevo horario")
    void testAddSchedule() {
        Schedule nuevoHorario = new Schedule("S999", "Dr. Test", "Test", 
                                            new Date(), "08:00", "12:00", 
                                            30, true);
        
        assertNull(database.getScheduleById("S999"), 
                  "El horario no debería existir antes de agregarlo");
        
        int horariosAntes = database.getSchedules().size();
        
        boolean resultado = database.addSchedule(nuevoHorario);
        
        assertTrue(resultado, "Debería agregar el horario exitosamente");
        
        Schedule horarioAgregado = database.getScheduleById("S999");
        assertNotNull(horarioAgregado, "El horario debería estar en la base de datos");
        assertEquals("Dr. Test", horarioAgregado.getDoctorName(), "El nombre del doctor debería coincidir");
        
        int horariosDespues = database.getSchedules().size();
        assertEquals(horariosAntes + 1, horariosDespues, 
                    "Debería haber un horario más");
    }
    
    @Test
    @DisplayName("addSchedule con schedule null")
    void testAddScheduleNull() {
        assertFalse(database.addSchedule(null));
    }
    
    @Test
    @DisplayName("Actualizar horario existente")
    void testUpdateSchedule() {
        Schedule horario = database.getScheduleById("S1");
        assertNotNull(horario, "Debería existir el horario S1");
        
        String doctorOriginal = horario.getDoctorName();
        boolean disponibleOriginal = horario.isAvailable();
        
        horario.setDoctorName("Dr. Actualizado");
        horario.setAvailable(false);
        
        boolean resultado = database.updateSchedule(horario);
        
        assertTrue(resultado, "Debería actualizar el horario exitosamente");
        
        Schedule horarioActualizado = database.getScheduleById("S1");
        assertEquals("Dr. Actualizado", horarioActualizado.getDoctorName(), 
                      "El nombre del doctor debería actualizarse");
        assertFalse(horarioActualizado.isAvailable(), "El horario no debería estar disponible");
        
        assertEquals("Medicina General", horarioActualizado.getSpecialty(), 
                    "La especialidad no debería cambiar");
        assertEquals("08:00", horarioActualizado.getStartTime(), 
                    "La hora de inicio no debería cambiar");
    }
    
    @Test
    @DisplayName("Gestión de usuario actual")
    void testCurrentUser() {
        assertNull(database.getCurrentUser(), 
                  "Inicialmente no debería haber usuario actual");
        
        User usuario = new User("U999", "Test", "test@mail.com", "pass", "patient");
        database.setCurrentUser(usuario);
        
        assertNotNull(database.getCurrentUser(), 
                     "Debería haber usuario actual");
        assertEquals("test@mail.com", database.getCurrentUser().getEmail(), 
                    "El email debería coincidir");
        
        database.logout();
        assertNull(database.getCurrentUser(), 
                  "No debería haber usuario actual después del logout");
    }
    
    @Test
    @DisplayName("Generar IDs únicos")
    void testGenerateIds() {
        String userId = database.generateUserId();
        String appointmentId = database.generateAppointmentId();
        String scheduleId = database.generateScheduleId();
        
        assertNotNull(userId, "El ID de usuario no debería ser null");
        assertTrue(userId.startsWith("U"), "El ID de usuario debería empezar con 'U'");
        
        assertNotNull(appointmentId, "El ID de cita no debería ser null");
        assertTrue(appointmentId.startsWith("A"), "El ID de cita debería empezar con 'A'");
        
        assertNotNull(scheduleId, "El ID de horario no debería ser null");
        assertTrue(scheduleId.startsWith("S"), "El ID de horario debería empezar con 'S'");
        
        int userNumber = Integer.parseInt(userId.substring(1));
        int appointmentNumber = Integer.parseInt(appointmentId.substring(1));
        int scheduleNumber = Integer.parseInt(scheduleId.substring(1));
        
        assertTrue(userNumber > 0, "El número de usuario debería ser positivo");
        assertTrue(appointmentNumber > 0, "El número de cita debería ser positivo");
        assertTrue(scheduleNumber > 0, "El número de horario debería ser positivo");
    }
    
    @Test
    @DisplayName("Métodos get retornan copias nuevas")
    void testGetMethodsReturnNewCopies() {
        List<User> users1 = database.getUsers();
        List<Appointment> appointments1 = database.getAppointments();
        List<Schedule> schedules1 = database.getSchedules();
        
        int originalUsers = users1.size();
        int originalAppointments = appointments1.size();
        int originalSchedules = schedules1.size();
        
        users1.add(new User("TEST", "Test", "test@test.com", "pass", "patient"));
        appointments1.add(new Appointment());
        schedules1.add(new Schedule());
        
        List<User> users2 = database.getUsers();
        List<Appointment> appointments2 = database.getAppointments();
        List<Schedule> schedules2 = database.getSchedules();
        
        assertEquals(originalUsers, users2.size());
        assertEquals(originalAppointments, appointments2.size());
        assertEquals(originalSchedules, schedules2.size());
    }
    
    @Test
    @DisplayName("initializeData no lanza excepciones")
    void testInitializeData() {
        assertDoesNotThrow(() -> {
            resetDatabaseSingleton();
            Database db = Database.getInstance();
            assertNotNull(db.getUsers());
            assertNotNull(db.getAppointments());
            assertNotNull(db.getSchedules());
        });
    }
}