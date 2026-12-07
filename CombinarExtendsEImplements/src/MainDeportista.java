import java.util.Arrays;

public class MainDeportista {
    public static void main(String[] args) {
        // Array de tres Futbolista
        Futbolista lucia = new Futbolista("Lucia", 12);
        Futbolista marcos = new Futbolista("Marcos", 7);
        Futbolista santiago = new Futbolista("Santiago", 13);

        Futbolista[] futbolistas = {lucia, marcos, santiago};
        Arrays.sort(futbolistas);

        System.out.println("--- Futbolistas ordenados de más a menos goles ---");
        System.out.println(Arrays.toString(futbolistas));

        // Array Exportable[] que mezcla futbolistas y ciclistas
        Ciclista pablo = new Ciclista("Pablo", 250.0);
        Exportable[] exportables = {lucia, pablo, marcos, santiago};

        System.out.println("\n--- Exportación de deportistas ---");
        for (Exportable item : exportables) {
            System.out.println(item.exportar());
        }

        System.out.println("\n--- Resultados esperados ---");
        System.out.println("Lucía (12 goles): " + lucia.exportar()); // Lucía;36.0
        System.out.println("Pablo (250.0 km): " + pablo.exportar()); // Pablo;25.0
    }
}