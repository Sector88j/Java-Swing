package org.evideojuego.service.serviceimpl;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.evideojuego.clases.personas.Cliente;
import org.evideojuego.repository.ClienteRepository;
import org.evideojuego.service.ClienteService;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class ClienteServiceImpl implements ClienteService {

    private ClienteRepository repository;

    public ClienteServiceImpl() {
        this.repository = new ClienteRepository();
    }

    @Override
    public void registrar(Cliente cliente) {
        if (cliente.getName() == null || cliente.getName().isEmpty() ||
                cliente.getApellico() == null || cliente.getApellico().isEmpty()) {
            throw new IllegalArgumentException("Los campos no pueden estar vacíos");
        }
        repository.save(cliente);
    }

    @Override
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @Override
    public Cliente buscarPorId(int id) {
        return repository.findById(id);
    }

    @Override
    public void actualizar(Cliente cliente) {
        repository.update(cliente);
    }

    @Override
    public void eliminar(int id) {
        repository.delete(id);
    }

    @Override
    public void save(Cliente cliente){repository.save(cliente);}

    @Override
    public List<Cliente> buscar(String criterio) {
        MongoCollection<Document> collection = getCollection();
        List<Cliente> clientesEncontrados = new ArrayList<>();

        Pattern pattern = Pattern.compile(".*" + Pattern.quote(criterio) + ".*", Pattern.CASE_INSENSITIVE);

        Document filtroBusqueda = new Document("$or", List.of(
                // Buscar en Nombre
                Filters.regex("name", pattern),
                // Buscar en Apellido
                Filters.regex("apellico", pattern),
                // Buscar en Email
                Filters.regex("gmail", pattern),
                Filters.regex("id", pattern)
        ));

        // 2. Ejecutar la consulta
        collection.find(filtroBusqueda).into(new ArrayList<>()).forEach(doc -> {
            clientesEncontrados.add(mapDocumentToCliente(doc));
        });

        return clientesEncontrados;
    }
    private Cliente mapDocumentToCliente(Document doc) {
        // Ajusta los nombres de los campos ('name', 'apellico', etc.) a como están en tu DB
        return new Cliente(
                doc.getInteger("id"),
                doc.getString("name"),
                doc.getString("apellico"),
                doc.getInteger("edad"),
                doc.getInteger("telefono"),
                doc.getString("gmail")
        );
    }

    private MongoCollection<Document> getCollection() {
        return null; // Reemplaza esto con tu lógica real
    }
}

