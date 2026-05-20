import java.util.*;
void main(){
    ArrayList <CourseRecord> histList = new ArrayList<>();
    histList.add(new CourseRecord("rc29", 1));
    histList.add(new CourseRecord("br98", 1));
    histList.add(new CourseRecord("dr03", 2));
    histList.add(new CourseRecord("ot32", 2));
    histList.add(new CourseRecord("sq98", 3));
    histList.add(new CourseRecord("ry00", 1));
    
    ArrayList<CourseRecord> mathList = new ArrayList<>();
    mathList.add(new CourseRecord("fr27", 2));
    mathList.add(new CourseRecord("sq98", 1));
    mathList.add(new CourseRecord("dr03", 2));
    mathList.add(new CourseRecord("dk12", 1));
    mathList.add(new CourseRecord("ot32", 1));
    mathList.add(new CourseRecord("js33", 0));
    mathList.add(new CourseRecord("ry00", 3));    

    Attendance a = new Attendance(histList, mathList);
    int c = a.moreHistoryThanMathAbsences();
    IO.println(c);

}