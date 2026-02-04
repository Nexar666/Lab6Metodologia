package citasmedicas.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    
    @Test
    @DisplayName("Crear usuario con constructor vacío")
    void testConstructorVacio() {
        // Arrange & Act
        User user = new User();
        
        // Assert
        assertNotNull(user, "El usuario no debería ser null");
        assertNull(user.getId(), "El ID debería ser null inicialmente");
        assertNull(user.getNombre(), "El nombre debería ser null inicialmente");
        assertNull(user.getEmail(), "El email debería ser null inicialmente");
        assertNull(user.getPassword(), "La contraseña debería ser null inicialmente");
        assertNull(user.getRole(), "El rol debería ser null inicialmente");
    }
    
    @Test
    @DisplayName("Crear usuario con constructor completo")
    void testConstructorCompleto() {
        // Arrange
        String id = "U001";
        String nombre = "Juan Pérez";
        String email = "juan@mail.com";
        String password = "123456";
        String role = "patient";
        
        // Act
        User user = new User(id, nombre, email, password, role);
        
        // Assert
        assertEquals(id, user.getId(), "El ID debería coincidir");
        assertEquals(nombre, user.getNombre(), "El nombre debería coincidir");
        assertEquals(email, user.getEmail(), "El email debería coincidir");
        assertEquals(password, user.getPassword(), "La contraseña debería coincidir");
        assertEquals(role, user.getRole(), "El rol debería coincidir");
    }
    
    @Test
    @DisplayName("Getters y Setters funcionan correctamente")
    void testGettersYSetters() {
        // Arrange
        User user = new User();
        
        // Act
        user.setId("U002");
        user.setNombre("María González");
        user.setEmail("maria@mail.com");
        user.setPassword("654321");
        user.setRole("admin");
        
        // Assert
        assertEquals("U002", user.getId(), "El ID debería actualizarse");
        assertEquals("María González", user.getNombre(), "El nombre debería actualizarse");
        assertEquals("maria@mail.com", user.getEmail(), "El email debería actualizarse");
        assertEquals("654321", user.getPassword(), "La contraseña debería actualizarse");
        assertEquals("admin", user.getRole(), "El rol debería actualizarse");
    }
    
    @Test
    @DisplayName("Método toString devuelve representación correcta")
    void testToString() {
        // Arrange
        User user = new User("U003", "Carlos López", "carlos@mail.com", "password123", "patient");
        
        // Act
        String resultado = user.toString();
        
        // Assert
        assertNotNull(resultado, "toString no debería devolver null");
        assertTrue(resultado.contains("U003"), "Debería contener el ID");
        assertTrue(resultado.contains("Carlos López"), "Debería contener el nombre");
        assertTrue(resultado.contains("carlos@mail.com"), "Debería contener el email");
        assertTrue(resultado.contains("patient"), "Debería contener el rol");
    }
    
    @Test
    @DisplayName("Comparar dos usuarios iguales")
    void testUsuariosIguales() {
        // Arrange
        User user1 = new User("U001", "Juan", "juan@mail.com", "123", "patient");
        User user2 = new User("U001", "Juan", "juan@mail.com", "123", "patient");
        
        // Act & Assert
        assertEquals(user1.getId(), user2.getId(), "Los IDs deberían ser iguales");
        assertEquals(user1.getNombre(), user2.getNombre(), "Los nombres deberían ser iguales");
        assertEquals(user1.getEmail(), user2.getEmail(), "Los emails deberían ser iguales");
        assertEquals(user1.getRole(), user2.getRole(), "Los roles deberían ser iguales");
    }
    
    @Test
    @DisplayName("Comparar dos usuarios diferentes")
    void testUsuariosDiferentes() {
        // Arrange
        User user1 = new User("U001", "Juan", "juan@mail.com", "123", "patient");
        User user2 = new User("U002", "María", "maria@mail.com", "456", "admin");
        
        // Act & Assert
        assertNotEquals(user1.getId(), user2.getId(), "Los IDs deberían ser diferentes");
        assertNotEquals(user1.getNombre(), user2.getNombre(), "Los nombres deberían ser diferentes");
        assertNotEquals(user1.getEmail(), user2.getEmail(), "Los emails deberían ser diferentes");
        assertNotEquals(user1.getRole(), user2.getRole(), "Los roles deberían ser diferentes");
    }
    
    @Test
    @DisplayName("Usuario admin tiene rol correcto")
    void testUsuarioAdmin() {
        // Arrange
        User admin = new User("ADM001", "Administrador", "admin@mail.com", "admin123", "admin");
        
        // Act & Assert
        assertEquals("admin", admin.getRole(), "El rol debería ser 'admin'");
    }
    
    @Test
    @DisplayName("Usuario paciente tiene rol correcto")
    void testUsuarioPaciente() {
        // Arrange
        User paciente = new User("PAC001", "Paciente", "paciente@mail.com", "123456", "patient");
        
        // Act & Assert
        assertEquals("patient", paciente.getRole(), "El rol debería ser 'patient'");
    }
    
    @Test
    @DisplayName("Actualizar datos de usuario")
    void testActualizarUsuario() {
        // Arrange
        User user = new User("U001", "Nombre Viejo", "viejo@mail.com", "oldpass", "patient");
        
        // Act - Actualizar todos los campos
        user.setNombre("Nombre Nuevo");
        user.setEmail("nuevo@mail.com");
        user.setPassword("newpass");
        user.setRole("admin");
        
        // Assert
        assertEquals("Nombre Nuevo", user.getNombre(), "El nombre debería actualizarse");
        assertEquals("nuevo@mail.com", user.getEmail(), "El email debería actualizarse");
        assertEquals("newpass", user.getPassword(), "La contraseña debería actualizarse");
        assertEquals("admin", user.getRole(), "El rol debería actualizarse");
    }
}