package org.example;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {



    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
    cwicz cwicz;
    zadanie zadanie;
    {
        cwicz = new cwicz();
    }
    {
        zadanie = new zadanie();
    }

}