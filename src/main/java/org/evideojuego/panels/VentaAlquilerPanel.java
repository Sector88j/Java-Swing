package org.evideojuego.panels;

import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.clases.Transaccion;
import org.evideojuego.service.VideoJuegoService;
import org.evideojuego.service.ClienteService;
import org.evideojuego.service.serviceimpl.ClienteServiceImpl;
import org.evideojuego.service.serviceimpl.VideoJuegoServiceImpl;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.util.List;
import org.evideojuego.service.TransaccionService;
import org.evideojuego.service.serviceimpl.TransaccionServiceImpl;

public class VentaAlquilerPanel extends JPanel {

    private Empleado empleadoLogueado;

    private JComboBox<Cliente> comboClientes;
    private JComboBox<Videojuego> comboVideojuegos;
    private JComboBox<String> comboOperacion;
    private JSpinner fechaAlquilerSpinner;
    private JSpinner fechaDevolucionSpinner;
    private JTextField txtMonto;

    private JButton btnRegistrar;

    private ClienteService clienteService = new ClienteServiceImpl();
    private VideoJuegoService videoJuegoService = new VideoJuegoServiceImpl();
    private TransaccionService transaccionService = new TransaccionServiceImpl();
    
    public VentaAlquilerPanel(Empleado empleado) {
        this.empleadoLogueado = empleado;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- CLIENTES ---
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Cliente:"), gbc);
        comboClientes = new JComboBox<>();
        gbc.gridx = 1;
        add(comboClientes, gbc);

        // --- VIDEOJUEGOS ---
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Videojuego:"), gbc);
        comboVideojuegos = new JComboBox<>();
        gbc.gridx = 1;
        add(comboVideojuegos, gbc);

        // --- TIPO OPERACION ---
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Tipo Operación:"), gbc);
        comboOperacion = new JComboBox<>(new String[]{"Alquiler", "Venta"});
        gbc.gridx = 1;
        add(comboOperacion, gbc);

        // --- FECHAS ---
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Fecha Alquiler:"), gbc);
        fechaAlquilerSpinner = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        add(fechaAlquilerSpinner, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Fecha Devolución:"), gbc);
        fechaDevolucionSpinner = new JSpinner(new SpinnerDateModel());
        gbc.gridx = 1;
        add(fechaDevolucionSpinner, gbc);

        // --- MONTO ---
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Monto Total:"), gbc);
        txtMonto = new JTextField();
        txtMonto.setEditable(false);
        gbc.gridx = 1;
        add(txtMonto, gbc);

        // --- BOTON REGISTRAR ---
        btnRegistrar = new JButton("Registrar");
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        add(btnRegistrar, gbc);

        btnRegistrar.addActionListener(this::registrarOperacion);

        // Cargar datos iniciales
        loadData();
    }


    private void loadData() {
        // Clientes
        comboClientes.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente c) {
                    setText(c.getName() + " " + c.getApellico()); // Mostrar nombre + apellido
                }
                return this;
            }
        });

             // Videojuegos
            comboVideojuegos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Videojuego v) {
                    setText(v.getTitulo()); // Mostrar solo el título
                }
                return this;
            }
        });

        comboClientes.removeAllItems();
        List<Cliente> listaClientes = clienteService.listar();
        for (Cliente c : listaClientes) {
            comboClientes.addItem(c);
        }

        comboVideojuegos.removeAllItems();
        List<Videojuego> juegos = videoJuegoService.listar();
        for (Videojuego v : juegos) {
            comboVideojuegos.addItem(v);
        }

        // Cuando se cambia el tipo de operación o videojuego, recalcular monto
        comboOperacion.addActionListener(e -> calcularMonto());
        comboVideojuegos.addActionListener(e -> calcularMonto());
    }

    private void calcularMonto() {
        Videojuego v = (Videojuego) comboVideojuegos.getSelectedItem();
        String tipo = (String) comboOperacion.getSelectedItem();
        if (v == null || tipo == null) {
            txtMonto.setText("");
            return;
        }

        if (tipo.equalsIgnoreCase("Alquiler")) {
            // Diferencia de días
            LocalDate inicio = LocalDate.now(); // simplificado para ejemplo
            LocalDate fin = inicio.plusDays(3); // ejemplo 3 días
            long dias = fin.toEpochDay() - inicio.toEpochDay();
            txtMonto.setText(String.valueOf(dias * v.getPrecio()));
        } else {
            txtMonto.setText(String.valueOf(v.getPrecio()));
        }
    }

    private void registrarOperacion(ActionEvent e) {
        Cliente cliente = (Cliente) comboClientes.getSelectedItem();
        Videojuego v = (Videojuego) comboVideojuegos.getSelectedItem();
        String tipo = (String) comboOperacion.getSelectedItem();

        if (cliente == null || v == null || tipo == null) {
            JOptionPane.showMessageDialog(this, "Seleccione todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String montoStr = txtMonto.getText().trim();
        if (montoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double monto;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Crear transacción
        Transaccion t = new Transaccion(
                // El id null es correcto si lo generas en MongoDB
                null,                               // id de la transacción
                String.valueOf(cliente.getId()),    // clienteId
                v.getCodigo(),                      // videojuegoCodigo
                empleadoLogueado.getCodigo(),       // empleadoCodigo
                tipo,                               // tipoOperacion
                LocalDate.now(),                    // fecha
                LocalDate.now().plusDays(3),        // fechaDevolucion (Ajusta la lógica de días según tu necesidad)
                monto
        );

        // --- COMIENZA LA SECCIÓN CORREGIDA DE PERSISTENCIA ---
        try {
            // LÍNEA CRÍTICA: Llama al servicio para guardar en MongoDB (y actualiza el videojuego)
            transaccionService.registrarTransaccion(t);
            JOptionPane.showMessageDialog(this, "Operación registrada correctamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            loadData();

        } catch (Exception ex) {
            // Manejo de error si falla la conexión o el guardado
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    } // Cierra el método registrarOperacion


    // Actualizar estado videojuego
        /*if (tipo.equalsIgnoreCase("Alquiler")) {
            v.setEstado("Alquilado");
        } else {
            v.setEstado("Vendido");
        }*/
        // Crear transacción
        /*Transaccion t = new Transaccion(
                
                null,                        // id de la transacción
                String.valueOf(cliente.getId()), // clienteId
                v.getCodigo(),               // videojuegoCodigo
                empleadoLogueado.getCodigo(),// empleadoCodigo
                tipo,                        // tipoOperacion
                LocalDate.now(),             // fecha
                LocalDate.now().plusDays(3), // fechaDevolucion
                monto
        );

        JOptionPane.showMessageDialog(this, "Operación registrada correctamente!");*/
        
        // Nuevo código con la llamada al servicio:
        // Crear transacción

        
    // Cierra el método registrarOperacion

}
