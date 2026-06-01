package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.UsuarioController;
import com.javier_estrada.navidades.model.Usuario;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class LoginWindow extends JFrame {

    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);
    private final UsuarioController controller = new UsuarioController();

    public LoginWindow() {
        setTitle("Login - Proyecto MVC Hibernate");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(460, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelFondo = new JPanel(new BorderLayout(10, 10));
        panelFondo.setBorder(new EmptyBorder(20, 20, 20, 20));
        panelFondo.setBackground(new Color(245, 248, 255));

        JLabel titulo = new JLabel("Acceso al Sistema", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        panelFondo.add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formulario.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        formulario.add(txtUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formulario.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        formulario.add(txtPassword, gbc);

        panelFondo.add(formulario, BorderLayout.CENTER);

        JButton btnAcceso = new JButton("Acceso");
        JButton btnRegistro = new JButton("Registro");
        JButton btnRecuperar = new JButton("Recuperar Contraseña");

        btnAcceso.setToolTipText("Entrar al sistema");
        btnRegistro.setToolTipText("Crear un usuario nuevo");
        btnRecuperar.setToolTipText("Recuperar la contraseña de forma simple");

        btnAcceso.addActionListener(e -> login());
        btnRegistro.addActionListener(e -> new RegistroDialog(this, controller).setVisible(true));
        btnRecuperar.addActionListener(e -> new RecuperarPasswordDialog(this, controller).setVisible(true));

        txtUsername.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
        getRootPane().setDefaultButton(btnAcceso);

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        botones.add(btnAcceso);
        botones.add(btnRegistro);
        botones.add(btnRecuperar);

        panelFondo.add(botones, BorderLayout.SOUTH);
        setContentPane(panelFondo);
    }

    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa usuario y contraseña.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario usuario = controller.login(username, password);
        if (usuario != null) {
            JOptionPane.showMessageDialog(this, "Acceso correcto. Bienvenido, " + usuario.getNombre() + ".");
            new MenuPrincipalWindow(usuario).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario, contraseña o estado incorrecto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}