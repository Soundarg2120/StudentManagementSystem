
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;


public class Management {

    ArrayList<Student> students = new ArrayList<>();

    String fileName = "students.txt";

    Scanner sc;

    // Constructor
    public Management(Scanner sc) {
        this.sc = sc;
    }

    // Add Student
    public void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Course: ");
        String course = sc.nextLine();

        Student student = new Student(id, name, age, course);

        students.add(student);

        saveToFile();
       
        System.out.println("Student added successfully!");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No student records found.");

        } else {

            System.out.println("\n===== Student Details =====");

            for (Student student : students) {
                System.out.println("--------------------");
                System.out.println(student);
            }
        }
    }


    // Update Student
    public void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Student student : students) {

            if (student.getId() == id) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course: ");
                String course = sc.nextLine();

                student.setName(name);
                student.setAge(age);
                student.setCourse(course);

               saveToFile();

                System.out.println("Student updated successfully!");

                found = true;
                break;
                 }
             }

             if (!found) {
            System.out.println("Student ID not found!");
             }
         }  

    // Delete Student
    public void deleteStudent() { 

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Student student : students) {
                if (student.getId() == id) {
                    students.remove(student);
                    saveToFile();
                    System.out.println("Student deleted successfully!");
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student ID not found!");
            }
        }

    // Save Students to File
public void saveToFile() {
    try {
        FileWriter writer = new FileWriter(fileName);

        for (Student student : students) {
            writer.write(
                student.getId() + "," +
                student.getName() + "," +
                student.getAge() + "," +
                student.getCourse() + "\n"
            );
        }

        writer.close();
        System.out.println("Student records saved to file!");

    } catch (IOException e) {
        System.out.println("Error saving student records!");
    }
}


}
