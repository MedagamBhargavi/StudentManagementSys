package service;

import model.Student;
import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();
        public void addStudent(Student student) {

        for(Student s : students) {

            if(s.getId() == student.getId()) {

                System.out.println("Duplicate ID Not Allowed");
                return;
            }
        }

        students.add(student);

        System.out.println("Student Added Successfully");
    }
        public void viewStudents() {

        if(students.isEmpty()) {

            System.out.println("No Students Found");
            return;
        }

        for(Student s : students) {

            System.out.println(s);
        }
    }
        public void searchStudent(int id) {

        for(Student s : students) {

            if(s.getId() == id) {

                System.out.println("Student Found");
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student Not Found");
    }
        public void deleteStudent(int id) {

        for(Student s : students) {

            if(s.getId() == id) {

                students.remove(s);

                System.out.println("Student Deleted");
                return;
            }
        }

        System.out.println("Student Not Found");
    }
        public void updateMarks(int id, int newMarks) {

        for(Student s : students) {

            if(s.getId() == id) {

                s.setMarks(newMarks);

                System.out.println("Marks Updated");
                return;
            }
        }

        System.out.println("Student Not Found");
    }
}