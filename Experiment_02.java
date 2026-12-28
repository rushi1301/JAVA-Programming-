
class Student {

    // Data members
    int rollNo;
    String name;
    String department;

    // Default constructor
    Student() {
        this.rollNo = 0;
        this.name = "Unknown";
        this.department = "Not Assigned";
    }

    // Parameterized constructor
    Student(int rollNo, String name, String department) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
    }
    // constructor with single parameter 
    Student(int rollNo){
        this.rollNo=rollNo;
        
    }

    // Method to display student details
    void display() {
        System.out.println("Roll Number: " + this.rollNo);
        System.out.println("Name: " + this.name);
        System.out.println("Department: " + this.department);
        System.out.println("-------------------------");
    }

    
  

}
// Main method : it is  starting point of programm execution

public class Experiment_02
{
    public static void main(String[] args) {
            // Object using default constructor
        Student s1 = new Student();

        // Objects using parameterized constructor
        Student s2 = new Student(101, "Tanuja", "ENTC");
         // Object that gives only 1 parameter
        Student s3 = new Student(102);

        // Display student details
        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("Student 2 Details:");
        s2.display();

        System.out.println("Student 3 Details:");
        s3.display();
    }
}