package snipes;
/**
 * Beispiel gut lesbarer Code, mit Dokumentation und sinnvollen Namen
 */
public class good 
{
    /**
     * definiert clear Screen, damit der Bildschirm vor der Ausgabe gelöscht wird
     */
    public static void clearScreen() 
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static final String MESSAGE = "Hello World";
    public static void main(String[] programArguments)
    {
        clearScreen();
        /**
         * Gibt die Nachricht auf dem Bildschirm aus
         */
        System.out.println(MESSAGE);
    }
}