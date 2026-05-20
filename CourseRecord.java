public class CourseRecord {
    private String studentID;
    private int absences;

    public CourseRecord (String id, int a) {
        studentID = id;
        absences = a;
    }
    

    public String getStudentID() {
        return studentID;
    }

    public int getAbsences() {
        return absences;
    }
}