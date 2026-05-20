
import java.util.*;

public class Attendance {
    private ArrayList<CourseRecord> historyList;
    private ArrayList<CourseRecord> mathList;

    public Attendance (ArrayList<CourseRecord> hl, ArrayList<CourseRecord> ml) {
        historyList = hl;
        mathList = ml;
    }

    public int moreHistoryThanMathAbsences () {
        int count = 0; 

        for (CourseRecord histStudent : historyList) {
            for (CourseRecord mathStudent : mathList) {
                if (histStudent.getStudentID().equals (mathStudent.getStudentID())) {
                    if (histStudent.getAbsences() > mathStudent.getAbsences()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}