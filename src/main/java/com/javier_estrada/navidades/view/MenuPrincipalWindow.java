package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.model.Usuario;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.KeyStroke;


public class MenuPrincipalWindow extends JFrame {

    public MenuPrincipalWindow(Usuario usuario) {
        setTitle("Menú Principal - " + usuario.getUsername());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel bienvenida = new JLabel("Bienvenido, " + usuario.getNombre() + " " + usuario.getApellidos(), JLabel.CENTER);
        bienvenida.setFont(new Font("SansSerif", Font.BOLD, 24));
        bienvenida.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(bienvenida, BorderLayout.NORTH);

        JPanel panelAccesos = new JPanel(new GridLayout(2, 2, 12, 12));
        panelAccesos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelAccesos.add(crearBoton("Usuarios", "Abrir mantenimiento de usuarios", () -> new UsuarioWindow().setVisible(true)));
        panelAccesos.add(crearBoton("Productos", "Abrir mantenimiento de productos", () -> new ProductoWindow().setVisible(true)));
        panelAccesos.add(crearBoton("Reportes", "Ver reportes básicos", () -> new ReportesWindow().setVisible(true)));
        panelAccesos.add(crearBoton("Ayuda", "Abrir ayuda del proyecto", () -> new AyudaWindow().setVisible(true)));
        add(panelAccesos, BorderLayout.CENTER);

        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Pantallas");
        menu.setMnemonic(KeyEvent.VK_P);
        menu.add(crearItem("Usuarios", KeyEvent.VK_U, KeyEvent.VK_1, () -> new UsuarioWindow().setVisible(true)));
        menu.add(crearItem("Productos", KeyEvent.VK_O, KeyEvent.VK_2, () -> new ProductoWindow().setVisible(true)));
        menu.add(crearItem("Reportes", KeyEvent.VK_R, KeyEvent.VK_3, () -> new ReportesWindow().setVisible(true)));
        menu.add(crearItem("Ayuda", KeyEvent.VK_A, KeyEvent.VK_4, () -> new AyudaWindow().setVisible(true)));
        barra.add(menu);
        setJMenuBar(barra);
    }

    private JButton crearBoton(String texto, String tooltip, Runnable accion) {
        JButton boton = new JButton(texto);
        boton.setToolTipText(tooltip);
        boton.addActionListener(event -> accion.run());
        return boton;
    }

    private JMenuItem crearItem(String texto, int mnemonic, int teclaRapida, Runnable accion) {
        JMenuItem item = new JMenuItem(texto);
        item.setMnemonic(mnemonic);
        item.setAccelerator(KeyStroke.getKeyStroke(teclaRapida, KeyEvent.CTRL_DOWN_MASK));
        item.addActionListener(event -> accion.run());
        return item;
    }
}