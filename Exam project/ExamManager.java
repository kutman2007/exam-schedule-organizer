import java.io.*;
import java.util.*;

public class ExamManager {
    private ArrayList<Exam> exams;
    private String fileName = "exams.txt";
    
    public ExamManager() {
        exams = new ArrayList<>();
        loadFromFile();
    }
    
    // CREATE
    public void addExam(Exam exam) {
        for (Exam e : exams) {
            if (e.getId().equals(exam.getId())) {
                System.out.println("Error: Exam with this ID already exists!");
                return;
            }
        }
        exams.add(exam);
        saveToFile();
        System.out.println("Exam successfully added!");
    }
    
    // READ - show all
    public void showAllExams() {
        if (exams.isEmpty()) {
            System.out.println("No exams found!");
            return;
        }
        System.out.println("\n========== ALL EXAMS ==========");
        for (int i = 0; i < exams.size(); i++) {
            System.out.println((i+1) + ". " + exams.get(i).getInfo());
        }
        System.out.println("================================\n");
    }
    
    // READ - find by ID
    public Exam findById(String id) {
        for (Exam exam : exams) {
            if (exam.getId().equalsIgnoreCase(id)) {
                return exam;
            }
        }
        return null;
    }
    
    // UPDATE
    public void updateExam(String id, String newCourse, String newDateTime, 
                           String newLocation, Integer newDuration) {
        Exam exam = findById(id);
        if (exam == null) {
            System.out.println("Exam not found!");
            return;
        }
        
        if (newCourse != null && !newCourse.isEmpty())
            exam.setCourseName(newCourse);
        if (newDateTime != null && !newDateTime.isEmpty())
            exam.setDateTime(newDateTime);
        if (newLocation != null && !newLocation.isEmpty())
            exam.setLocation(newLocation);
        if (newDuration != null && newDuration > 0)
            exam.setDuration(newDuration);
            
        saveToFile();
        System.out.println("Exam updated!");
    }
    
    // DELETE
    public void deleteExam(String id) {
        Exam exam = findById(id);
        if (exam == null) {
            System.out.println("Exam not found!");
            return;
        }
        exams.remove(exam);
        saveToFile();
        System.out.println("Exam deleted!");
    }
    
    // Search by course name

    public void searchByCourse(String courseName) {
        boolean found = false;
        System.out.println("========== SEARCH RESULTS ==========");
        for (Exam exam : exams) {
            if (exam.getCourseName().toLowerCase().contains(courseName.toLowerCase())) {
                System.out.println(exam.getInfo());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No exams found for course: " + courseName);
        }
        System.out.println("======================================\n");
    }
    
    // ========== NEW: SIMPLE TEXT SAVE ==========
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Exam exam : exams) {
             
                if (exam instanceof FinalExam) {
                    FinalExam fe = (FinalExam) exam;
                    writer.println("FINAL|" + 
                        fe.getId() + "|" +
                        fe.getCourseName() + "|" +
                        fe.getDateTime() + "|" +
                        fe.getLocation() + "|" +
                        fe.getDuration() + "|" +
                        fe.isNeedProctor());
                } else {
                    writer.println("REGULAR|" +
                        exam.getId() + "|" +
                        exam.getCourseName() + "|" +
                        exam.getDateTime() + "|" +
                        exam.getLocation() + "|" +
                        exam.getDuration());
                }
            }
            System.out.println("Data saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    // ========== NEW: SIMPLE TEXT LOAD ==========
    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("No existing data file. Starting fresh.");
            return;
        }
        
        exams.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                
                if (parts[0].equals("REGULAR") && parts.length >= 6) {
                    Exam exam = new Exam(parts[1], parts[2], parts[3], parts[4], 
                                        Integer.parseInt(parts[5]));
                    exams.add(exam);
                }
                else if (parts[0].equals("FINAL") && parts.length >= 7) {
                    FinalExam exam = new FinalExam(parts[1], parts[2], parts[3], parts[4], 
                                                   Integer.parseInt(parts[5]), 
                                                   Boolean.parseBoolean(parts[6]));
                    exams.add(exam);
                }
            }
            System.out.println("Loaded " + exams.size() + " exams from file");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    public ArrayList<Exam> getAllExams() {
        return exams;
    }
    
    public void importFromList(ArrayList<Exam> newExams) {
        for (Exam exam : newExams) {
            if (findById(exam.getId()) == null) {
                exams.add(exam);
            }
        }
        saveToFile();
        System.out.println("Imported " + newExams.size() + " exams");
    }
}