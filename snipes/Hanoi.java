package snipes;

public class Hanoi {
    // Rekursive Methode zur Lösung des Turms von Hanoi
    public static void solveHanoi(int n, char start, char ziel, char hilfs) {
        if (n == 1) {
            System.out.println("Bewege Scheibe 1 von " + start + " nach " + ziel);
            return;
        }
        // Schritt 1: n-1 Scheiben auf den Hilfsstab bewegen
        solveHanoi(n - 1, start, hilfs, ziel);
        
        // Schritt 2: Die größte Scheibe auf den Zielstab bewegen
        System.out.println("Bewege Scheibe " + n + " von " + start + " nach " + ziel);
        
        // Schritt 3: Die n-1 Scheiben vom Hilfsstab auf den Zielstab bewegen
        solveHanoi(n - 1, hilfs, ziel, start);
    }

    public static void main(String[] args) {
        int anzahlScheiben = 3; // Beispiel mit 3 Scheiben
        System.out.println("Lösung für " + anzahlScheiben + " Scheiben:");
        solveHanoi(anzahlScheiben, 'A', 'C', 'B'); // A=Start, C=Ziel, B=Hilf
    }
}

