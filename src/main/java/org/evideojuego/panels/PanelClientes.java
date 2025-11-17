package org.evideojuego.panels;

import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.panels.editado.ClienteEdicionDialog;
import org.evideojuego.service.ClienteService;
import org.evideojuego.service.serviceimpl.ClienteServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PanelClientes extends JPanel{
    private final ClienteService clienteService = new ClienteServiceImpl();

    // Componentes del Formulario
    private JTextField txtId, txtNombre, txtApellido, txtEdad, txtTelefono, txtEmail;
    private JButton btnGuardar;

    // Componentes de la Tabla
    private JTable tablaClientes;
    private DefaultTableModel tableModel;

    private JTextField txtBusquedaCliente;
    private JButton btnBuscarCliente, btnEditarCliente, btnEliminarCliente;
    public  PanelClientes() {
        setLayout(new BorderLayout(10, 10)); // Usamos BorderLayout para dividir en dos áreas

        // Inicializar el modelo de tabla
        String[] columnas = {"ID", "Nombre", "Apellido", "Edad", "Teléfono", "Email"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacemos que las celdas de la tabla no sean editables
            }
        };
        tablaClientes = new JTable(tableModel);

        // Crear la interfaz del panel
        add(crearFormulario(), BorderLayout.WEST); // Formulario a la izquierda
        // MODIFICACIÓN 1: Usar el panel con búsqueda en el centro
        add(crearPanelTablaConBusqueda(), BorderLayout.CENTER);

        // ? MODIFICACIÓN 2: ¡AÑADIR EL PANEL DE BOTONES AL SUR!
        add(crearPanelBotonesTabla(), BorderLayout.SOUTH);
        add(new JScrollPane(tablaClientes), BorderLayout.CENTER); // Tabla al centro

        // Cargar los datos iniciales
        cargarClientes();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Cliente"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y campos
        JLabel[] labels = {
                new JLabel("ID:"), new JLabel("Nombre:"), new JLabel("Apellido:"),
                new JLabel("Edad:"), new JLabel("Teléfono:"), new JLabel("Email:")
        };
        txtId = new JTextField(15);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtEdad = new JTextField(15);
        txtTelefono = new JTextField(15);
        txtEmail = new JTextField(15);

        JTextField[] fields = {txtId, txtNombre, txtApellido, txtEdad, txtTelefono, txtEmail};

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
    // ************ NUEVO MÉTODO: PANEL DE TABLA CON BÚSQUEDA ************
    private JPanel crearPanelTablaConBusqueda() {
        JPanel panel = new JPanel(new BorderLayout());

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBusquedaCliente = new JTextField(20);
        btnBuscarCliente = new JButton("Buscar Cliente");
        btnBuscarCliente.addActionListener(this::buscarClientes);

        panelBusqueda.add(new JLabel("Buscar por Nombre/ID/Email:"));
        panelBusqueda.add(txtBusquedaCliente);
        panelBusqueda.add(btnBuscarCliente);

        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaClientes), BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotonesTabla() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        btnEditarCliente = new JButton("Editar Cliente");
        btnEditarCliente.addActionListener(this::editarCliente);

        btnEliminarCliente = new JButton("Eliminar Cliente");
        btnEliminarCliente.addActionListener(this::eliminarCliente);

        panelBotones.add(btnEditarCliente);
        panelBotones.add(btnEliminarCliente);

        return panelBotones;
    }

    private void cargarClientes() {
        // 1. Limpiar la tabla
        tableModel.setRowCount(0);

        // 2. Obtener la lista de la DB
        List<Cliente> clientes = clienteService.listar();

        // 3. Añadir cada cliente a la tabla
        for (Cliente c : clientes) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getName(), c.getApellico(), c.getEdad(), c.getTelefono(), c.getGmail()
            });
        }
    }

    // MÉTODO 2: Carga SOLO los clientes filtrados (con argumento List<Cliente>)
    private void cargarClientes(List<Cliente> clientesFiltrados) {
        // 1. Limpiar la tabla
        tableModel.setRowCount(0);

        // 2. Añadir solo los clientes filtrados a la tabla
        for (Cliente c : clientesFiltrados) {
            tableModel.addRow(new Object[]{
                    c.getId(), c.getName(), c.getApellico(), c.getEdad(), c.getTelefono(), c.getGmail()
            });
        }
    }

    private void guardarCliente(ActionEvent e) {
        try {
            // Recoger datos
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            int telefono = Integer.parseInt(txtTelefono.getText());
            String email = txtEmail.getText();

            // 1. Crear el objeto
            Cliente nuevoCliente = new Cliente(id, nombre, apellido, edad, telefono, email);

            // 2. Persistir (Guardar en MongoDB)
            clienteService.save(nuevoCliente);

            JOptionPane.showMessageDialog(this, "Cliente guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // 3. Refrescar la tabla y limpiar campos
            cargarClientes();
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: ID, Edad y Teléfono deben ser números.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
    }

    private void buscarClientes(ActionEvent e) {
        String criterioBusqueda = txtBusquedaCliente.getText().trim();

        if (criterioBusqueda.isEmpty()) {
            cargarClientes(); // Si el campo está vacío, mostrar todos
        } else {
            // Necesitarás un método 'buscar' en tu ClienteService
            List<Cliente> resultados = clienteService.buscar(criterioBusqueda);
            cargarClientes(resultados);
        }
    }

    private void editarCliente(ActionEvent e) {
        int filaSeleccionada = tablaClientes.getSelectedRow();

        if (filaSeleccionada != -1) {
            int idCliente = (int) tableModel.getValueAt(filaSeleccionada, 0); // Columna 0 es el ID

            // Buscar el cliente completo por su ID
            Cliente clienteParaEditar = clienteService.buscarPorId(idCliente); // Necesitas este método

            if (clienteParaEditar != null) {
                ClienteEdicionDialog dialog = new ClienteEdicionDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(this),
                        clienteParaEditar,
                        clienteService
                );
                dialog.setVisible(true);

                if (dialog.isGuardado()) {
                    cargarClientes(); // Recargar todos los clientes
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el cliente para editar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla para editar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarCliente(ActionEvent e) {
        int filaSeleccionada = tablaClientes.getSelectedRow();

        if (filaSeleccionada != -1) {
            int idCliente = (int) tableModel.getValueAt(filaSeleccionada, 0); // Columna 0 es el ID

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de que quieres eliminar el cliente con ID: " + idCliente + "?",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    clienteService.eliminar(idCliente); // Necesitarás este método en tu servicio
                    JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    cargarClientes(); // Refrescar la tabla
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error al eliminar el cliente: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
}
