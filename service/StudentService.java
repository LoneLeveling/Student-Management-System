package service;
import model.Student;
import java.util.HashMap;
 import java.util.Map;
public class StudentService {

private Map<Integer, Student> students = new HashMap<>();

//Adding Student
    public void addStudent(Student student)
    {
        students.put(student.getId(),student);
        System.out.println("Student added successfully!");
    }

    //Removing
    public void removeStudent(int id) {
        if (students.containsKey(id)) {
            students.remove(id);
            System.out.println("Student removed successfully");
        } else
        {
            System.out.println("Student not found!");
        }
    }

    //Search student
    public void searchStudent(int id)
    {
        if(students.containsKey(id))
        {
            System.out.println(students.get(id));
        }
        else System.out.println("Student not found!");
    }

    //Display all students
    public void displayStudents()
    {
        if(students.isEmpty())
        {
            System.out.println("No students available");
            return;
        }
        for(Student student:students.values())
        {
            System.out.println(student);
        }
    }

}
