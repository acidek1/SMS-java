package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

//klasa publiczna ktora ma w sobie rozne przydatne metody przydatne w calym projekcie
public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:students.db"; //zmienna sciezki do bazy danych

    //metoda connection ktora laczy sie z baza danych
    public static Connection connect() {
        Connection conn = null; //wywolanie zmiennej conn o typie danych connection z biblioteki JDBC
        //probuje zrobic dana linijke kodu jezeli wystepuje blad sqlexception wyswietla blad w konsoli
        try {
            conn = DriverManager.getConnection(URL); //laczy sie z baza danych ze sciezka ze zmiennej url i zapisuje to w zmiennej conn
            System.out.println("Połaczenie z bazą danych");
        } catch (SQLException e) {
            System.out.println("Błąd połączenia: " + e.getMessage());
        }
        return conn; //zwraca zmienna conn ze zmieniona zawartoscia
    }
    //metoda ktora tworzy tabele w bazie danych
    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "studentID TEXT PRIMARY KEY," +
                    "name TEXT NOT NULL," +
                    "age INTEGER NOT NULL," +
                    "grade REAL NOT NULL)"; //zmienna ktora zawiera polecenia dla sql
        try (Connection conn = connect();
        Statement statement = conn.createStatement()) {
            statement.execute(sql); //wywolanie execute ktory wywoluje powyzsze polecenie dla sql
            System.out.println("Tabela utworzona lub już istnieje");
        } catch (SQLException e) {
            System.out.println("Błąd tworzenia tabeli: " + e.getMessage());
        }
    }

}
