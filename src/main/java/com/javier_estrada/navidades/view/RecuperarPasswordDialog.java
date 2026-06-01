package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.UsuarioController;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.Window;


public class RecuperarPasswordDialog extends JDialog {

    private final JTextField txtDato = new JTextField();
    private final UsuarioController controller;

    public RecuperarPasswordDialog(Window owner, UsuarioController controller) {
        super(owner, "Recuperar Contraseña", ModalityType.APPLICATION_MODAL);
        this.controller = controller;
        setSize(380, 170);
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.add(new JLabel("Usuario o email:"));
        panel.add(txtDato);

        JButton btnRecuperar = new JButton("Recuperar");
        JButton btnCancelar = new JButton("Cancelar");
        btnRecuperar.addActionListener(e -> recuperar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel();
        botones.add(btnRecuperar);
        botones.add(btnCancelar);

        add(panel, java.awt.BorderLayout.CENTER);
        add(botones, java.awt.BorderLayout.SOUTH);
    }

    private void recuperar() {
        String dato = txtDato.getText().trim();
        if (dato.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe usuario o email.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String temporal = controller.recuperarPassword(dato);
        if (temporal != null) {
            JOptionPane.showMessageDialog(this, "Contraseña temporal: " + temporal + "\nRecuerda cambiarla al entrar.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}