import javax.swing.*;
import java.awt.*;

public class PierwszaRamka {
    public static void main(String[] args) {
        JFrame ramka = new JFrame("Tytuł okna");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ramka.setSize(400,300);
        //ramka.pack();
        ramka.setVisible(true);
        ramka.setTitle("Moja pierwsza aplikacja desktopowa");
        ramka.setLocation(500,500);
        ramka.setLocationRelativeTo(null); // Wyświetla na środku ekranu
        ramka.setResizable(false); // blokuje zmianę rozmiaru okna

        Color color = new Color(100,200,80); // definicja koloru
        ramka.getContentPane().setBackground(color); // ustawienie koloru tła
    }
}