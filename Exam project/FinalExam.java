public class FinalExam extends Exam {
    private boolean needProctor;
    
    public FinalExam(String id, String courseName, String dateTime, String location, 
                     int duration, boolean needProctor) {
        super(id, courseName, dateTime, location, duration);
        this.needProctor = needProctor;
    }
    
    public boolean isNeedProctor() { return needProctor; }
    public void setNeedProctor(boolean needProctor) { this.needProctor = needProctor; }
    

    @Override
    public String getInfo() {
        return super.getInfo() + " | ФИНАЛЬНЫЙ | Проктор: " + (needProctor ? "Да" : "Нет");
    }
}
