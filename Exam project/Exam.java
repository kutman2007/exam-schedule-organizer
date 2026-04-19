import java.io.Serializable;


public class Exam implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String courseName;
    private String dateTime;
    private String location;
    private int duration;
    

    public Exam(String id, String courseName, String dateTime, String location, int duration) {
        this.id = id;
        this.courseName = courseName;
        this.dateTime = dateTime;
        this.location = location;
        this.duration = duration;
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public String getDateTime() { return dateTime; }
    public void setDateTime(String dateTime) { this.dateTime = dateTime; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    

    public String getInfo() {
        return "ID: " + id + " | Курс: " + courseName + " | Дата/время: " + dateTime + 
               " | Место: " + location + " | Длит: " + duration + " мин";
    }
    
    @Override
    public String toString() {
        return getInfo();
    }
}