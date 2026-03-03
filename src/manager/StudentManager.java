package manager;

import model.Student;
import java.util.ArrayList;
//interfejs definiuje metody kazda klasa implementujaca ten interface musi je miec pozwala to zachowac strukture przy
//powiekszaniu projektu
public interface StudentManager {
    void addStudent(Student student);
    void removeStudent(String studentID);
    void updateStudent(String studentID, Student updateStudent);
    ArrayList<Student> displayAllStudents();
    double averageGrade();
}
