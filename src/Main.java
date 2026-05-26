import java.util.Scanner;

import model.Student;
import service.StudentService;
import util.Validation;

public class Main {
       public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentService();

        while(true) {

            System.out.println("\n==============================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("==============================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Marks");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
                        int choice;

            try {

                choice = sc.nextInt();

            } catch(Exception e) {

                System.out.println("Invalid Input");

                sc.nextLine();

                continue;
            }
          switch(choice) {
                case 1:

                    System.out.print("Enter ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks : ");
                    int marks = sc.nextInt();

                    if(!Validation.isValidMarks(marks)) {

                        System.out.println("Invalid Marks");
                        break;
                    }

                    Student student =
                        new Student(id, name, marks);

                    service.addStudent(student);

                    break;
                case 2:

                    service.viewStudents();

                    break;
                case 3:

                    System.out.print("Enter ID : ");

                    int searchId = sc.nextInt();

                    service.searchStudent(searchId);

                    break;
                case 4:

                    System.out.print("Enter ID : ");

                    int deleteId = sc.nextInt();

                    service.deleteStudent(deleteId);

                    break;
                case 5:

                    System.out.print("Enter ID : ");

                    int updateId = sc.nextInt();

                    System.out.print("Enter New Marks : ");

                    int newMarks = sc.nextInt();

                    if(!Validation.isValidMarks(newMarks)) {

                        System.out.println("Invalid Marks");
                        break;
                    }

                    service.updateMarks(updateId, newMarks);

                    break;
                case 6:

                    System.out.println("Thank You");

                    System.exit(0);
                                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}