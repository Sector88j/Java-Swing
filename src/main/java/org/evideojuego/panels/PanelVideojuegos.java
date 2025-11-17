package org.evideojuego.panels;

import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.panels.editado.VideojuegoEdicionDialog;
import org.evideojuego.service.VideoJuegoService;
import org.evideojuego.service.serviceimpl.VideoJuegoServiceImpl;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class PanelVideojuegos extends JPanel {
    private final VideoJuegoService videojuegoService = new VideoJuegoServiceImpl();

    // Componentes del Formulario
    private JTextField txtCodigo, txtTitulo, txtPlataforma, txtGenero, txtAnio, txtPrecio, txtEstado;
    private JButton btnGuardar;
    private JButton btnEditar, btnEliminar;

    // Componentes de la Tabla
    private JTable tablaVideojuegos;
    private DefaultTableModel tableModel;

    public PanelVideojuegos() {
        setLayout(new BorderLayout(10, 10));

        // Inicializar el modelo de tabla
        String[] columnas = {"Código", "Título", "Plataforma", "Género", "Año", "Precio", "Estado"};
        tableModel = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaVideojuegos = new JTable(tableModel);

        // Crear la interfaz del panel
        add(crearFormulario(), BorderLayout.WEST);
        add(new JScrollPane(tablaVideojuegos), BorderLayout.CENTER);
        add(crearPanelBotonesTabla(), BorderLayout.SOUTH);

        // Cargar los datos iniciales
        cargarVideojuegos();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Registro de Videojuego"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y campos
        JLabel[] labels = {
                new JLabel("Código:"), new JLabel("Título:"), new JLabel("Plataforma:"),
                new JLabel("Género:"), new JLabel("Año:"), new JLabel("Precio:"), new JLabel("Estado:")
        };
        txtCodigo = new JTextField(15);
        txtTitulo = new JTextField(15);
        txtPlataforma = new JTextField(15);
        txtGenero = new JTextField(15);
        txtAnio = new JTextField(15);
        txtPrecio = new JTextField(15);
        txtEstado = new JTextField("disponible", 15); // Estado por defecto
        txtEstado.setEditable(false); // No se debe cambiar manualmente

        JTextField[] fields = {txtCodigo, txtTitulo, txtPlataforma, txtGenero, txtAnio, txtPrecio, txtEstado};

        // Colocar componentes en el GridBagLayout
        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; panel.add(labels[i], gbc);
            gbc.gridx = 1; panel.add(fields[i], gbc);
        }

        // Botón Guardar
        btnGuardar = new JButton("Guardar Videojuego");
        btnGuardar.addActionListener(this::guardarVideojuego);
        gbc.gridx = 0; gbc.gridy = labels.length; gbc.gridwidth = 2;
        panel.add(btnGuardar, gbc);

        return panel;
    }

    private JPanel crearPanelBotonesTabla() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT)); // Alineación a la derecha

        btnEditar = new JButton("Editar Videojuego");
        btnEditar.addActionListener(this::editarVideojuego);

        btnEliminar = new JButton("Eliminar Videojuego");
        btnEliminar.addActionListener(this::eliminarVideojuego);

        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);

        return panelBotones;
    }

    private void cargarVideojuegos() {
        // 1. Limpiar la tabla
        tableModel.setRowCount(0);

        // 2. Obtener la lista de la DB
        List<Videojuego> juegos = videojuegoService.listar();

        // 3. Añadir cada videojuego a la tabla
        for (Videojuego v : juegos) {
            tableModel.addRow(new Object[]{
                    v.getCodigo(), v.getTitulo(), v.getPlataforma(), v.getGenero(), v.getAnio(), v.getPrecio(), v.getEstado()
            });
        }
    }

    private void guardarVideojuego(ActionEvent e) {
        try {
            // Recoger datos
            String codigo = txtCodigo.getText();
            String titulo = txtTitulo.getText();
            String plataforma = txtPlataforma.getText();
            String genero = txtGenero.getText();
            int anio = Integer.parseInt(txtAnio.getText());
            double precio = Double.parseDouble(txtPrecio.getText());
            String estado = txtEstado.getText();

            // 1. Crear el objeto
            Videojuego nuevoJuego = new Videojuego(codigo, titulo, plataforma, genero, anio, precio, estado);

            // 2. Persistir (Guardar en MongoDB)
            videojuegoService.save(nuevoJuego);

            JOptionPane.showMessageDialog(this, "Videojuego guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // 3. Refrescar la tabla y limpiar campos
            cargarVideojuegos();
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: El Año y el Precio deben ser números.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtPlataforma.setText("");
        txtGenero.setText("");
        txtAnio.setText("");
        txtPrecio.setText("");
        // No limpiamos el estado (se mantiene "disponible")
    }

    // ************ LÓGICA DE BOTONES DE EDICIÓN Y ELIMINACIÓN ************

    private void editarVideojuego(ActionEvent e) {
        int filaSeleccionada = tablaVideojuegos.getSelectedRow();

        if (filaSeleccionada != -1) {
            // Obtener el ID/Código del videojuego de la tabla (asumiendo columna 0)
            String codigoVideojuego = tableModel.getValueAt(filaSeleccionada, 0).toString();

            // Buscar el videojuego completo por su código (necesitarás este método en tu servicio)
            Videojuego vjParaEditar = videojuegoService.buscarPorCodigo(codigoVideojuego);

            if (vjParaEditar != null) {
                // Abrir el diálogo de edición
                VideojuegoEdicionDialog dialog = new VideojuegoEdicionDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(this), // Parent Frame
                        vjParaEditar,
                        videojuegoService
                );
                dialog.setVisible(true);

                // Si se hizo alguna modificación y se guardó, recargar la tabla
                if (dialog.isGuardado()) {
                    cargarVideojuegos();
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró el videojuego para editar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un videojuego de la tabla para editar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarVideojuego(ActionEvent e) {
        int filaSeleccionada = tablaVideojuegos.getSelectedRow();

        if (filaSeleccionada != -1) {
            String codigoVideojuego = tableModel.getValueAt(filaSeleccionada, 0).toString(); // Columna 0 es el Código

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de que quieres eliminar el videojuego con código: " + codigoVideojuego + "?",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    videojuegoService.eliminar(codigoVideojuego); // Necesitarás este método en tu servicio
                    JOptionPane.showMessageDialog(this, "Videojuego eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    cargarVideojuegos(); // Refrescar la tabla
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error al eliminar el videojuego: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un videojuego de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }
}
