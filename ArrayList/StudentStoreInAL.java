import java.util.ArrayList;

public class StudentStoreInAL {
    ArrayList<Student> a1; 

    public StudentStoreInAL() { 
        a1 = new ArrayList<>();

        
        a1.add(new Student(1, "Rohan", 100));
        a1.add(new Student(2, "Aditya", 24));
        a1.add(new Student(3, "Rahul", 89));
        a1.add(new Student(4, "Roshan", 45));
        a1.add(new Student(5, "Ram", 98));
        a1.add(new Student(6, "Pawan", 93));
        a1.add(new Student(7, "Sandeep", 5));
        a1.add(new Student(8, "Kartik", 98));
        a1.add(new Student(9, "Kritika", 95));
        a1.add(new Student(10, "Deepesh", 65));
    }

    public void displayStudents() {
        for (Student s : a1) {
            System.out.println(s);
        }
    }

    public double lowestmarks(){
        double minmarks =Integer.MAX_VALUE;
        for( Student s : a1){
            if(s.getMarks() < minmarks){
                minmarks = s.getMarks();
            }

        }
        return minmarks;
    }

    public static void main(String[] args) {
        StudentStoreInAL store = new StudentStoreInAL();
        store.displayStudents();
        System.out.println(store.lowestmarks());
    }
}


    

