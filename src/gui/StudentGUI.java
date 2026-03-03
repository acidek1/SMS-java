package gui;


import manager.StudentManagerImplementation;
import model.Student;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class StudentGUI extends JFrame {
    private StudentManagerImplementation manager;
    // Pola tekstowe
    private JTextField idField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField gradeField;
    // Obszar tekstowy do wyświetlania
    private JTextArea outputArea;
    public StudentGUI() {
        manager = new StudentManagerImplementation();

        // Ustawienia okna
        setTitle("Student Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel wejściowy (góra)
        JPanel inputPanel = inputPanel();
        add(inputPanel, BorderLayout.NORTH);

        // Panel z przyciskami (środek)
        JPanel buttonPanel = buttonPanel();
        add(buttonPanel, BorderLayout.CENTER);

        // Panel wyjściowy (dół)
        JPanel outputPanel = outputPanel();
        add(outputPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
    //tworzy panel z polami formularza do wprowadzania danych studentow
    private JPanel inputPanel() {
        //panel z siatka 4 2 i odstepami 10
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        //marginesy
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        //wiersze
        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        ageField = new JTextField();
        panel.add(ageField);

        panel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        panel.add(gradeField);

        return panel;
    }
    //tworzy panel z przyciskami add remove update display calculate
    private JPanel buttonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Student");
        JButton removeButton = new JButton("Remove Student");
        JButton updateButton = new JButton("Update Student");
        JButton displayButton = new JButton("Display All Students");
        JButton averageButton = new JButton("Calculate Average");
        // Obsługa przycisków
        addButton.addActionListener(e -> addStudent());
        removeButton.addActionListener(e -> removeStudent());
        updateButton.addActionListener(e -> updateStudent());
        displayButton.addActionListener(e -> displayAllStudents());
        averageButton.addActionListener(e -> calculateAverage());
        //dodanie przyciskow do panelu
        panel.add(addButton);
        panel.add(removeButton);
        panel.add(updateButton);
        panel.add(displayButton);
        panel.add(averageButton);

        return panel;
    }
    //tworzy panel z obszarem tekstowym aby wyswietlic rezultaty JTextArea dla paska przewijania gdyby baza byla zbyt duza
    private JPanel outputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        //marginesy
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        //obszar tekstowy
        outputArea = new JTextArea(15, 60);
        outputArea.setEditable(false); //tylko do odczytu przez uzytkownika
        //pasek przewijania
        JScrollPane scrollPane = new JScrollPane(outputArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    //Obsluga przycisku addStudent
    private void addStudent() {
        try { //probuje wykonac dany kod
            String id = idField.getText().trim(); //gettext pobiera teskt z idField // trim usuwa biale znaki
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim()); //ageField pobiera string wiec parse konwertuje wiek na int
            double grade = Double.parseDouble(gradeField.getText().trim()); //taka sama metoda jak wyżej
            // Walidacja
            if (id.isEmpty() || name.isEmpty()) {
                outputArea.setText("Błąd: ID i Name nie mogą być puste!"); //jezeli nazwa lub id jest puste wyswietla błąd
                return;
            }

            if (age <= 0) {
                outputArea.setText("Błąd: Wiek musi być dodatni!"); //jezeli wiek jest ujemny wyswietla blad
                return;
            }

            if (grade < 0.0 || grade > 100.0) {
                outputArea.setText("Błąd: Ocena musi być w zakresie 0-100!"); // jezeli ocena nie jest w zakresie założnym w zasadach
                return;
            }

            Student student = new Student(id, name, age, grade); //tworzy nowy obiekt student o 4 roznych parametrach
            manager.addStudent(student); // dodaje go do manager'a

            outputArea.setText("✓ Student dodany pomyślnie!\n" + student.toString()); // gdy student zostaje dodany pomyslnie pokazuje tekst
            clearFields(); //czysci wszystkie pola tekstowe w formularzu

        } catch (NumberFormatException e) {
            outputArea.setText("Błąd: Wiek i Ocena muszą być liczbami!"); //jezeli wystepuje dany blad wyswietla ten tekst
        } catch (Exception e) {
            outputArea.setText("Błąd: " + e.getMessage());
        }
    }
    //Obsluga przycisku removeStudent
    private void removeStudent() {
        try {
            String id = idField.getText().trim(); //trimuje i pobiera tekst

            if (id.isEmpty()) {
                outputArea.setText("Błąd: Podaj Student ID!"); //jezeli id jest puste wyswietla blad
                return;
            }

            manager.removeStudent(id);
            outputArea.setText("✓ Student o ID " + id + " został usunięty!"); //pokazuje gdy pomyslnie usuwa studenta
            clearFields();

        } catch (Exception e) {
            outputArea.setText("Błąd: " + e.getMessage()); // wyswietla blad gdy wystepuje blad
        }
    }
    //Obsluga przycisku updateStudent dziala prawie identycznie jak addStudent
    private void updateStudent() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            double grade = Double.parseDouble(gradeField.getText().trim());

            if (id.isEmpty() || name.isEmpty()) {
                outputArea.setText("Błąd: ID i Name nie mogą być puste!");
                return;
            }

            if (age <= 0) {
                outputArea.setText("Błąd: Wiek musi być dodatni!");
                return;
            }

            if (grade < 0.0 || grade > 100.0) {
                outputArea.setText("Błąd: Ocena musi być w zakresie 0-100!");
                return;
            }

            Student student = new Student(id, name, age, grade);
            manager.updateStudent(id, student);

            outputArea.setText("✓ Student zaktualizowany pomyślnie!\n" + student.toString());
            clearFields();

        } catch (NumberFormatException e) {
            outputArea.setText("Błąd: Wiek i Ocena muszą być liczbami!");
        } catch (Exception e) {
            outputArea.setText("Błąd: " + e.getMessage());
        }
    }
    //Obsluga przycisku displayAllstudents
    private void displayAllStudents() {
        try {
            ArrayList<Student> students = manager.displayAllStudents(); //pobiera liste wszystkich studentow i zapisuja ja do zmiennej students
            //jezeli lista jest pusta wyswietla blad
            if (students.isEmpty()) {
                outputArea.setText("Brak studentów w bazie danych.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("|=| LISTA WSZYSTKICH STUDENTÓW |=|\n\n");
            //zwykly sposob na wyswietlanie listy wszystkich studentow
            for (Student s : students) {
                sb.append(s.toString()).append("\n");
            }

            outputArea.setText(sb.toString());

        } catch (Exception e) {
            outputArea.setText("Błąd: " + e.getMessage());
        }
    }
    //Obliczanie sredniej wszystkich ocen studentow
    private void calculateAverage() {
        try {
            double average = manager.averageGrade(); //uzywa metody avarageGrade z managera
            outputArea.setText("Średnia ocen wszystkich studentów: " + String.format("%.2f", average));
        } catch (Exception e) {
            outputArea.setText("Błąd: " + e.getMessage());
        }
    }
    //Czysci wszystkie pola tekstowe formularza
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        gradeField.setText("");
    }
}
