package com.javier_estrada.navidades.view;

import com.javier_estrada.navidades.controller.ProductoController;
import com.javier_estrada.navidades.model.Producto;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class ProductoWindow extends JFrame {

    private final ProductoController controller = new ProductoController();
    private final DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"ID", "Nombre", "Precio", "Stock", "Activo"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(tableModel);
    private final JTextField txtId = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextArea txtDescripcion = new JTextArea(3, 20);
    private final JTextField txtPrecio = new JTextField();
    private final JTextField txtStock = new JTextField();
    private final JCheckBox chkActivo = new JCheckBox("Activo", true);

    public ProductoWindow() {
        setTitle("Mantenimiento de Productos");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(920, 560);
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
        JPanel panel = new JPanel(new GridLayout(2, 3, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(campoConEtiqueta("ID", txtId));
        panel.add(campoConEtiqueta("Nombre", txtNombre));
        panel.add(campoConEtiqueta("Precio", txtPrecio));
        panel.add(campoConEtiqueta("Stock", txtStock));
        panel.add(campoConEtiquetaArea("Descripción", txtDescripcion));
        panel.add(chkActivo);
        return panel;
    }

    private JPanel campoConEtiqueta(String etiqueta, javax.swing.JComponent campo) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.add(new JLabel(etiqueta), BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel campoConEtiquetaArea(String etiqueta, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.add(new JLabel(etiqueta), BorderLayout.NORTH);
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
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
        Producto producto = leerFormulario();
        if (producto == null) {
            return;
        }
        if (controller.insertarProducto(producto)) {
            refrescarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Producto producto = leerFormulario();
        if (producto == null) {
            return;
        }
        producto.setId(Long.parseLong(txtId.getText().trim()));
        if (controller.actualizarProducto(producto)) {
            refrescarTabla();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el producto.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int respuesta = JOptionPane.showConfirmDialog(this, "¿Eliminar producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION && controller.borrarProducto(Long.parseLong(txtId.getText().trim()))) {
            refrescarTabla();
            limpiar();
        }
    }

    private Producto leerFormulario() {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioTexto = txtPrecio.getText().trim();
        String stockTexto = txtStock.getText().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || precioTexto.isEmpty() || stockTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellena todos los campos.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        double precio;
        int stock;
        try {
            precio = Double.parseDouble(precioTexto);
            stock = Integer.parseInt(stockTexto);
        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(this, "Precio y stock deben ser numéricos.", "Validación", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setActivo(chkActivo.isSelected());
        return producto;
    }

    private void refrescarTabla() {
        tableModel.setRowCount(0);
        List<Producto> productos = controller.listarProductos();
        for (Producto producto : productos) {
            tableModel.addRow(new Object[]{producto.getId(), producto.getNombre(), producto.getPrecio(), producto.getStock(), producto.isActivo()});
        }
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        txtId.setText(String.valueOf(tableModel.getValueAt(fila, 0)));
        txtNombre.setText(String.valueOf(tableModel.getValueAt(fila, 1)));
        Producto producto = controller.seleccionarProducto(Long.parseLong(txtId.getText().trim()));
        if (producto != null) {
            txtDescripcion.setText(producto.getDescripcion());
            txtPrecio.setText(String.valueOf(producto.getPrecio()));
            txtStock.setText(String.valueOf(producto.getStock()));
            chkActivo.setSelected(producto.isActivo());
        }
    }

    private void limpiar() {
        txtId.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        chkActivo.setSelected(true);
        tabla.clearSelection();
    }
}