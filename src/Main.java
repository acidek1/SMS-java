import gui.StudentGUI;
import javax.swing.SwingUtilities;

public class Main {
    // Metoda main do uruchomienia GUI
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGUI());
        //W prostym jezyku bierze metode invokelater ktora wykonuje zadanie ktore ma wykonac w odpowiednim momencie
        //i ma stworzyc okno studentgui uzywa funkcji lambda bez parametru aby zachowac estetyke caly zabieg pozwala
        //uzytku programu w watku EDT
    }
}