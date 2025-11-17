package org.evideojuego.service.serviceimpl;

import com.mongodb.lang.NonNull;
import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.repository.VideojuegoRepository;
import org.evideojuego.service.VideoJuegoService;

import java.util.List;

public class VideoJuegoServiceImpl implements VideoJuegoService {
    private final VideojuegoRepository repository;

    // Inicialización correcta
    public VideoJuegoServiceImpl() {
        this.repository = new VideojuegoRepository();
    }

    @Override
    public void registrar(Videojuego videojuego) {
        repository.save(videojuego);
    }

    @Override
    public List<Videojuego> listar() {
        return repository.findAll();
    }

    @Override
    public Videojuego buscarPorCodigo(String codigo) {
        return repository.findByCodigo(codigo);
    }

    @Override
    public void actualizar(Videojuego videojuego) {
        repository.update(videojuego);
    }

    @Override
    public void eliminar(String codigo) {
        repository.delete(codigo);
    }

    @Override
    public void save(Videojuego videojuego) {
        repository.save(videojuego);
    }
}
