import java.util.Scanner;

class Student {
    String name;
    int mark1, mark2, mark3;
    double average;
    String grade;

    Student(String name, int mark1, int mark2, int mark3) {
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    void calculateResult() {
        average = (mark1 + mark2 + mark3) / 3.0;

        if (average >= 90) {
            grade = "A";
        } else if (average >= 75) {
            grade = "B";
        } else if (average >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }
    }

    void displayReport() {
        System.out.println("\n===== Student Report =====");
        System.out.println("Name: " + name);
        System.out.println("Subject 1 Marks: " + mark1);
        System.out.println("Subject 2 Marks: " + mark2);
        System.out.println("Subject 3 Marks: " + mark3);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class Grades {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject 1 Marks: ");
        int mark1 = sc.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        int mark2 = sc.nextInt();

        System.out.print("Enter Subject 3 Marks: ");
        int mark3 = sc.nextInt();

        Student s1 = new Student(name, mark1, mark2, mark3);

        s1.calculateResult();
        s1.displayReport();

        sc.close();
    }
}