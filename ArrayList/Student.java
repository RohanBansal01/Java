

public class Student {
    private int rollno;
    private String name;
    private double marks;

    
    public Student() {}

    
    public Student(int rollno, String name, double marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getRoll() {
        return rollno;
    }

    public void setRoll(int rollno) {
        this.rollno = rollno;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    
    @Override
    public String toString() {
        return "Student{" +  "rollno=" + rollno + ", name='" + name + '\'' + ", marks=" + marks + 
               '}';
    }

    
    public static void main(String[] args) {

    }
}
