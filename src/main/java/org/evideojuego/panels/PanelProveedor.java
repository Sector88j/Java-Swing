
package org.evideojuego.panels;

import org.evideojuego.clases.articulos.Proveedor;
import org.evideojuego.service.ProveedorService;
import org.evideojuego.service.serviceimpl.ProveedorServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class PanelProveedor extends JPanel{
    private final ProveedorService proveedorService = new ProveedorServiceImpl();

    // Componentes del Formulario
    private JTextField txtId, txtNombre, txtContacto, txtTelefono, txtEmail, txtDireccion, txtVideojuegos;
    private JButton btnGuardar;

    // Componentes de la Tabla
    private JTable tablaProveedores;
    private DefaultTableModel tableModel;

    public PanelProveedor() {
        setLayout(new BorderLayout(10, 10)); // Usamos BorderLayout para dividir en dos áreas

        // Inicializar el modelo de tabla
        String[] columnas = {"ID", "Nombre Empresa", "Contacto", "Teléfono", "Email", "Dirección", "Videojuegos (Códigos)"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacemos que las celdas de la tabla no sean editables
            }
        };
        tablaProveedores = new JTable(tableModel);

        // Crear la interfaz del panel
        add(crearFormulario(), BorderLayout.WEST); // Formulario a la izquierda
        add(new JScrollPane(tablaProveedores), BorderLayout.CENTER); // Tabla al centro

        // Cargar los datos iniciales
        cargarProveedores();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Proveedor"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y campos
        JLabel[] labels = {
                new JLabel("ID:"), new JLabel("Nombre Empresa:"), new JLabel("Persona Contacto:"),
                new JLabel("Teléfono:"), new JLabel("Email:"), new JLabel("Dirección:"),
                new JLabel("Códigos VJ (separados por coma):")
        };
        txtId = new JTextField(20);
        txtNombre = new JTextField(20);
        txtContacto = new JTextField(20);
        txtTelefono = new JTextField(20);
        txtEmail = new JTextField(20);
        txtDireccion = new JTextField(20);
        txtVideojuegos = new JTextField(20); // Para ingresar los códigos V001, V002, etc.

        JTextField[] fields = {txtId, txtNombre, txtContacto, txtTelefono, txtEmail, txtDireccion, txtVideojuegos};

        // Colocar componentes en el GridBagLayout
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; panel.add(labels[i], gbc);
            gbc.gridx = 1; panel.add(fields[i], gbc);
        }

        // Botón Guardar
        btnGuardar = new JButton("Guardar Proveedor");
        btnGuardar.addActionListener(this::guardarProveedor);
        gbc.gridx = 0; gbc.gridy = labels.length; gbc.gridwidth = 2;
        panel.add(btnGuardar, gbc);

        return panel;
    }

    private void cargarProveedores() {
        // 1. Limpiar la tabla
        tableModel.setRowCount(0);

        // 2. Obtener la lista de la DB
        List<Proveedor> proveedores = proveedorService.listar();

        // 3. Añadir cada proveedor a la tabla
        for (Proveedor p : proveedores) {
            // Convierte la lista de códigos de videojuegos a una cadena separada por comas para mostrarla en la tabla
            String codigosVJ = String.join(", ", p.getVideojuegos());

            tableModel.addRow(new Object[]{
                    p.getCodigo(), p.getNombre_empresa(), p.getContacto(), p.getTelefono(),
                    p.getCorreo(), p.getDireccion(), codigosVJ
            });
        }
    }

    private void guardarProveedor(ActionEvent e) {
        try {
            // Recoger datos
            String id = txtId.getText();
            String nombreEmpresa = txtNombre.getText();
            String nombreContacto = txtContacto.getText();
            String telefono = txtTelefono.getText();
            String email = txtEmail.getText();
            String direccion = txtDireccion.getText();

            // Procesar la cadena de videojuegos: "V001, V002, V003" -> List<String>
            String vjStr = txtVideojuegos.getText().trim();
            List<String> codigosVJ = Arrays.stream(vjStr.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());

            // 1. Validaciones básicas
            if (id.isEmpty() || nombreEmpresa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El ID y el Nombre de la empresa son obligatorios.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Crear el objeto
            Proveedor nuevoProveedor = new Proveedor(id, nombreEmpresa, nombreContacto, telefono, email, direccion, codigosVJ);

            // 3. Persistir (Guardar en MongoDB)
            proveedorService.save(nuevoProveedor);

            JOptionPane.showMessageDialog(this, "Proveedor guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // 4. Refrescar la tabla y limpiar campos
            cargarProveedores();
            limpiarCampos();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtContacto.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtDireccion.setText("");
        txtVideojuegos.setText("");
    }
}
