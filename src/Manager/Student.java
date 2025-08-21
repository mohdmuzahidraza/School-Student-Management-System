package Manager;

public class Student
{
    private String name;
    private int rollNo ;
    private String course;
    private Double marks;

    public Student(String name, int rollNo, String course, double marks){
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
        this.marks = marks;
    }

    public String toString(){
        return "Name:" +name+",Roll No:" +rollNo+",Course:"+course+",Marks:"+marks;
    }
}
