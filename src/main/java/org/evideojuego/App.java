package org.evideojuego;

import org.evideojuego.frames.LoginFrame;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });


        // Crear un videojuego
        //Videojuego v = new Videojuego("001", "FIFA 2025", "PS5", "Deportes", 2025, 59.99, "Disponible");

        // Guardarlo en la DB
        //VideojuegoRepository repo = new VideojuegoRepository();
        //repo.save(v);

        // Listar todos
        //for (Videojuego juego : repo.findAll()) {
          //  System.out.println(juego.getTitulo());
        //}

        // Cerrar la conexión al final
        //MongoDBConnection.close();
    }
        //System.out.printl("Hello world!");

}