package org.evideojuego.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.evideojuego.conection.MongoDBConnection;
import org.evideojuego.clases.personas.Cliente;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ClienteRepository {

    private MongoCollection<Document> collection;

    public ClienteRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("clientes");
    }

    public void save(Cliente cliente) {
        Document doc = new Document("id", cliente.getId())
                .append("name", cliente.getName())
                .append("apellico", cliente.getApellico())
                .append("edad", cliente.getEdad())
                .append("telefono", cliente.getTelefono())
                .append("gmail", cliente.getGmail());
        collection.insertOne(doc);
    }

    public List<Cliente> findAll() {
        List<Cliente> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(documentToCliente(doc));
        }
        return list;
    }

    public Cliente findById(int id) {
        Document doc = collection.find(eq("id", id)).first();
        return (doc != null) ? documentToCliente(doc) : null;
    }

    public void update(Cliente cliente) {
        Document updateDoc = new Document("$set", new Document("name", cliente.getName())
                .append("apellico", cliente.getApellico())
                .append("edad", cliente.getEdad())
                .append("telefono", cliente.getTelefono())
                .append("gmail", cliente.getGmail()));
        collection.updateOne(eq("id", cliente.getId()), updateDoc);
    }

    public void delete(int id) {
        collection.deleteOne(eq("id", id));
    }

    private Cliente documentToCliente(Document doc) {
        return new Cliente(
                doc.getInteger("id"),
                doc.getString("name"),
                doc.getString("apellico"),
                doc.getInteger("edad"),
                doc.getInteger("telefono"),
                doc.getString("gmail")
        );
    }
}
