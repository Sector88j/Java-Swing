package org.evideojuego.panels.editado;

import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.service.VideoJuegoService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class VideojuegoEdicionDialog extends JDialog{
    private JTextField txtCodigo, txtTitulo, txtPlataforma, txtGenero, txtAnio, txtPrecio, txtEstado;
    private JButton btnGuardarCambios, btnCancelar;
    private Videojuego videojuegoOriginal;
    private VideoJuegoService videojuegoService;
    private boolean guardado = false; // Para saber si se guardaron cambios

    public VideojuegoEdicionDialog(JFrame parent, Videojuego videojuego, VideoJuegoService service) {
        super(parent, "Editar Videojuego", true); // 'true' para que sea modal
        this.videojuegoOriginal = videojuego;
        this.videojuegoService = service;
        setSize(400, 350);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        cargarDatosVideojuego();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Componentes del formulario de edición
        JLabel[] labels = {
                new JLabel("Código:"), new JLabel("Título:"), new JLabel("Plataforma:"),
                new JLabel("Género:"), new JLabel("Año:"), new JLabel("Precio:"), new JLabel("Estado:")
        };
        txtCodigo = new JTextField(20);
        txtCodigo.setEditable(false); // El código no se debe editar

        txtTitulo = new JTextField(20);
        txtPlataforma = new JTextField(20);
        txtGenero = new JTextField(20);
        txtAnio = new JTextField(20);
        txtPrecio = new JTextField(20);
        txtEstado = new JTextField(20); // Estado puede ser editable o no según tu lógica de negocio

        JTextField[] fields = {txtCodigo, txtTitulo, txtPlataforma, txtGenero, txtAnio, txtPrecio, txtEstado};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; add(labels[i], gbc);
            gbc.gridx = 1; add(fields[i], gbc);
        }

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnGuardarCambios = new JButton("Guardar Cambios");
        btnGuardarCambios.addActionListener(this::guardarCambios);
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose()); // Cierra el diálogo

        panelBotones.add(btnGuardarCambios);
        panelBotones.add(btnCancelar);

        gbc.gridx = 0; gbc.gridy = labels.length; gbc.gridwidth = 2;
        add(panelBotones, gbc);
    }

    private void cargarDatosVideojuego() {
        if (videojuegoOriginal != null) {
            txtCodigo.setText(videojuegoOriginal.getCodigo());
            txtTitulo.setText(videojuegoOriginal.getTitulo());
            txtPlataforma.setText(videojuegoOriginal.getPlataforma());
            txtGenero.setText(videojuegoOriginal.getGenero());
            txtAnio.setText(String.valueOf(videojuegoOriginal.getAnio()));
            txtPrecio.setText(String.valueOf(videojuegoOriginal.getPrecio()));
            txtEstado.setText(videojuegoOriginal.getEstado());
        }
    }

    private void guardarCambios(ActionEvent e) {
        try {
            // Recoger los datos modificados
            String codigo = txtCodigo.getText(); // El código no se edita
            String titulo = txtTitulo.getText();
            String plataforma = txtPlataforma.getText();
            String genero = txtGenero.getText();
            int anio = Integer.parseInt(txtAnio.getText());
            double precio = Double.parseDouble(txtPrecio.getText());
            String estado = txtEstado.getText();

            // Validaciones básicas
            if (titulo.isEmpty() || plataforma.isEmpty() || genero.isEmpty() || estado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Crear un nuevo objeto Videojuego con los datos actualizados
            Videojuego videojuegoActualizado = new Videojuego(codigo, titulo, plataforma, genero, anio, precio, estado);

            // Llamar al servicio para actualizar
            videojuegoService.actualizar(videojuegoActualizado); // Necesitarás implementar este método en VideoJuegoService

            JOptionPane.showMessageDialog(this, "Videojuego actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            guardado = true; // Indicar que se guardaron cambios
            dispose(); // Cerrar el diálogo

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error: El Año y el Precio deben ser números válidos.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al actualizar el videojuego: " + ex.getMessage(), "Error de DB", JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isGuardado() {
        return guardado;
    }
}
