package org.evideojuego.service;

import org.evideojuego.clases.articulos.Proveedor;

import java.util.List;

public interface ProveedorService {
    void registrar(Proveedor proveedor);
    List<Proveedor> listar();
    Proveedor buscarPorCodigo(String codigo);
    void actualizar(Proveedor proveedor);
    void eliminar(String codigo);

    void save(Proveedor proveedor);
}
