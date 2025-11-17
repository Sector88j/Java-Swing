package org.evideojuego.panels;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.service.EmpleadoService;
import org.evideojuego.service.serviceimpl.EmpleadoServiceImpl;

public class PanelEmpleado extends JPanel{

    private final EmpleadoService empleadoService = new EmpleadoServiceImpl();

    // Componentes del Formulario
    private JTextField txtCodigo, txtNombre, txtApellido, txtEdad, txtCargo, txtSalario;
    private JButton btnGuardar;

    // Componentes de la Tabla
    private JTable tablaClientes;
    private DefaultTableModel tableModel;

    public  PanelEmpleado() {
        setLayout(new BorderLayout(10, 10)); // Usamos BorderLayout para dividir en dos áreas

        // Inicializar el modelo de tabla
        String[] columnas = {"ID", "Nombre", "Apellido", "Edad", "Cargo", "Salario"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacemos que las celdas de la tabla no sean editables
            }
        };
        tablaClientes = new JTable(tableModel);

        // Crear la interfaz del panel
        add(crearFormulario(), BorderLayout.WEST); // Formulario a la izquierda
        add(new JScrollPane(tablaClientes), BorderLayout.CENTER); // Tabla al centro

        // Cargar los datos iniciales
        cargarEmpleados();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Cliente"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y campos
        JLabel[] labels = {
                new JLabel("Codiog:"), new JLabel("Nombre:"), new JLabel("Apellido:"),
                new JLabel("Edad:"), new JLabel("Cargo:"), new JLabel("Salario:")
        };
        txtCodigo = new JTextField(15);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtEdad = new JTextField(15);
        txtCargo = new JTextField(15);
        txtSalario = new JTextField(15);

        JTextField[] fields = {txtCodigo, txtNombre, txtApellido, txtEdad, txtCargo, txtSalario};

        // Colocar componentes en el GridBagLayout
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; panel.add(labels[i], gbc);
            gbc.gridx = 1; panel.add(fields[i], gbc);
        }

        // Botón Guardar
        btnGuardar = new JButton("Guardar Cliente");
        btnGuardar.addActionListener(this::guardarCliente);
        gbc.gridx = 0; gbc.gridy = labels.length; gbc.gridwidth = 2;
        panel.add(btnGuardar, gbc);

        return panel;
    }

    private void cargarEmpleados() {
        // 1. Limpiar la tabla
        tableModel.setRowCount(0);

        // 2. Obtener la lista de la DB
        List<Empleado> empleados = empleadoService.listar();

        // 3. Añadir cada cliente a la tabla
        for (Empleado e : empleados) {
            tableModel.addRow(new Object[]{
                    e.getCodigo(), e.getName(), e.getApellico(), e.getEdad(), e.getCargo(), e.getSalario()
            });
        }
    }

    private void guardarCliente(ActionEvent e) {
        try {
            // Recoger datos
            //int codigo = Integer.parseInt(txtCodigo.getText());
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            //int cargo = Integer.parseInt(txtCargo.getText());
            String cargo = txtCargo.getText();
            double salario = Double.parseDouble(txtSalario.getText());

            // 1. Crear el objeto
            Empleado nuevoEmpleado = new Empleado(codigo, nombre, apellido, edad, cargo, salario );

            // 2. Persistir (Guardar en MongoDB)
            empleadoService.save(nuevoEmpleado);

            JOptionPane.showMessageDialog(this, "Cliente guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // 3. Refrescar la tabla y limpiar campos
            cargarEmpleados();
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: ID, Edad y Teléfono deben ser números.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }

        private void limpiarCampos() {
            txtCodigo.setText("");
            txtNombre.setText("");
            txtApellido.setText("");
            txtEdad.setText("");
            txtCargo.setText("");
            txtSalario.setText("");
        }
}
