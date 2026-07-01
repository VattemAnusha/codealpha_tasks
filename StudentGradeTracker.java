import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    int marks;

    Student(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i+1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            System.out.print("Grade/Score: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, roll, marks));
        }


        int total = 0;
        int highest = students.get(0).marks;
        int lowest = students.get(0).marks;


        for(Student s : students) {

            total += s.marks;

            if(s.marks > highest)
                highest = s.marks;

            if(s.marks < lowest)
                lowest = s.marks;
        }


        double average = (double) total / students.size();


        System.out.println("\n===== STUDENT GRADE REPORT =====");

        for(Student s : students) {

            System.out.println("\nName: " + s.name);
            System.out.println("Roll No: " + s.rollNo);
            System.out.println("Score: " + s.marks);

            if(s.marks >= 90)
                System.out.println("Grade: A+");
            else if(s.marks >= 80)
                System.out.println("Grade: A");
            else if(s.marks >= 70)
                System.out.println("Grade: B");
            else if(s.marks >= 60)
                System.out.println("Grade: C");
            else
                System.out.println("Grade: Fail");
        }


        System.out.println("\n===== SUMMARY =====");
        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);

        sc.close();
    }
}