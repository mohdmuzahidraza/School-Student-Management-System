package Manager;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    public void addStudent(Student s){
        students.add(s);
    }
    public void viewAllStudents(){
        if(students.isEmpty()){
            System.out.println("No students to show");
            return;
        }
        for(Student s:students){
            System.out.println(s);
        }
    }
}
