package org.example;

import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando el sistema de la Pokédex\n");

        MongoConnection connection = MongoConnection.getInstance();
        MongoDatabase database = connection.getDatabase();

        if (database != null) {
            PokedexService service = new PokedexService(database);

            try {
                imprimirResultados("1. Pokémon con altura >= 150 cm:", service.getAltos());
                imprimirResultados("2. Pokémon con peso >= 80 kg y capture_rate < 50:", service.getPesadosYFaciles());
                imprimirResultados("3. Pokémon de color rojo y hábitat montaña:", service.getRojosDeMontana());
                imprimirResultados("4. Pokémon rápidos de la generación 1:", service.getRapidosGen1());
                imprimirResultados("5. Pokémon con la palabra 'cola' en su descripción:", service.getPorSaborCola());
                imprimirResultados("6. Pokémon Legendarios o Míticos:", service.getLegendariosOMiticos());
                imprimirResultados("7. Pokémon tipo Bicho y Volador a la vez:", service.getBichoYVolador());
                imprimirResultados("8. Pokémon amarillos, débiles a Tierra y veloces (>80):", service.getAmarillosDebilesTierraRapidos());
                imprimirResultados("9. Pokémon de bosque, tipo Normal o Veneno:", service.getBosqueNormalOVeneno());
                imprimirResultados("10. Pokémon difíciles de capturar (>=200) sin evolución:", service.getDificilesSinEvolucion());
                imprimirResultados("11. Pokémon con alguna habilidad oculta:", service.getConHabilidadOculta());
                imprimirResultados("12. Pokémon con habilidad oculta que empieza por 'G':", service.getHabilidadOcultaEmpiezaG());

                System.out.println("13. Limitar ataque a 100: " + service.limitarAtaque() + " Pokémon modificados.");
                System.out.println("14. Dopar a los Dragones (+5 speed): " + service.doparDragones() + " Pokémon modificados.");
                System.out.println("15. Auditar habilidades ocultas (fecha): " + service.auditarHabilidadesOcultas() + " Pokémon modificados.");
                System.out.println("16. Añadir tipo Fairy a Pikachu: " + service.actualizarTiposPikachu() + " Pokémon modificados.");
                System.out.println("17. Nerfear tipo Lucha (quitar debilidad): " + service.nerfLucha() + " Pokémon modificados.");
                System.out.println("18. Limpiar evolución a 003: " + service.limpiarEvolucion003() + " Pokémon modificados.");
                System.out.println("19. Asignar entrenador 'Ash Mostaza': " + service.asignarEntrenador() + " Pokémon modificados.");
                System.out.println("20. Borrar campo entrenador: " + service.borrarEntrenador() + " Pokémon modificados.");

                System.out.println("21. Borrar Pokémon gigantes (> 200 cm): " + service.borrarGigantes() + " Pokémon eliminados.");
                System.out.println("22. Borrar primer Legendario: " + service.borrarPrimerLegendario() + " Pokémon eliminados.");

                System.out.println("\n¡Todas las pruebas se han ejecutado con éxito!");

            } catch (Exception e) {
                System.err.println("Error durante la ejecución de las consultas: " + e.getMessage());
            } finally {
                connection.close();
            }
        }
    }

    private static void imprimirResultados(String titulo, List<Document> pokemonList) {
        System.out.println(titulo);
        if (pokemonList.isEmpty()) {
            System.out.println("No se encontraron resultados.");
        } else {
            for (Document p : pokemonList) {
                System.out.println( p.getString("num") + " " + p.getString("name"));
            }
        }
    }
}
