package org.evideojuego.repository;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;
import org.evideojuego.clases.articulos.Videojuego;
import org.evideojuego.conection.MongoDBConnection;


import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class VideojuegoRepository {

    private MongoCollection<Document> collection;

    //  Constructor: inicializa la colección
    public VideojuegoRepository() {
        MongoDatabase db = MongoDBConnection.getDatabase();
        this.collection = db.getCollection("videojuegos");
    }

    //  Crear o guardar un videojuego
    public void save(Videojuego videojuego) {
        Document doc = new Document("codigo", videojuego.getCodigo())
                .append("titulo", videojuego.getTitulo())
                .append("plataforma", videojuego.getPlataforma())
                .append("genero", videojuego.getGenero())
                .append("anio", videojuego.getAnio())
                .append("precio", videojuego.getPrecio())
                .append("estado", videojuego.getEstado());
        collection.insertOne(doc);
    }

    //  Obtener todos los videojuegos
    public List<Videojuego> findAll() {
        List<Videojuego> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            list.add(documentToVideojuego(doc));
        }
        return list;
    }

    // Buscar por código
    public Videojuego findByCodigo(String codigo) {
        Document doc = collection.find(eq("codigo", codigo)).first();
        return (doc != null) ? documentToVideojuego(doc) : null;
    }

    // Actualizar
    public void update(Videojuego videojuego) {
        Document updateDoc = new Document("$set", new Document("titulo", videojuego.getTitulo())
                .append("plataforma", videojuego.getPlataforma())
                .append("genero", videojuego.getGenero())
                .append("anio", videojuego.getAnio())
                .append("precio", videojuego.getPrecio())
                .append("estado", videojuego.getEstado()));
        collection.updateOne(eq("codigo", videojuego.getCodigo()), updateDoc);
    }

    // Eliminar
    public void delete(String codigo) {
        collection.deleteOne(eq("codigo", codigo));
    }

    // Conversión de Document a objeto Videojuego
    private Videojuego documentToVideojuego(Document doc) {
        return new Videojuego(
                doc.getString("codigo"),
                doc.getString("titulo"),
                doc.getString("plataforma"),
                doc.getString("genero"),
                doc.getInteger("anio"),
                doc.getDouble("precio"),
                doc.getString("estado")
        );
    }
    
}
