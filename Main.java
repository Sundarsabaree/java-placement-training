
import java.util.Scanner;

class Student {

    private int studentId;
    private String studentName;
    private String department;
    private double marks;

    public Student() {
        studentId = 0;
        studentName = "Unknown";
        department = "Unknown";
        marks = 0.0;
    }

    public Student(int id, String name, String dept, double m) {
        setStudentId(id);
        setStudentName(name);
        setDepartment(dept);
        setMarks(m);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public void setStudentId(int id) {
        if (id > 0) {
            studentId = id;
        }
    }

    public void setStudentName(String name) {
        if (name != null && !name.isBlank()) {
            studentName = name;
        }
    }

    public void setDepartment(String dept) {
        if (dept != null && !dept.isBlank()) {
            department = dept;
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }

    public void checkResult() {
        if (marks >= 40) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}

class StudentManagement {

    private Student[] students;
    private int count;

    public StudentManagement() {

        students = new Student[100];
        count = 3;

        students[0] = new Student(101, "Arun", "CSE", 85);
        students[1] = new Student(102, "Priya", "ECE", 92);
        students[2] = new Student(103, "Kumar", "IT", 35);
    }

    public void searchStudent(int id) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].getStudentId() == id) {

                System.out.println("Student found:");
                students[i].displayDetails();
                students[i].checkResult();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    public void updateMarks(int id, double marks) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].getStudentId() == id) {

                found = true;

                if (marks >= 0 && marks <= 100) {

                    students[i].setMarks(marks);

                    System.out.println("Marks updated successfully.");
                    System.out.println("Updated Marks: "
                            + students[i].getMarks());

                } else {
                    System.out.println("Invalid marks.");
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    public void findTopper() {

        if (count == 0) {
            System.out.println("No student records found.");
            return;
        }

        int topIndex = 0;

        for (int i = 1; i < count; i++) {

            if (students[i].getMarks() >
                    students[topIndex].getMarks()) {

                topIndex = i;
            }
        }

        System.out.println("===== TOPPER DETAILS =====");
        students[topIndex].displayDetails();
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManagement sm = new StudentManagement();

        int choice;
        int id;
        double marks;

        do {

            System.out.println("\n===== STUDENT RECORD MANAGEMENT SYSTEM =====");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 3:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    sm.searchStudent(id);
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    marks = sc.nextDouble();

                    sm.updateMarks(id, marks);
                    break;

                case 5:
                    sm.findTopper();
                    break;

                case 7:
                    System.out.println(
                        "Exiting Student Record Management System.");
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
