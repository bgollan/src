 package snipes;

import java.awt.Font;
import java.util.Stack;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class HanoiGraph{
    private static final Stack<Integer>[] rods = new Stack[3];
    private static int diskCount;
    private static JTextArea textArea;

    public static void main(String[] args) {
        diskCount = 3; // Beispiel mit 3 Scheiben
        initRods(diskCount);

        SwingUtilities.invokeLater(() -> createAndShowGui());

        appendLine("Lösung für " + diskCount + " Scheiben:");
        printRods();
        solveHanoi(diskCount, 'A', 'C', 'B'); // A=Start, C=Ziel, B=Hilfs
    }

    private static void createAndShowGui() {
        JFrame frame = new JFrame("Hanoi Ausgabe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea(20, 60);
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.getContentPane().add(scrollPane);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void initRods(int n) {
        for (int i = 0; i < rods.length; i++) {
            rods[i] = new Stack<>();
        }

        for (int size = n; size >= 1; size--) {
            rods[0].push(size);
        }
    }

    private static int pegIndex(char peg) {
        switch (peg) {
            case 'A': return 0;
            case 'B': return 1;
            case 'C': return 2;
            default: throw new IllegalArgumentException("Unbekannter Pfosten: " + peg);
        }
    }

    private static void solveHanoi(int n, char start, char ziel, char hilfs) {
        if (n == 1) {
            moveDisk(start, ziel);
            return;
        }

        solveHanoi(n - 1, start, hilfs, ziel);
        moveDisk(start, ziel);
        solveHanoi(n - 1, hilfs, ziel, start);
    }

    private static void moveDisk(char from, char to) {
        int fromIndex = pegIndex(from);
        int toIndex = pegIndex(to);
        int disk = rods[fromIndex].pop();
        rods[toIndex].push(disk);

        appendLine("Bewege Scheibe " + disk + " von " + from + " nach " + to + ":");
        printRods();
    }

    private static void printRods() {
        int width = diskCount * 2 - 1;
        String separator = "   ";

        for (int level = diskCount - 1; level >= 0; level--) {
            StringBuilder line = new StringBuilder();
            for (int rod = 0; rod < rods.length; rod++) {
                String cell;
                if (level < rods[rod].size()) {
                    int diskSize = rods[rod].get(level);
                    cell = buildDisk(diskSize, width);
                } else {
                    cell = centerText("|", width);
                }
                line.append(cell);
                if (rod < rods.length - 1) {
                    line.append(separator);
                }
            }
            appendLine(line.toString());
        }

        StringBuilder labels = new StringBuilder();
        for (char peg : new char[] {'A', 'B', 'C'}) {
            labels.append(centerText(String.valueOf(peg), width));
            if (peg != 'C') {
                labels.append(separator);
            }
        }
        appendLine(labels.toString());
        appendLine("");
    }

    private static String buildDisk(int size, int width) {
        StringBuilder disk = new StringBuilder();
        for (int i = 0; i < size * 2 - 1; i++) {
            disk.append("=");
        }
        return centerText(disk.toString(), width);
    }

    private static String centerText(String text, int width) {
        int padding = width - text.length();
        int left = padding / 2;
        int right = padding - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }

    private static void appendLine(String line) {
        SwingUtilities.invokeLater(() -> {
            if (textArea != null) {
                textArea.append(line + "\n");
                textArea.setCaretPosition(textArea.getDocument().getLength());
            }
        });
    }
}
