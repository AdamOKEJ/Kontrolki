package org.example;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class zadanie extends JFrame {


    private JTextField przycisk3;
    private JCheckBox przycisk4;
    private JButton przycisk5;
    public zadanie() {
        super("Ustawianie Właściwości");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new FlowLayout());
        this.setSize(400, 100);


        przycisk3 = new JTextField("wiek");
        przycisk4 = new JCheckBox("Akceptuje regulamin");
        przycisk5 = new JButton("Zatwierdz");

        przycisk5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = przycisk3.getText();
                int liczba = Integer.parseInt(text);
                if (przycisk4.isSelected()) {
                    if (liczba >= 18) {
                        JOptionPane.showInputDialog(null, "OK");

                    } else {
                        JOptionPane.showInputDialog (null, "Nie ok");
                    }

                } else {
                    JOptionPane.showInputDialog(null, "Brak akceptacji regulaminu naszej uslugi");
                }


            }


        });


        this.add(przycisk3);
        this.add(przycisk4);
        this.add(przycisk5);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }}


