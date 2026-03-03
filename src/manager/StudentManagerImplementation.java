package manager;

import database.DatabaseConnection;
import model.Student;
import java.sql.*;
import java.util.ArrayList;

public class StudentManagerImplementation implements StudentManager {

    public StudentManagerImplementation() {
        DatabaseConnection.createTable();
    }
    //Metoda ktora pozwala dodac studenta do listy
    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students(studentID, name, age, grade) VALUES(?,?,?,?)";

        try(Connection conn = DatabaseConnection.connect(); //probuje polaczyc z baza danych metoda connect z dbcon
        PreparedStatement pstatement = conn.prepareStatement(sql)) { //definiuje zmienna pstatement o typie prepared statement przygotowuje zapytanie do sql

            pstatement.setString(1, student.getStudentID()); //
            pstatement.setString(2, student.getName());
            pstatement.setInt(3, student.getAge());
            pstatement.setDouble(4, student.getGrade());
            pstatement.executeUpdate();

            System.out.println("Student został dodany!");

        }   catch (SQLException e) {
            System.out.println("Błąd przy dodawaniu: " + e.getMessage());
        }
    }
    //Metoda ktora pozwala usunac danego studenta
    @Override
    public void removeStudent(String studentID) {
        String sql = "DELETE FROM students WHERE studentID = ?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement pstatement = conn.prepareStatement(sql)) {
            pstatement.setString(1, studentID);
            //wykonuje sql i zwraca liczbe zmienionych wierszy
            int affectedRows = pstatement.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Student usunięty!!!");
            } else {
                System.out.println("Nie znaleziono studenta o ID: " + studentID);
            }
        } catch (SQLException e) {
            System.out.println("Bład przy usuwaniu: " + e.getMessage());
        }
    }
    //metoda ktora pozwala Zaktualizowac wybranego studenta
    @Override
    public void updateStudent(String studentID, Student updatedStudent) {
        String sql = "UPDATE students SET name = ?, age = ?, grade = ? WHERE studentID = ?";

        try (Connection conn = DatabaseConnection.connect();
        PreparedStatement pstatement = conn.prepareStatement(sql)) {
            pstatement.setString(1, updatedStudent.getName());
            pstatement.setInt(2, updatedStudent.getAge());
            pstatement.setDouble(3, updatedStudent.getGrade());
            pstatement.setString(4, studentID);
            int affectedRows = pstatement.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("Student został zaktualizowany!");
            } else {
                System.out.println("Nie udało się znależć studenta z numerem ID: " + studentID);
            }

        } catch (SQLException e) {
            System.out.println("Błąd podczas aktualizacji: " + e.getMessage());
        }
    }
    //Metoda ktora pozwala wyswietlic wszystkich studentow
    @Override
    public ArrayList<Student> displayAllStudents() {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";

        try (Connection conn = DatabaseConnection.connect();
             Statement statement = conn.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            while (result.next()) {
                Student student = new Student(
                        result.getString("studentID"),
                        result.getString("name"),
                        result.getInt("age"),
                        result.getDouble("grade")
                );
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Błąd podczas pobierania studentów z bazy danych: " + e.getMessage());
        }

        return students;
    }

    @Override
    public double averageGrade() { //metoda ktora oblicza srednia ocen
        String sql = "SELECT AVG(grade) as average FROM students"; // zapisuje zapytanie w zmiennej sql
        double average = 0.0; //definiuje avarage

        try (Connection conn = DatabaseConnection.connect();
             Statement statement = conn.createStatement();
             ResultSet result = statement.executeQuery(sql)) {

            if (result.next()) {
                average = result.getDouble("average");
            }

        } catch (SQLException e) {
            System.out.println("Błąd podczas obliczania średniej ocen: " + e.getMessage());
        }

        return average;
    }
}
