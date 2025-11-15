package app;

import database.DatabaseSetup;
import view.ResepFrame;

import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {
        DatabaseSetup.init(); // pastikan tabel ada
        SwingUtilities.invokeLater(() -> {
            new ResepFrame().setVisible(true);
        });
    }
}
