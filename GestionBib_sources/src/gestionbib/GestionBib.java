package gestionbib;

import gestionbib.ui.MainFrame;
import javax.swing.*;

public class GestionBib {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}
            new MainFrame();
        });
    }
}
