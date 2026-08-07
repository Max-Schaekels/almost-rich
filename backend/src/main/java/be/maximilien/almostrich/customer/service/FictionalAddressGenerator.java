package be.maximilien.almostrich.customer.service;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
public class FictionalAddressGenerator {

    private static final List<String> STREET_TYPES = List.of(
            "rue",
            "avenue",
            "boulevard",
            "impasse",
            "allée"
    );

    private static final List<String> STREET_NAMES = List.of(
            "des Licornes Solvables",
            "du Découvert Heureux",
            "des Pièces Perdues",
            "du Crédit Éternel",
            "des Coffres Pleins",
            "de la Fortune Retrouvée",
            "des Épargnants Heureux",
            "du Trésor Caché",
            "des Chaussettes Orphelines",
            "du Café Trop Cher",
            "des Canards Diplomates",
            "du Chat Qui Juge",
            "des Parapluies Disparus",
            "du Réveil Repoussé",
            "des Croissants Tièdes",
            "du Wi-Fi Capricieux",
            "des Dimanches Trop Courts",
            "du Frigo Presque Vide",
            "des Dragons Comptables",
            "du Grimoire Mal Rangé",
            "des Pigeons Stratèges",
            "du Bureau des Excuses",
            "des Formulaires Infinis",
            "du Bus Raté",
            "des Plantes Increvables",
            "du Fromage Sacré",
            "des Chaussures Mouillées",
            "du Clavier Collant",
            "des Cookies Disparus",
            "du Dernier Biscuit",
            "des Moustiques Persistants",
            "du Pull Oublié",
            "des Réunions Qui Piquent"
    );

    private static final List<String> CITIES = List.of(
            "Fortunaville",
            "Créditbourg",
            "Épargnac",
            "Solde-sur-Riche",
            "Trésor-les-Bains",
            "Richebourg",
            "Monnaie-sur-Mer",
            "Mouflette-sur-Ciel",
            "Patatopolis",
            "Canard-les-Bois",
            "Gribouillis",
            "Chaussonville",
            "Biscuit-sur-Lac",
            "Moustache-en-Brume",
            "Pamplemousse-les-Prés",
            "Croquette-sur-Rivière",
            "Bavard-sur-Loire",
            "Poussière-les-Mines",
            "Dodo-sur-Matin",
            "Caféville",
            "Marmotte-les-Neiges",
            "Pigeon-sur-Toit",
            "Ravioli-sur-Mer",
            "Pantoufle-en-Plaine",
            "Chouquette-les-Fleurs",
            "Grincheux-sur-Collines",
            "Cactusbourg",
            "Brouillard-les-Champs",
            "Tartine-sur-Somme",
            "Bamboche-sur-Lune",
            "Floconville",
            "Grommelac",
            "Peluche-les-Bains"
    );

    public GeneratedAddress generate(String countryCode)
    {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        int streetNumber = random.nextInt(1, 201);
        String streetType = randomElement(STREET_TYPES, random);
        String streetName = randomElement(STREET_NAMES, random);
        String city = randomElement(CITIES, random);

        int postalNumber = random.nextInt(1000, 10000);

        String postalCode = "AR-" + countryCode + "-" + postalNumber;
        String addressLine = streetNumber + ", " + streetType + " " + streetName;

        return new GeneratedAddress(postalCode,city,addressLine);
    }

    private String randomElement(List<String> values,ThreadLocalRandom random)
    {
        return values.get(random.nextInt(values.size()));
    }

    public record GeneratedAddress(
            String postalCode,
            String city,
            String addressLine
    ) {
    }
}
