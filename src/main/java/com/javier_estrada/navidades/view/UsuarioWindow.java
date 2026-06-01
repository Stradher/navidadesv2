package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.UsuarioController;
import com.javier_estrada.navidades.model.Usuario;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class UsuarioWindow extends JFrame {

    private final UsuarioController controller = new UsuarioController();
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"ID", "Username", "Email", "Nombre", "Apellidos", "Rol", "Activo"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(tableModel);
    private final JTextField txtId = new JTextField();
    private final JTextField txtUsername = new JTextField();
    private final JPasswordField txtPassword = new JPasswordField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtApellidos = new JTextField();
    private final JTextField txtRol = new JTextField("USER");
    private final JCheckBox chkActivo = new JCheckBox("Activo", true);

    public UsuarioWindow() {
        setTitle("Mantenimiento de Usuarios");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(980, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(crearFormulario(), BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(crearBotonera(), BorderLayout.SOUTH);

        txtId.setEditable(false);
        tabla.getSelectionModel().addListSelectionListener(event -> cargarSeleccion());
        refrescarTabla();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(campoConEtiqueta("ID", txtId));
        panel.add(campoConEtiqueta("Username", txtUsername));
        panel.add(campoConEtiqueta("Password", txtPassword));
        panel.add(campoConEtiqueta("Email", txtEmail));
        panel.add(campoConEtiqueta("Nombre", txtNombre));
        panel.add(campoConEtiqueta("Apellidos", txtApellidos));
        panel.add(campoConEtiqueta("Rol", txtRol));
        panel.add(chkActivo);
        return panel;
    }

    private JPanel campoConEtiqueta(String etiqueta, javax.swing.JComponent campo) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.add(new JLabel(etiqueta, SwingConstants.LEFT), BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearBotonera() {
        JPanel panel = new JPanel();
        JButton btnNuevo = new JButton("Nuevo");
        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnRefrescar = new JButton("Refrescar");

        btnNuevo.addActionListener(event -> limpiar());
        btnGuardar.addActionListener(event -> guardar());
        btnActualizar.addActionListener(event -> actualizar());
        btnEliminar.addActionListener(event -> eliminar());
        btnRefrescar.addActionListener(event -> refrescarTabla());

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnRefrescar);
        return panel;
    }

    private void guardar() {
        Usuario usuario = leerFormulario();
        if (usuario == null) {
            return;
        }
        if (controller.insertarUsuario(usuario)) {
            refrescarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Usuario usuario = leerFormulario();
        if (usuario == null) {
            return;
        }
        usuario.setId(Long.parseLong(txtId.getText().trim()));
        if (txtPassword.getPassword().length == 0) {
            Usuario actual = controller.seleccionarUsuario(usuario.getId());
            if (actual != null) {
                usuario.setPasswordCodificada(actual.getPassword());
            }
        }
        if (controller.actualizarUsuario(usuario)) {
            refrescarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION && controller.borrarUsuario(Long.parseLong(txtId.getText().trim()))) {
            refrescarTabla();
            limpiar();
        }
    }

    private Usuario leerFormulario() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String email = txtEmail.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String rol = txtRol.getText().trim();

        if (username.isEmpty() || email.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || rol.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellena los campos obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        if (!password.isEmpty()) {
            usuario.setPassword(password);
        }
        usuario.setEmail(email);
        usuario.setNombre(nombre);
        usuario.setApellidos(apellidos);
        usuario.setRol(rol);
        usuario.setActivo(chkActivo.isSelected());
        return usuario;
    }

    private void refrescarTabla() {
        tableModel.setRowCount(0);
        List<Usuario> usuarios = controller.listarUsuarios();
        for (Usuario usuario : usuarios) {
            tableModel.addRow(new Object[]{usuario.getId(), usuario.getUsername(), usuario.getEmail(), usuario.getNombre(), usuario.getApellidos(), usuario.getRol(), usuario.isActivo()});
        }
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        txtId.setText(String.valueOf(tableModel.getValueAt(fila, 0)));
        txtUsername.setText(String.valueOf(tableModel.getValueAt(fila, 1)));
        txtPassword.setText("");
        txtEmail.setText(String.valueOf(tableModel.getValueAt(fila, 2)));
        txtNombre.setText(String.valueOf(tableModel.getValueAt(fila, 3)));
        txtApellidos.setText(String.valueOf(tableModel.getValueAt(fila, 4)));
        txtRol.setText(String.valueOf(tableModel.getValueAt(fila, 5)));
        chkActivo.setSelected(Boolean.parseBoolean(String.valueOf(tableModel.getValueAt(fila, 6))));
    }

    private void limpiar() {
        txtId.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        txtEmail.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtRol.setText("USER");
        chkActivo.setSelected(true);
        tabla.clearSelection();
    }
}