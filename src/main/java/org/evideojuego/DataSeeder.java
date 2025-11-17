package org.evideojuego;

import org.evideojuego.clases.articulos.Proveedor;
import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.clases.personas.Empleado;
import org.evideojuego.repository.ClienteRepository;
import org.evideojuego.repository.EmpleadoRepository;
import org.evideojuego.repository.ProveedorRepository;
import org.evideojuego.repository.VideojuegoRepository;

import java.util.Arrays;
//Ingeniero si ve esto es solo para pruebs basicas nada mas no lo ejecute ya que si no le duplicara todo

public class DataSeeder {
    public static void main(String[] args) {
        // Repositorios
        ClienteRepository clienteRepo = new ClienteRepository();
        EmpleadoRepository empleadoRepo = new EmpleadoRepository();
        VideojuegoRepository videojuegoRepo = new VideojuegoRepository();
        ProveedorRepository proveedorRepo = new ProveedorRepository();

        // Clientes de prueba
        clienteRepo.save(new Cliente(1, "Juan", "Perez", 25, 123456789, "juan@mail.com"));
        clienteRepo.save(new Cliente(2, "Ana", "Lopez", 30, 987654321, "ana@mail.com"));

        // Empleados de prueba
        empleadoRepo.save(new Empleado("E001", "Carlos", "Gomez", 28, "Cajero", 1500.0));
        empleadoRepo.save(new Empleado("E002", "Maria", "Fernandez", 32, "Administrador", 2000.0));

        // Videojuegos de prueba
        videojuegoRepo.save(new Videojuego("V001", "FIFA 23", "PS5", "Deportes", 2023, 60.0, "disponible"));
        videojuegoRepo.save(new Videojuego("V002", "Zelda BOTW", "Switch", "Aventura", 2017, 50.0, "disponible"));

        // Proveedores de prueba
        Proveedor p = new Proveedor(
                "P001",
                "Play station Company",
                "Pedro",
                "555-1234",
                "contacto@vj.com",
                "Calle Falsa 123",
                Arrays.asList("V001")
        );
        proveedorRepo.save(p);
        Proveedor p1 = new Proveedor(
                "P002",
                "Nintendo Company",
                "Yunjei",
                "859-854-845-84564",
                "nintendoCompany@gmail.ocm",
                "Japon",
                Arrays.asList("V002")
        );

        System.out.println("Datos de prueba insertados correctamente!");
    }
}
