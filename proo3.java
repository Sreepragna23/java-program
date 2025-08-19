import java.util.Scanner;

class Person {
    String name;
    int age;
    char gender;

    Person(String name, int age, char gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void displayPersonDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

class Student extends Person {
    String studentId;
    String course;
    int m1, m2, m3;
    double total, percentage;

    Student(String name, int age, char gender, String studentId, String course, int m1, int m2, int m3) {
        super(name, age, gender);
        this.studentId = studentId;
        this.course = course;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        calculate();
    }

    void calculate() {
        total = m1 + m2 + m3;
        percentage = (total * 100) / 300.0;
    }

    void displayStudentDetails() {
        displayPersonDetails();
        System.out.println("Student ID: " + studentId);
        System.out.println("Course: " + course);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}

class Teacher extends Person {
    String employeeId;
    String department;
    double salary, tax, totalSalary;

    Teacher(String name, int age, char gender, String employeeId, String department, double salary) {
        super(name, age, gender);
        this.employeeId = employeeId;
        this.department = department;
        this.salary = salary;
        calculate();
    }

    void calculate() {
        if (salary > 2000000) {
            tax = salary * 0.15;
        } else if (salary > 1500000) {
            tax = salary * 0.10;
        } else if (salary > 500000) {
            tax = salary * 0.05;
        } else {
            tax = salary * 0.02;
        }
        totalSalary = salary - tax;
    }

    void displayTeacherDetails() {
        displayPersonDetails();
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Total Salary after Tax: " + totalSalary);
    }
}

public class proo3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your field:");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int choice = input.nextInt();
        input.nextLine(); // consume newline

        switch (choice) {
            case 1:
                System.out.print("Enter name: ");
                String sName = input.nextLine();
                System.out.print("Enter age: ");
                int sAge = input.nextInt();
                System.out.print("Enter gender (M/F): ");
                char sGender = input.next().charAt(0);
                input.nextLine(); // consume newline

                System.out.print("Enter student ID: ");
                String studentId = input.nextLine();
                System.out.print("Enter course: ");
                String course = input.nextLine();
                System.out.print("Enter mark 1: ");
                int m1 = input.nextInt();
                System.out.print("Enter mark 2: ");
                int m2 = input.nextInt();
                System.out.print("Enter mark 3: ");
                int m3 = input.nextInt();

                Student student = new Student(sName, sAge, sGender, studentId, course, m1, m2, m3);
                System.out.println("\n--- Student Details ---");
                student.displayStudentDetails();
                break;

            case 2:
                System.out.print("Enter name: ");
                String tName = input.nextLine();
                System.out.print("Enter age: ");
                int tAge = input.nextInt();
                System.out.print("Enter gender (M/F): ");
                char tGender = input.next().charAt(0);
                input.nextLine(); // consume newline

                System.out.print("Enter employee ID: ");
                String empId = input.nextLine();
                System.out.print("Enter department: ");
                String dept = input.nextLine();
                System.out.print("Enter salary: ");
                double salary = input.nextDouble();

                Teacher teacher = new Teacher(tName, tAge, tGender, empId, dept, salary);
                System.out.println("\n--- Teacher Details ---");
                teacher.displayTeacherDetails();
                break;

            default:
                System.out.println("Invalid choice.");
        }

        input.close();
    }
}



