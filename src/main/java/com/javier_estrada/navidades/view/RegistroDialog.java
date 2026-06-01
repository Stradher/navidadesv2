package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.UsuarioController;
import com.javier_estrada.navidades.model.Usuario;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.awt.Window;


public class RegistroDialog extends JDialog {

    private final JTextField txtUsername = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtApellidos = new JTextField();
    private final JComboBox<String> cmbRol = new JComboBox<>(new String[]{"ADMIN", "USER"});
    private final JCheckBox chkActivo = new JCheckBox("Activo", true);
    private final UsuarioController controller;

    public RegistroDialog(Window owner, UsuarioController controller) {
        super(owner, "Registro de Usuario", ModalityType.APPLICATION_MODAL);
        this.controller = controller;
        setSize(420, 360);
        setLocationRelativeTo(owner);

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);
        panel.add(new JLabel("Email:"));
        panel.add(txtEmail);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Apellidos:"));
        panel.add(txtApellidos);
        panel.add(new JLabel("Rol:"));
        panel.add(cmbRol);
        panel.add(new JLabel(""));
        panel.add(chkActivo);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());

        JPanel botones = new JPanel();
        botones.add(btnGuardar);
        botones.add(btnCancelar);

        add(panel, java.awt.BorderLayout.CENTER);
        add(botones, java.awt.BorderLayout.SOUTH);
    }

    private void guardar() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();

        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || nombre.isEmpty() || apellidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No dejes campos vacíos.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(password);
        usuario.setEmail(email);
        usuario.setNombre(nombre);
        usuario.setApellidos(apellidos);
        usuario.setRol(cmbRol.getSelectedItem().toString());
        usuario.setActivo(chkActivo.isSelected());

        if (controller.insertarUsuario(usuario)) {
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar. Puede que username/email ya existan.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}