package org.evideojuego.service.serviceimpl;

import org.evideojuego.clases.Transaccion;
import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.repository.TransaccionRepository;
import org.evideojuego.repository.VideojuegoRepository;
import org.evideojuego.service.TransaccionService;

import java.time.DayOfWeek;
//import java.time.temporal.Ch;

import java.util.Date;
import java.util.List;
import java.util.zip.DataFormatException;

public class TransaccionServiceImpl implements TransaccionService {
    private final TransaccionRepository repo = new TransaccionRepository();
    private final VideojuegoRepository videojuegoRepo = new VideojuegoRepository();

    @Override
    public void registrarTransaccion(Transaccion transaccion) {
        repo.save(transaccion);

        // Actualizar estado del videojuego según tipo de operación
        Videojuego v = videojuegoRepo.findByCodigo(transaccion.getVideojuegoCodigo());
        if (v != null) {
            if (transaccion.getTipoOperacion().equalsIgnoreCase("alquiler")) {
                v.setEstado("alquilado");
                //long dias = .DAYS.between(transaccion.getFecha(), transaccion.getFechaDevolucion());
                //transaccion.setMontoTotal(dias * v.getPrecio());
            } else if (transaccion.getTipoOperacion().equalsIgnoreCase("venta")) {
                v.setEstado("vendido");
                transaccion.setMontoTotal(v.getPrecio());
            }
            videojuegoRepo.update(v);
        }
    }

    @Override
    public List<Transaccion> listar() {
        return repo.findAll();
    }

    // Método extra para procesar devoluciones
    public void registrarDevolucion(String codigoVideojuego) {
        Videojuego v = videojuegoRepo.findByCodigo(codigoVideojuego);
        if (v != null && v.getEstado().equalsIgnoreCase("alquilado")) {
            v.setEstado("disponible");
            videojuegoRepo.update(v);
        }
    }
}
