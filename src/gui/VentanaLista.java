package gui;

import javax.swing.*;
import java.awt.Font;

public class VentanaLista extends JFrame {

    private JTextArea txtArea;

    public VentanaLista(String datos) {

        setTitle("Lista de Estudiantes");
        setSize(500, 400);
        setLocationRelativeTo(null);

        txtArea = new JTextArea();
        txtArea.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtArea.setText(datos);

        JScrollPane scroll = new JScrollPane(txtArea);

        add(scroll);
    }
}
