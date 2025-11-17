package org.evideojuego.panels.editado;

import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.service.ClienteService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ClienteEdicionDialog extends JDialog{
    private JTextField txtId, txtNombre, txtApellido, txtEdad, txtTelefono, txtEmail;
    private JButton btnGuardarCambios, btnCancelar;
    private Cliente clienteOriginal;
    private ClienteService clienteService;
    private boolean guardado = false;

    public boolean isGuardado() {
        return guardado;
    }
    public ClienteEdicionDialog(JFrame parent, Cliente cliente, ClienteService service) {
        super(parent, "Editar Cliente", true);
        this.clienteOriginal = cliente;
        this.clienteService = service;
        setSize(400, 350);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        cargarDatosCliente();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel[] labels = {
                new JLabel("ID:"), new JLabel("Nombre:"), new JLabel("Apellido:"),
                new JLabel("Edad:"), new JLabel("Teléfono:"), new JLabel("Email:")
        };
        txtId = new JTextField(20);
        txtId.setEditable(false);

        txtNombre = new JTextField(20);
        txtApellido = new JTextField(20);
        txtEdad = new JTextField(20);
        txtTelefono = new JTextField(20);
        txtEmail = new JTextField(20);

        JTextField[] fields = {txtId, txtNombre, txtApellido, txtEdad, txtTelefono, txtEmail};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; add(labels[i], gbc);
            gbc.gridx = 1; add(fields[i], gbc);
        }

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnGuardarCambios = new JButton("Guardar Cambios");
        btnGuardarCambios.addActionListener(this::guardarCambios);
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnGuardarCambios);

    }

    private void cargarDatosCliente() {
        if (clienteOriginal != null) {
            // Carga los datos del objeto Cliente pasado en el constructor a los JTextFields
            txtId.setText(String.valueOf(clienteOriginal.getId()));
            txtNombre.setText(clienteOriginal.getName());
            txtApellido.setText(clienteOriginal.getApellico());
            txtEdad.setText(String.valueOf(clienteOriginal.getEdad()));
            txtTelefono.setText(String.valueOf(clienteOriginal.getTelefono()));
            txtEmail.setText(clienteOriginal.getGmail());
        }
    }

    private void guardarCambios(ActionEvent e) {
        try {
            // 1. Recoger datos de los campos de texto
            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            int telefono = Integer.parseInt(txtTelefono.getText());
            String email = txtEmail.getText();

            // Validaciones básicas de campos
            if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos de texto son obligatorios.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Crear el objeto actualizado (usa la misma ID)
            Cliente clienteActualizado = new Cliente(id, nombre, apellido, edad, telefono, email);

            // 3. Llamar al servicio para actualizar en MongoDB
            clienteService.actualizar(clienteActualizado); // Usa el método 'actualizar' de tu servicio

            JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // 4. Marcar como guardado y cerrar
            this.guardado = true; // El flag isGuardado() devuelve true
            dispose();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: ID, Edad y Teléfono deben ser números válidos.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al actualizar el cliente: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }
}

