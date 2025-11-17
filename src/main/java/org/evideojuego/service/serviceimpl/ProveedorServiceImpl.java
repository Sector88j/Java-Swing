package org.evideojuego.service.serviceimpl;

import org.evideojuego.clases.articulos.Proveedor;
import org.evideojuego.repository.ProveedorRepository;
import org.evideojuego.service.ProveedorService;

import java.util.List;

public class ProveedorServiceImpl implements ProveedorService{
    private final ProveedorRepository repository;

    public ProveedorServiceImpl() {
        this.repository = new ProveedorRepository();
    }

    @Override
    public void registrar(Proveedor proveedor) {
        if (proveedor.getNombre_empresa() == null || proveedor.getNombre_empresa().isEmpty() ||
                proveedor.getContacto() == null || proveedor.getContacto().isEmpty() ||
                proveedor.getTelefono() == null || proveedor.getTelefono().isEmpty() ||
                proveedor.getCorreo() == null || proveedor.getCorreo().isEmpty() ||
                proveedor.getDireccion() == null || proveedor.getDireccion().isEmpty()) {
            throw new IllegalArgumentException("Los campos no pueden estar vacíos");
        }
        repository.save(proveedor);
    }

    @Override
    public List<Proveedor> listar() {
        return repository.findAll();
    }

    @Override
    public Proveedor buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo);
    }

    @Override
    public void actualizar(Proveedor proveedor) {
        repository.update(proveedor);
    }

    @Override
    public void eliminar(String codigo) {
        repository.delete(codigo);
    }

    @Override
    public void save(Proveedor proveedor) {
        repository.save(proveedor);

    }
}
