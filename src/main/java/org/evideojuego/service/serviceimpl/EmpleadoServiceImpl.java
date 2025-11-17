package org.evideojuego.service.serviceimpl;

import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.repository.EmpleadoRepository;
import org.evideojuego.service.EmpleadoService;

import java.util.List;

public class EmpleadoServiceImpl implements EmpleadoService {
    private final EmpleadoRepository repository;

    public EmpleadoServiceImpl() {
        this.repository = new EmpleadoRepository();
    }

    @Override
    public void registrar(Empleado empleado) {
        if (empleado.getName() == null || empleado.getName().isEmpty() ||
                empleado.getApellico() == null || empleado.getApellico().isEmpty() ||
                empleado.getCargo() == null || empleado.getCargo().isEmpty() ||
                empleado.getSalario() < 0) {
            throw new IllegalArgumentException("Los campos no pueden estar vacíos y el salario debe ser positivo");
        }
        repository.save(empleado);
    }

    @Override
    public List<Empleado> listar() {
        return repository.findAll();
    }

    @Override
    public Empleado buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo);
    }

    @Override
    public void actualizar(Empleado empleado) {
        repository.update(empleado);
    }

    @Override
    public void eliminar(String codigo) {
        repository.delete(codigo);
    }

    @Override
    public void save(Empleado empleado) {
        repository.save(empleado);
    }
}
