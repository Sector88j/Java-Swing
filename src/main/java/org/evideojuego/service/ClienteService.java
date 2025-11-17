package org.evideojuego.service;

import org.evideojuego.clases.personas.Cliente;

import java.util.List;

public interface ClienteService {
    void registrar(Cliente cliente);
    List<Cliente> listar();
    Cliente buscarPorId(int id);
    void actualizar(Cliente cliente);
    void eliminar(int id);

    void save(Cliente cliente);
    List<Cliente> buscar(String criterio);
}
