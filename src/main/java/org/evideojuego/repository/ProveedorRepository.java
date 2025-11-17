package org.evideojuego.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.evideojuego.clases.articulos.Proveedor;

import org.evideojuego.conection.MongoDBConnection;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class ProveedorRepository {
    private final MongoCollection<Document> collection;

    public ProveedorRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("proveedores");
    }

    public void save(Proveedor proveedor) {
        Document doc = new Document("codigo", proveedor.getCodigo())
                .append("nombre_empresa", proveedor.getNombre_empresa())
                .append("contacto", proveedor.getContacto())
                .append("telefono", proveedor.getTelefono())
                .append("correo", proveedor.getCorreo())
                .append("direccion", proveedor.getDireccion())
                .append("videojuegos", proveedor.getVideojuegos()); // lista de códigos de videojuegos
        collection.insertOne(doc);
    }

    public List<Proveedor> findAll() {
        List<Proveedor> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(documentToProveedor(doc));
        }
        return list;
    }

    public Proveedor findByCodigo(String codigo) {
        Document doc = collection.find(eq("codigo", codigo)).first();
        return (doc != null) ? documentToProveedor(doc) : null;
    }

    public void update(Proveedor proveedor) {
        Document updateDoc = new Document("$set", new Document("nombre_empresa", proveedor.getNombre_empresa())
                .append("contacto", proveedor.getContacto())
                .append("telefono", proveedor.getTelefono())
                .append("correo", proveedor.getCorreo())
                .append("direccion", proveedor.getDireccion())
                .append("videojuegos", proveedor.getVideojuegos()));
        collection.updateOne(eq("codigo", proveedor.getCodigo()), updateDoc);
    }

    public void delete(String codigo) {
        collection.deleteOne(eq("codigo", codigo));
    }

    private Proveedor documentToProveedor(Document doc) {
        Proveedor proveedor = new Proveedor(
                doc.getString("codigo"),
                doc.getString("nombre_empresa"),
                doc.getString("contacto"),
                doc.getString("telefono"),
                doc.getString("correo"),
                doc.getString("direccion"),
                doc.getList("videojuego" ,String.class)
        );
        // Asignar videojuegos (lista de Strings)
        List<String> videojuegos = (List<String>) doc.get("videojuegos");
        proveedor.setVideojuegos(videojuegos != null ? videojuegos : new ArrayList<>());
        return proveedor;
    }
}
