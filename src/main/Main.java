package main;

import service.RadarService;
import ui.RadarGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RadarGUI(new RadarService()).setVisible(true));
    }
}
