package citasmedicas.database;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import citasmedicas.model.User;
import citasmedicas.model.Appointment;
import citasmedicas.model.Schedule;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MongoDBDAO {
    private final MongoDatabase database;
    private User currentUser;
    
    public MongoDBDAO() {
        this.database = MongoDBConnection.getInstance().getDatabase();
        this.currentUser = null;
    }
    
    // ========== USUARIOS ==========
    public User getUserByEmail(String email) {
        MongoCollection<Document> collection = database.getCollection("users");
        Document doc = collection.find(Filters.eq("email", email)).first();
        return doc != null ? documentToUser(doc) : null;
    }
    
    public User getUserById(String id) {
        MongoCollection<Document> collection = database.getCollection("users");
        Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
        return doc != null ? documentToUser(doc) : null;
    }
    
    public List<User> getAllUsers() {
        MongoCollection<Document> collection = database.getCollection("users");
        List<User> users = new ArrayList<>();
        for (Document doc : collection.find()) {
            users.add(documentToUser(doc));
        }
        return users;
    }
    
    public boolean addUser(User user) {
        MongoCollection<Document> collection = database.getCollection("users");
        
        // Verificar si el email ya existe
        if (getUserByEmail(user.getEmail()) != null) {
            return false;
        }
        
        Document doc = new Document()
            .append("nombre", user.getNombre())
            .append("email", user.getEmail())
            .append("password", user.getPassword())
            .append("role", user.getRole());
        
        InsertOneResult result = collection.insertOne(doc);
        user.setId(result.getInsertedId().asObjectId().getValue().toString());
        return result.wasAcknowledged();
    }
    
    public boolean updateUser(User user) {
        MongoCollection<Document> collection = database.getCollection("users");
        
        UpdateResult result = collection.updateOne(
            Filters.eq("_id", new ObjectId(user.getId())),
            Updates.combine(
                Updates.set("nombre", user.getNombre()),
                Updates.set("email", user.getEmail()),
                Updates.set("password", user.getPassword()),
                Updates.set("role", user.getRole())
            )
        );
        
        return result.getModifiedCount() > 0;
    }
    
    public boolean deleteUser(String id) {
        MongoCollection<Document> collection = database.getCollection("users");
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id))).getDeletedCount() > 0;
    }
    
    // ========== HORARIOS ==========
    public Schedule getScheduleById(String id) {
        MongoCollection<Document> collection = database.getCollection("schedules");
        Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
        return doc != null ? documentToSchedule(doc) : null;
    }
    
    public List<Schedule> getAllSchedules() {
        MongoCollection<Document> collection = database.getCollection("schedules");
        List<Schedule> schedules = new ArrayList<>();
        for (Document doc : collection.find()) {
            schedules.add(documentToSchedule(doc));
        }
        return schedules;
    }
    
    public List<Schedule> getSchedulesByDate(Date date) {
        MongoCollection<Document> collection = database.getCollection("schedules");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String dateStr = sdf.format(date);
        
        List<Schedule> schedules = new ArrayList<>();
        for (Document doc : collection.find()) {
            Schedule schedule = documentToSchedule(doc);
            if (sdf.format(schedule.getDate()).equals(dateStr) && schedule.isAvailable()) {
                schedules.add(schedule);
            }
        }
        return schedules;
    }
    
    public boolean addSchedule(Schedule schedule) {
        MongoCollection<Document> collection = database.getCollection("schedules");
        
        Document doc = new Document()
            .append("doctorName", schedule.getDoctorName())
            .append("specialty", schedule.getSpecialty())
            .append("date", schedule.getDate())
            .append("startTime", schedule.getStartTime())
            .append("endTime", schedule.getEndTime())
            .append("duration", schedule.getDuration())
            .append("available", schedule.isAvailable());
        
        InsertOneResult result = collection.insertOne(doc);
        schedule.setId(result.getInsertedId().asObjectId().getValue().toString());
        return result.wasAcknowledged();
    }
    
    public boolean updateSchedule(Schedule schedule) {
        MongoCollection<Document> collection = database.getCollection("schedules");
        
        UpdateResult result = collection.updateOne(
            Filters.eq("_id", new ObjectId(schedule.getId())),
            Updates.combine(
                Updates.set("doctorName", schedule.getDoctorName()),
                Updates.set("specialty", schedule.getSpecialty()),
                Updates.set("date", schedule.getDate()),
                Updates.set("startTime", schedule.getStartTime()),
                Updates.set("endTime", schedule.getEndTime()),
                Updates.set("duration", schedule.getDuration()),
                Updates.set("available", schedule.isAvailable())
            )
        );
        
        return result.getModifiedCount() > 0;
    }
    
    public boolean deleteSchedule(String id) {
        MongoCollection<Document> collection = database.getCollection("schedules");
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id))).getDeletedCount() > 0;
    }
    
    // ========== CITAS ==========
    public Appointment getAppointmentById(String id) {
        MongoCollection<Document> collection = database.getCollection("appointments");
        Document doc = collection.find(Filters.eq("_id", new ObjectId(id))).first();
        return doc != null ? documentToAppointment(doc) : null;
    }
    
    public List<Appointment> getAllAppointments() {
        MongoCollection<Document> collection = database.getCollection("appointments");
        List<Appointment> appointments = new ArrayList<>();
        for (Document doc : collection.find()) {
            appointments.add(documentToAppointment(doc));
        }
        return appointments;
    }
    
    public List<Appointment> getAppointmentsByPatientId(String patientId) {
        MongoCollection<Document> collection = database.getCollection("appointments");
        List<Appointment> appointments = new ArrayList<>();
        for (Document doc : collection.find(Filters.eq("patientId", patientId))) {
            appointments.add(documentToAppointment(doc));
        }
        return appointments;
    }
    
    public boolean addAppointment(Appointment appointment) {
        MongoCollection<Document> collection = database.getCollection("appointments");
        
        Document doc = new Document()
            .append("patientId", appointment.getPatientId())
            .append("patientName", appointment.getPatientName())
            .append("doctorName", appointment.getDoctorName())
            .append("specialty", appointment.getSpecialty())
            .append("date", appointment.getDate())
            .append("time", appointment.getTime())
            .append("status", appointment.getStatus())
            .append("reason", appointment.getReason());
        
        InsertOneResult result = collection.insertOne(doc);
        appointment.setId(result.getInsertedId().asObjectId().getValue().toString());
        return result.wasAcknowledged();
    }
    
    public boolean updateAppointment(Appointment appointment) {
        MongoCollection<Document> collection = database.getCollection("appointments");
        
        UpdateResult result = collection.updateOne(
            Filters.eq("_id", new ObjectId(appointment.getId())),
            Updates.combine(
                Updates.set("patientId", appointment.getPatientId()),
                Updates.set("patientName", appointment.getPatientName()),
                Updates.set("doctorName", appointment.getDoctorName()),
                Updates.set("specialty", appointment.getSpecialty()),
                Updates.set("date", appointment.getDate()),
                Updates.set("time", appointment.getTime()),
                Updates.set("status", appointment.getStatus()),
                Updates.set("reason", appointment.getReason())
            )
        );
        
        return result.getModifiedCount() > 0;
    }
    
    public boolean deleteAppointment(String id) {
        MongoCollection<Document> collection = database.getCollection("appointments");
        return collection.deleteOne(Filters.eq("_id", new ObjectId(id))).getDeletedCount() > 0;
    }
    
    // ========== CONVERSIONES ==========
    private User documentToUser(Document doc) {
        User user = new User();
        user.setId(doc.getObjectId("_id").toString());
        user.setNombre(doc.getString("nombre"));
        user.setEmail(doc.getString("email"));
        user.setPassword(doc.getString("password"));
        user.setRole(doc.getString("role"));
        return user;
    }
    
    private Schedule documentToSchedule(Document doc) {
        Schedule schedule = new Schedule();
        schedule.setId(doc.getObjectId("_id").toString());
        schedule.setDoctorName(doc.getString("doctorName"));
        schedule.setSpecialty(doc.getString("specialty"));
        schedule.setDate(doc.getDate("date"));
        schedule.setStartTime(doc.getString("startTime"));
        schedule.setEndTime(doc.getString("endTime"));
        schedule.setDuration(doc.getInteger("duration"));
        schedule.setAvailable(doc.getBoolean("available"));
        return schedule;
    }
    
    private Appointment documentToAppointment(Document doc) {
        Appointment appointment = new Appointment();
        appointment.setId(doc.getObjectId("_id").toString());
        appointment.setPatientId(doc.getString("patientId"));
        appointment.setPatientName(doc.getString("patientName"));
        appointment.setDoctorName(doc.getString("doctorName"));
        appointment.setSpecialty(doc.getString("specialty"));
        appointment.setDate(doc.getDate("date"));
        appointment.setTime(doc.getString("time"));
        appointment.setStatus(doc.getString("status"));
        appointment.setReason(doc.getString("reason"));
        return appointment;
    }
    
    // ========== USUARIO ACTUAL ==========
    public User getCurrentUser() {
        return currentUser;
    }
    
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }
    
    public void logout() {
        this.currentUser = null;
    }
    
    // ========== MÉTODOS DE INICIALIZACIÓN ==========
    public void initializeData() {
        // Verificar si ya hay datos
        if (database.getCollection("users").countDocuments() == 0) {
            initializeDefaultData();
        }
    }
    
    private void initializeDefaultData() {
        try {
            // Usuarios de prueba
            User admin = new User();
            admin.setNombre("Administrador");
            admin.setEmail("admin@mail.com");
            admin.setPassword("admin123");
            admin.setRole("admin");
            addUser(admin);
            
            User patient1 = new User();
            patient1.setNombre("Juan Pérez");
            patient1.setEmail("paciente@mail.com");
            patient1.setPassword("123456");
            patient1.setRole("patient");
            addUser(patient1);
            
            User patient2 = new User();
            patient2.setNombre("María González");
            patient2.setEmail("maria@mail.com");
            patient2.setPassword("123456");
            patient2.setRole("patient");
            addUser(patient2);
            
            // Fechas para horarios
            Date hoy = new Date();
            Date manana = new Date(hoy.getTime() + (1000 * 60 * 60 * 24));
            Date pasado = new Date(hoy.getTime() + (1000 * 60 * 60 * 48));
            
            // Horarios de ejemplo
            Schedule schedule1 = new Schedule();
            schedule1.setDoctorName("Dr. Carlos López");
            schedule1.setSpecialty("Medicina General");
            schedule1.setDate(hoy);
            schedule1.setStartTime("08:00");
            schedule1.setEndTime("12:00");
            schedule1.setDuration(30);
            schedule1.setAvailable(true);
            addSchedule(schedule1);
            
            Schedule schedule2 = new Schedule();
            schedule2.setDoctorName("Dra. Ana Martínez");
            schedule2.setSpecialty("Pediatría");
            schedule2.setDate(hoy);
            schedule2.setStartTime("14:00");
            schedule2.setEndTime("18:00");
            schedule2.setDuration(45);
            schedule2.setAvailable(true);
            addSchedule(schedule2);
            
            // Citas de ejemplo
            Appointment appointment1 = new Appointment();
            appointment1.setPatientId(patient1.getId());
            appointment1.setPatientName("Juan Pérez");
            appointment1.setDoctorName("Dr. Carlos López");
            appointment1.setSpecialty("Medicina General");
            appointment1.setDate(hoy);
            appointment1.setTime("09:30");
            appointment1.setStatus("confirmado");
            appointment1.setReason("Control rutinario");
            addAppointment(appointment1);
            
            System.out.println("Datos inicializados exitosamente en MongoDB");
            
        } catch (Exception e) {
            System.err.println("Error al inicializar datos: " + e.getMessage());
        }
    }
}