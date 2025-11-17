package org.evideojuego.service;

import org.evideojuego.clases.personas.Empleado;

import java.util.List;

public interface EmpleadoService {
    void registrar(Empleado empleado);
    List<Empleado> listar();
    Empleado buscarPorCodigo(String codigo);
    void actualizar(Empleado empleado);
    void eliminar(String codigo);

    void save(Empleado empleado);
}
