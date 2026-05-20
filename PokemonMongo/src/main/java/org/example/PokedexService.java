package org.example;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PokedexService {
    private final MongoCollection<Document> collection;

    public PokedexService(MongoDatabase database) {
        this.collection = database.getCollection("pokemon");
    }


    public List<Document> getAltos() {
        return collection.find(Filters.gte("height", 150))
                .sort(Sorts.descending("height"))
                .into(new ArrayList<>());
    }

    public List<Document> getPesadosYFaciles() {
        Bson filter = Filters.and(Filters.gte("weight", 80), Filters.lt("capture_rate", 50));
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getRojosDeMontana() {
        Bson filter = Filters.and(Filters.eq("color", "red"), Filters.eq("habitat", "mountain"));
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getRapidosGen1() {
        Bson filter = Filters.and(Filters.eq("growth_rate", "fast"), Filters.eq("generation", "generation-i"));
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getPorSaborCola() {
        return collection.find(Filters.regex("flavor_text_es", "cola", "i")).into(new ArrayList<>());
    }

    public List<Document> getLegendariosOMiticos() {
        Bson filter = Filters.or(Filters.eq("is_legendary", true), Filters.eq("is_mythical", true));
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getBichoYVolador() {
        return collection.find(Filters.all("type", Arrays.asList("Bug", "Flying"))).into(new ArrayList<>());
    }

    public List<Document> getAmarillosDebilesTierraRapidos() {
        Bson filter = Filters.and(
                Filters.eq("color", "yellow"),
                Filters.eq("weaknesses", "Ground"),
                Filters.gt("stats.speed", 80)
        );
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getBosqueNormalOVeneno() {
        Bson filter = Filters.and(
                Filters.eq("habitat", "forest"),
                Filters.in("type", "Normal", "Poison")
        );
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getDificilesSinEvolucion() {
        Bson filter = Filters.and(
                Filters.gte("capture_rate", 200),
                Filters.exists("next_evolution", false)
        );
        return collection.find(filter).into(new ArrayList<>());
    }

    public List<Document> getConHabilidadOculta() {
        return collection.find(Filters.eq("abilities.is_hidden", true)).into(new ArrayList<>());
    }

    public List<Document> getHabilidadOcultaEmpiezaG() {
        Bson elemMatchFilter = Filters.and(
                Filters.regex("name", "^g", "i"),
                Filters.eq("is_hidden", true)
        );
        return collection.find(Filters.elemMatch("abilities", elemMatchFilter)).into(new ArrayList<>());
    }

    public long limitarAtaque() {
        return collection.updateMany(
                Filters.gt("stats.attack", 100),
                Updates.set("stats.attack", 100)
        ).getModifiedCount();
    }

    public long doparDragones() {
        return collection.updateMany(
                Filters.eq("type", "Dragon"),
                Updates.inc("stats.speed", 5)
        ).getModifiedCount();
    }

    public long auditarHabilidadesOcultas() {
        return collection.updateMany(
                Filters.eq("abilities.is_hidden", true),
                Updates.currentDate("modificadoAFechaDe")
        ).getModifiedCount();
    }

    public long actualizarTiposPikachu() {
        return collection.updateOne(
                Filters.eq("name", "Pikachu"),
                Updates.addToSet("type", "Fairy")
        ).getModifiedCount();
    }

    public long nerfLucha() {
        return collection.updateMany(
                Filters.eq("type", "Fighting"),
                Updates.popLast("weaknesses")
        ).getModifiedCount();
    }

    public long limpiarEvolucion003() {
        Document targetObj = new Document("num", "003");
        return collection.updateMany(
                new Document(),
                Updates.pull("next_evolution", targetObj)
        ).getModifiedCount();
    }

    public long asignarEntrenador() {
        return collection.updateMany(
                Filters.in("name", "Pikachu", "Charizard"),
                Updates.set("entrenador", "Ash Mostaza")
        ).getModifiedCount();
    }

    public long borrarEntrenador() {
        return collection.updateMany(
                Filters.exists("entrenador", true),
                Updates.unset("entrenador")
        ).getModifiedCount();
    }

    public long borrarGigantes() {
        return collection.deleteMany(Filters.gt("height", 200)).getDeletedCount();
    }

    public long borrarPrimerLegendario() {
        return collection.deleteOne(Filters.eq("is_legendary", true)).getDeletedCount();
    }
}