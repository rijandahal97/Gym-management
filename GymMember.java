import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;

public abstract class GymMember implements Serializable {
    private String id;
    private String name;
    private String location;
    private String phone;
    private String email;
    private String gender;
    private String dateOfBirth;
    private String membershipStartDate;
    private boolean active;
    private ArrayList<String> attendanceRecord;
    
    public GymMember(String id, String name, String location, String phone, String email, String gender, String dateOfBirth, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.membershipStartDate = membershipStartDate;
        this.active = true; // Default to active
        this.attendanceRecord = new ArrayList<>();
    }
    
    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getLocation() {
        return location;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getGender() {
        return gender;
    }
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public String getMembershipStartDate() {
        return membershipStartDate;
    }
    
    public boolean isActive() {
        return active;
    }
    
    public ArrayList<String> getAttendanceRecord() {
        return attendanceRecord;
    }
    
    public void activateMembership() {
        this.active = true;
    }
    
    public void deactivateMembership() {
        this.active = false;
    }
    
    public void markAttendance() {
        if (active) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String currentTime = sdf.format(new Date());
            attendanceRecord.add(currentTime);
        } else {
            throw new IllegalStateException("Cannot mark attendance for inactive member");
        }
    }
    
    public void resetAttendance() {
        attendanceRecord.clear();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Location: ").append(location).append("\n");
        sb.append("Phone: ").append(phone).append("\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Gender: ").append(gender).append("\n");
        sb.append("Date of Birth: ").append(dateOfBirth).append("\n");
        sb.append("Membership Start Date: ").append(membershipStartDate).append("\n");
        sb.append("Active: ").append(active ? "Yes" : "No").append("\n");
        sb.append("Attendance Record: ").append("\n");
        
        if (attendanceRecord.isEmpty()) {
            sb.append("  No attendance records yet.").append("\n");
        } else {
            for (String record : attendanceRecord) {
                sb.append("  ").append(record).append("\n");
            }
        }
        
        return sb.toString();
}
}