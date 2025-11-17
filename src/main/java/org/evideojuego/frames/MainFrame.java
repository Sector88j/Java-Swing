package org.evideojuego.frames;

import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.panels.PanelClientes;
import org.evideojuego.panels.PanelProveedor;
import org.evideojuego.panels.PanelVideojuegos;
import org.evideojuego.panels.VentaAlquilerPanel;
import org.evideojuego.service.ClienteService;
import org.evideojuego.service.VideoJuegoService;
import org.evideojuego.service.serviceimpl.ClienteServiceImpl;
import org.evideojuego.service.serviceimpl.VideoJuegoServiceImpl;

import javax.swing.*;
import java.awt.*;
import org.evideojuego.panels.PanelEmpleado;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private Empleado empleadoLogueado;


    public MainFrame(Empleado empleado) {
        this.empleadoLogueado = empleado;

        setTitle("Tienda de Videojuegos - Bienvenido " + empleado.getName());
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        // Tabs
        tabbedPane.addTab("Inicio", crearPanelInicio());
        tabbedPane.addTab("Clientes", new PanelClientes()/*crearPanelClientes()*/);
        tabbedPane.addTab("Videojuegos", new PanelVideojuegos()/*crearPanelVideojuegos()*/);
        tabbedPane.addTab("Ventas / Alquileres", new VentaAlquilerPanel(empleado));
        tabbedPane.addTab("Provvedores", new PanelProveedor());
        tabbedPane.addTab("Empleados", new PanelEmpleado() );

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel(
                "<html><center><h1>Sistema de Tienda de Videojuegos</h1>" +
                        "<p>Usuario actual: " + empleadoLogueado.getName() + "</p></center></html>",
                SwingConstants.CENTER
        );
        panel.add(lbl, BorderLayout.CENTER);
        return panel;
    }

    /*private JPanel crearPanelClientes() {
        JPanel panel = new JPanel(new BorderLayout());

        ClienteService clienteService = new ClienteServiceImpl(); // tu implementación
        java.util.List<Cliente> clientes = clienteService.listar();

        DefaultListModel<String> model = new DefaultListModel<>();
        for (Cliente c : clientes) {
            model.addElement(c.getId() + " - " + c.getName() + " " + c.getApellico());
        }

        JList<String> list = new JList<>(model);
        JScrollPane scroll = new JScrollPane(list);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }*/

    /*private JPanel crearPanelVideojuegos() {
        JPanel panel = new JPanel(new BorderLayout());

        VideoJuegoService videojuegoService = new VideoJuegoServiceImpl(); // tu implementación
        java.util.List<Videojuego> juegos = videojuegoService.listar();

        DefaultListModel<String> model = new DefaultListModel<>();
        for (Videojuego v : juegos) {
            model.addElement(v.getCodigo() + " - " + v.getTitulo() + " (" + v.getPlataforma() + ")");
        }

        JList<String> list = new JList<>(model);
        JScrollPane scroll = new JScrollPane(list);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }*/
}
