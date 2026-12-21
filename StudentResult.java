import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {

        // Variable declarations
        String name;
        int rollNo;
        int m1, m2, m3, m4, m5;
        int total;
        double percentage;
        String grade;

        Scanner sc = new Scanner(System.in);

        // Accepting input
        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNo = sc.nextInt();

        System.out.println("Enter marks of five subjects (out of 100):");
        System.out.print("Subject 1: ");
        m1 = sc.nextInt();
        System.out.print("Subject 2: ");
        m2 = sc.nextInt();
        System.out.print("Subject 3: ");
        m3 = sc.nextInt();
        System.out.print("Subject 4: ");
        m4 = sc.nextInt();
        System.out.print("Subject 5: ");
        m5 = sc.nextInt();

        // Computation
        total = m1 + m2 + m3 + m4 + m5;
        percentage = (total / 500.0) * 100;

        // Grade calculation
        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else if (percentage >= 40) {
            grade = "E";
        } else {
            grade = "F (Fail)";
        }

        // Output
        System.out.println("\n------ STUDENT RESULT ------");
        System.out.println("Name         : " + name);
        System.out.println("Roll Number  : " + rollNo);
        System.out.println("Total Marks  : " + total + " / 500");
        System.out.printf("Percentage   : %.2f%%\n", percentage);
        System.out.println("Grade        : " + grade);

        sc.close();
    }
}