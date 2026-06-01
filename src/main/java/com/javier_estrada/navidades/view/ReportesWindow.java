package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.ProductoController;
import com.javier_estrada.navidades.controller.UsuarioController;
import com.javier_estrada.navidades.model.Producto;
import com.javier_estrada.navidades.model.Usuario;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ReportesWindow extends JFrame {

    private final UsuarioController usuarioController = new UsuarioController();
    private final ProductoController productoController = new ProductoController();
    private final JLabel lblUsuarios = new JLabel();
    private final JLabel lblProductos = new JLabel();
    private final JLabel lblProductosActivos = new JLabel();
    private final JTextArea txtDetalle = new JTextArea();

    public ReportesWindow() {
        setTitle("Reportes");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(760, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(crearResumen(), BorderLayout.NORTH);
        txtDetalle.setEditable(false);
        add(new JScrollPane(txtDetalle), BorderLayout.CENTER);
        add(crearBotonera(), BorderLayout.SOUTH);
        refrescar();
    }

    private JPanel crearResumen() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(lblUsuarios);
        panel.add(lblProductos);
        panel.add(lblProductosActivos);
        return panel;
    }

    private JPanel crearBotonera() {
        JPanel panel = new JPanel();
        JButton btnRefrescar = new JButton("Refrescar reportes");
        btnRefrescar.addActionListener(event -> refrescar());
        panel.add(btnRefrescar);
        return panel;
    }

    private void refrescar() {
        List<Usuario> usuarios = usuarioController.listarUsuarios();
        List<Producto> productos = productoController.listarProductos();

        long usuariosActivos = usuarios.stream().filter(Usuario::isActivo).count();
        long productosActivos = productoController.contarProductosActivos();

        lblUsuarios.setText("Usuarios totales: " + usuarios.size() + " | activos: " + usuariosActivos);
        lblProductos.setText("Productos totales: " + productos.size());
        lblProductosActivos.setText("Productos activos: " + productosActivos);

        StringBuilder builder = new StringBuilder();
        builder.append("Usuarios registrados\n");
        for (Usuario usuario : usuarios) {
            builder.append("- ").append(usuario.getUsername()).append(" | ").append(usuario.getRol()).append(" | activo: ").append(usuario.isActivo()).append('\n');
        }
        builder.append("\nProductos registrados\n");
        for (Producto producto : productos) {
            builder.append("- ").append(producto.getNombre()).append(" | precio: ").append(producto.getPrecio()).append(" | stock: ").append(producto.getStock()).append('\n');
        }
        txtDetalle.setText(builder.toString());
        txtDetalle.setCaretPosition(0);
    }
}