package org.evideojuego.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import static com.mongodb.client.model.Filters.eq;

import org.bson.Document;
import org.evideojuego.conection.MongoDBConnection;
import org.evideojuego.clases.personas.Empleado;

import java.util.ArrayList;
import java.util.List;

public class EmpleadoRepository {
    private MongoCollection<Document> collection;

    public EmpleadoRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("empleados");
    }

    public void save(Empleado empleado) {
        Document doc = new Document("codigo", empleado.getCodigo())
                .append("name", empleado.getName())
                .append("apellico", empleado.getApellico())
                .append("edad", empleado.getEdad())
                .append("cargo", empleado.getCargo())
                .append("salario", empleado.getSalario());
        collection.insertOne(doc);
    }

    public List<Empleado> findAll() {
        List<Empleado> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(documentToEmpleado(doc));
        }
        return list;
    }

    public Empleado findByCodigo(String codigo) {
        Document doc = collection.find(eq("codigo", codigo)).first();
        return (doc != null) ? documentToEmpleado(doc) : null;
    }

    public void update(Empleado empleado) {
        Document updateDoc = new Document("$set", new Document("name", empleado.getName())
                .append("apellico", empleado.getApellico())
                .append("edad", empleado.getEdad())
                .append("cargo", empleado.getCargo())
                .append("salario", empleado.getSalario()));
        collection.updateOne(eq("codigo", empleado.getCodigo()), updateDoc);
    }

    public void delete(String codigo) {
        collection.deleteOne(eq("codigo", codigo));
    }

    private Empleado documentToEmpleado(Document doc) {
        return new Empleado(
                doc.getString("codigo"),
                doc.getString("name"),
                doc.getString("apellico"),
                doc.getInteger("edad"),
                doc.getString("cargo"),
                doc.getDouble("salario")
        );
    }
}
