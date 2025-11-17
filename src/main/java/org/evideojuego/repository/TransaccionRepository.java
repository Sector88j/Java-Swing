package org.evideojuego.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.evideojuego.clases.Transaccion;
import org.evideojuego.conection.MongoDBConnection;

import static com.mongodb.client.model.Filters.eq;

import java.util.ArrayList;
import java.util.List;

public class TransaccionRepository {
    private MongoCollection<Document> collection;

    public TransaccionRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("transacciones");
    }

    public void save(Transaccion t) {
        Document doc = new Document("id", t.getId())
                .append("clienteId", t.getClienteId())
                .append("videojuegoCodigo", t.getVideojuegoCodigo())
                .append("empleadoCodigo", t.getEmpleadoCodigo())
                .append("tipoOperacion", t.getTipoOperacion())
                .append("fecha", t.getFecha().toString())
                .append("fechaDevolucion", t.getFechaDevolucion() != null ? t.getFechaDevolucion().toString() : null)
                .append("montoTotal", t.getMontoTotal());
        collection.insertOne(doc);
    }

    public List<Transaccion> findAll() {
        List<Transaccion> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(documentToTransaccion(doc));
        }
        return list;
    }

    private Transaccion documentToTransaccion(Document doc) {
        return new Transaccion(
                doc.getString("id"),
                doc.getString("clienteId"),
                doc.getString("videojuegoCodigo"),
                doc.getString("empleadoCodigo"),
                doc.getString("tipoOperacion"),
                java.time.LocalDate.parse(doc.getString("fecha")),
                doc.getString("fechaDevolucion") != null ? java.time.LocalDate.parse(doc.getString("fechaDevolucion")) : null,
                doc.getDouble("montoTotal")
        );
    }
}
