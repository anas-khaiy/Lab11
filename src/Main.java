import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        List<String> header = Arrays.asList("id", "nom", "score");
        List<String[]> rows = List.of(
                new String[]{"1", "Alice", "85"},
                new String[]{"2", "Bob",   "92"},
                new String[]{"3", "Carol", "78"}
        );
        CsvWriter.writeCsv("report.csv", header, rows);
        System.out.println("Fichier report.csv généré.");


        HtmlGenerator.writeHtml(
                "index.html",
                "Ma première page",
                "Bienvenue sur ma page générée par PrintWriter !"
        );
        System.out.println("Fichier index.html généré.");
    }
}