package org.evideojuego.service;

import org.evideojuego.clases.Transaccion;

import java.util.List;

public interface TransaccionService {
    void registrarTransaccion(Transaccion transaccion);
    List<Transaccion> listar();
}
