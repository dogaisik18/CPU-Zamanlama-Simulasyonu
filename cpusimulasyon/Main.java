package cpusimulasyon;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Arayuz ekran = new Arayuz();
            ekran.setVisible(true);

        });
    }
}