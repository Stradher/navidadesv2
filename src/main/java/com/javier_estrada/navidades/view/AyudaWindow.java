package com.javier_estrada.navidades.view;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;

public class AyudaWindow extends JFrame {

    public AyudaWindow() {
        setTitle("Ayuda");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(720, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Ayuda del proyecto", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        titulo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(titulo, BorderLayout.NORTH);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setText("- Usuarios: permite crear, editar, borrar y listar usuarios.\n"
                + "- Productos: permite hacer mantenimiento de productos con precio y stock.\n"
                + "- Reportes: muestra totales y listados resumidos.\n"
                + "- Atajos del menú: Ctrl+1 Usuarios, Ctrl+2 Productos, Ctrl+3 Reportes, Ctrl+4 Ayuda.\n"
                + "- Login: usa usuario y contraseña del registro.\n"
                + "- La contraseña se guarda con una codificación simple Base64 como simulación.");
        add(area, BorderLayout.CENTER);
    }
}