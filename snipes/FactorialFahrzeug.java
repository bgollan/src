// Gemeinsames Interface für alle Fahrzeuge
public interface Fahrzeug {
    void fahren();
}
// Konkrete Klasse: Auto
public class Auto implements Fahrzeug {
    @Override
    public void fahren() {
        System.out.println("Das Auto fährt mit vier Rädern auf der Autobahn.");
    }
}

// Konkrete Klasse: Motorrad
public class Motorrad implements Fahrzeug {
    @Override
    public void fahren() {
        System.out.println("Das Motorrad legt sich dynamisch in die Kurve.");
    }
}
// Die Fabrik-Klasse zur Kapselung der Objekterzeugung
public class FahrzeugFactory {

    // Die eigentliche Factory-Methode
    public static Fahrzeug erstelleFahrzeug(String typ) {
        if (typ == null) {
            throw new IllegalArgumentException("Fahrzeugtyp darf nicht null sein.");
        }
        
        // Flexibles Switch-Statement zur Auswahl des Typs
        return switch (typ.toLowerCase()) {
            case "auto"     -> new Auto();
            case "motorrad" -> new Motorrad();
            default         -> throw new IllegalArgumentException("Unbekannter Fahrzeugtyp: " + typ);
        };
    }
}
public class Main {
    public static void main(String[] args) {
        // Erzeugung eines Autos ohne das Schlüsselwort 'new' für die konkrete Klasse zu nutzen
        Fahrzeug meinAuto = FahrzeugFactory.erstelleFahrzeug("auto");
        meinAuto.fahren(); // Ausgabe: Das Auto fährt mit vier Rädern auf der Autobahn.

        // Erzeugung eines Motorrads über dieselbe Factory-Methode
        Fahrzeug meinMotorrad = FahrzeugFactory.erstelleFahrzeug("motorrad");
        meinMotorrad.fahren(); // Ausgabe: Das Motorrad legt sich dynamisch in die Kurve.
    }
}
