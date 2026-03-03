package model;

//klasa przechowujaca zmienne z informacjami o studencie
public class Student {
    //imie nazwisko studenta
    private String name;
    //wiek studenta
    private int age;
    //ocena studenta
    private double grade;
    //id studenta
    private String studentID;
//konstruktor tworzy obiekt studenta z podanymi danymi
public Student(String studentID, String name, int age, double grade) {
    this.studentID = studentID;
    this.name = name;
    this.age = age;
    this.grade = grade;
}
//gettery pobieraja wartosci
public String getName() {
    return name;
}
public int getAge() {
    return age;
}
public double getGrade() {
    return grade;
}
public String getStudentID() {
    return studentID;
}
// settery ustawiaja wartosci
public void setName(String name) {
    this.name = name;
}
public void setAge(int age) {
    this.age = age;
}
public void setGrade(double grade) {
    this.grade = grade;
}
// metody wyswietlania informacji
// wyswietla informacje o studencie w konsoli
public void displayInfo() {
    System.out.println("ID: " + studentID + ", Name: " + name + ", Age: " + age + ", Grade: " + grade);
}
//tekstowa interpretacja obiektu student pozwala dla gui wsywietlac informacje o studencie
@Override
public String toString() {
    return "ID: " + studentID + " | Name: " + name + " | Age : " + age +  " | Grade: " + grade;
}
}