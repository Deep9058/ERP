package main;

import model.Student;
import service.StudentService;

import java.util.List;
import java.util.Scanner;

public class ERPApplication {
    public static void main(String[] args) {
        try (Scanner sc= new Scanner(System.in))
        {

            StudentService studentService = new StudentService();

            while (true) {
                System.out.println("Press 1 for Add Student.");
                System.out.println("Press 2 for View Student.");
                System.out.println("Press 3 for Search Student.");
                System.out.println("Press 4 for Delete Students.");
                System.out.println("Press 5 for Update Student.");
                System.out.println("Press 6 for Exit");

                System.out.println("Enter your choice : ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Enter Student ID : ");
                        int id = sc.nextInt();
                        System.out.println("Enter Student Name : ");
                        String name = sc.next();
                        System.out.println("Enter Student Branch : ");
                        String branch = sc.next();
                        System.out.println("Enter Student Email : ");
                        String email = sc.next();
                        System.out.println("Enter Student Phone : ");
                        String phone = sc.next();
                        studentService.addStudent(id,name,branch,email,phone);
                        break;
                    case 2:
                        List<Student> students = studentService.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("There are no students in the system");
                        }
                        else {
                            for (Student student : students)
                                System.out.println(student);
                        }
                        break;

                    case 3:
                        System.out.println("Enter Student ID : ");
                        int StudentID = sc.nextInt();
                        Student student = studentService.findStudentsById(StudentID);
                        if (student != null) {
                            System.out.println(student);
                        }
                        else  {
                            System.out.println("Student not found");
                        }
                        break;

                    case 4:
                        System.out.println("Enter Student ID : ");
                        int StudentId = sc.nextInt();
                        boolean Student = studentService.deleteStudent(StudentId);
                        if (Student) {
                            System.out.println("Student deleted successfully");
                        }
                        else {
                            System.out.println("Student not found");
                        }
                        break;

                    case 5:
                        System.out.println("Enter Student ID : ");
                        int updatedID = sc.nextInt();
                        System.out.println("Enter Student Name : ");
                        String updatedName = sc.next();
                        System.out.println("Enter Student Branch : ");
                        String updatedBranch = sc.next();
                        System.out.println("Enter Student Email : ");
                        String updatedEmail = sc.next();
                        System.out.println("Enter Student Phone : ");
                        String updatedPhone = sc.next();
                        studentService.updateStudent(updatedID,updatedName,updatedBranch,updatedEmail,updatedPhone);
                        break;

                    case 6:
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            }
        }
    }
}
