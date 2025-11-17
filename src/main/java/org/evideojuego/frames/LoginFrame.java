package org.evideojuego.frames;

import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.repository.EmpleadoRepository;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {
    private JTextField txtCodigo;
    private JPasswordField txtPassword; // por si luego agregas una contraseña
    private JButton btnLogin;

    private EmpleadoRepository empleadoRepo = new EmpleadoRepository();

    public LoginFrame() {
        setTitle("Login - Tienda de Videojuegos");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(new Color(45, 45, 45));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //Titulos
        JLabel lblTitulo = new JLabel("Inicio de Sesión", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        //ingresa codigo de empleado
        JLabel lblCodigo = new JLabel("Código Empleado:");
        lblCodigo.setForeground(Color.WHITE);
        gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(lblCodigo, gbc);

        txtCodigo = new JTextField();
        gbc.gridx = 1;
        panel.add(txtCodigo, gbc);

        /*JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setForeground(Color.WHITE);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblPass, gbc);*/

        txtPassword = new JPasswordField();
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        btnLogin = new JButton("Ingresar");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnLogin, gbc);

        btnLogin.addActionListener(this::loginAction);

        add(panel);
    }

    private void loginAction(ActionEvent e) {
        String codigo = txtCodigo.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el código del empleado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Buscar empleado
        Empleado emp = empleadoRepo.findByCodigo(codigo);

        if (emp != null) {
            //Si aún no tienes campo contraseña, lo omitimos
            // Luego puedes agregar "password" al modelo Empleado
            JOptionPane.showMessageDialog(this, "Bienvenido, " + emp.getName() + "!");
            new MainFrame(emp).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Empleado no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
