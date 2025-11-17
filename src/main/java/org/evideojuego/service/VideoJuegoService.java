package org.evideojuego.service;

import org.evideojuego.clases.articulos.Videojuego;

import java.util.List;

public interface VideoJuegoService {
    void registrar(Videojuego videojuego);
    List<Videojuego> listar();
    Videojuego buscarPorCodigo(String codigo);
    void actualizar(Videojuego videojuego);
    void eliminar(String codigo);

    void save(Videojuego videojuego);
}
