package citasmedicas.model;

import citasmedicas.database.MongoDBDAO;

import java.util.Date;
import java.util.List;

public class Database {
    private static Database instance;
    private MongoDBDAO mongoDAO;
    
    private Database() {
        this.mongoDAO = new MongoDBDAO();
        initializeData();
    }
    
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    
    private void initializeData() {
        mongoDAO.initializeData();
    }
    
    // ========== DELEGACIÓN DE MÉTODOS ==========
    
    // Usuarios
    public List<User> getUsers() {
        return mongoDAO.getAllUsers();
    }
    
    public User getUserByEmail(String email) {
        return mongoDAO.getUserByEmail(email);
    }
    
    public User getUserById(String id) {
        return mongoDAO.getUserById(id);
    }
    
    public boolean addUser(User user) {
        return mongoDAO.addUser(user);
    }
    
    // Citas
    public List<Appointment> getAppointments() {
        return mongoDAO.getAllAppointments();
    }
    
    public Appointment getAppointmentById(String id) {
        return mongoDAO.getAppointmentById(id);
    }
    
    public List<Appointment> getAppointmentsByPatientId(String patientId) {
        return mongoDAO.getAppointmentsByPatientId(patientId);
    }
    
    public boolean addAppointment(Appointment appointment) {
        return mongoDAO.addAppointment(appointment);
    }
    
    public boolean updateAppointment(Appointment appointment) {
        return mongoDAO.updateAppointment(appointment);
    }
    
    public boolean deleteAppointment(String id) {
        return mongoDAO.deleteAppointment(id);
    }
    
    // Horarios
    public List<Schedule> getSchedules() {
        return mongoDAO.getAllSchedules();
    }
    
    public Schedule getScheduleById(String id) {
        return mongoDAO.getScheduleById(id);
    }
    
    public List<Schedule> getSchedulesByDate(Date date) {
        return mongoDAO.getSchedulesByDate(date);
    }
    
    public boolean addSchedule(Schedule schedule) {
        return mongoDAO.addSchedule(schedule);
    }
    
    public boolean updateSchedule(Schedule schedule) {
        return mongoDAO.updateSchedule(schedule);
    }
    
    public boolean deleteSchedule(String id) {
        return mongoDAO.deleteSchedule(id);
    }
    
    // Usuario actual
    public User getCurrentUser() {
        return mongoDAO.getCurrentUser();
    }
    
    public void setCurrentUser(User user) {
        mongoDAO.setCurrentUser(user);
    }
    
    public void logout() {
        mongoDAO.logout();
    }
     
    public String generateUserId() {
        return "U" + (getUsers().size() + 1);
    }
    
    public String generateAppointmentId() {
        return "A" + (getAppointments().size() + 1);
    }
    
    public String generateScheduleId() {
        return "S" + (getSchedules().size() + 1);
    }
}