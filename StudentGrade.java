import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter student grade: ");
            double grade = sc.nextDouble();
            sc.nextLine();
            students.add(new Student(name, grade));
        }

        
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;
        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }
            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / n;

        
        System.out.println("\n=== Student Grade Summary ===");
        for (Student s : students) {
            System.out.println(s.name + " - " + s.grade);
        }
        System.out.println("\nAverage Grade: " + average);
        System.out.println("Highest Grade: " + highest + " ( " + highestStudent + " )");
        System.out.println("Lowest Grade: " + lowest + " ( " + lowestStudent + " )");

        sc.close();
    }
}
