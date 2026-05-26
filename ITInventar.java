import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ITInventar {

    // ── Innere Klasse Geraet ──────────────────────────────────
    static class Geraet {
        String name;            // z.B. "Laptop-001"
        String typ;             // z.B. "Laptop", "Server", "Drucker"
        String ipAdresse;       // z.B. "192.168.1.100"
        String betriebssystem;  // z.B. "Windows 11", "Ubuntu"
        String status;          // "aktiv" oder "inaktiv"
        String datum;           // wann hinzugefügt

        public Geraet(String name, String typ, String ipAdresse, String betriebssystem) {
            this.name = name;
            this.typ = typ;
            this.ipAdresse = ipAdresse;
            this.betriebssystem = betriebssystem;
            this.status = "aktiv";  // jedes neue Gerät startet als aktiv
            this.datum = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
        }

        public String alsText() {
            return "Name: " + name +
                   " | Typ: " + typ +
                   " | IP: " + ipAdresse +
                   " | OS: " + betriebssystem +
                   " | Status: " + status.toUpperCase() +
                   " | Hinzugefügt: " + datum;
        }
    }

    // ── Liste aller Geräte ────────────────────────────────────
    static ArrayList<Geraet> inventar = new ArrayList<>();

    // ── Hauptprogramm ─────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int auswahl = 0;

        System.out.println("==========================================");
        System.out.println("   IT-INVENTAR VERWALTUNG");
        System.out.println("==========================================");

        // Demo-Geräte hinzufügen damit das Programm nicht leer startet
        demoDatenLaden();

        while (auswahl != 7) {
            System.out.println("\nWas möchten Sie tun?");
            System.out.println("1 - Gerät hinzufügen");
            System.out.println("2 - Alle Geräte anzeigen");
            System.out.println("3 - Gerät suchen");
            System.out.println("4 - Nach Typ filtern");
            System.out.println("5 - Status ändern (aktiv/inaktiv)");
            System.out.println("6 - Inventar speichern");
            System.out.println("7 - Beenden");
            System.out.print("Ihre Auswahl: ");

            auswahl = scanner.nextInt();
            scanner.nextLine();

            if (auswahl == 1) {
                geraetHinzufuegen(scanner);
            } else if (auswahl == 2) {
                alleGeraeteAnzeigen();
            } else if (auswahl == 3) {
                geraetSuchen(scanner);
            } else if (auswahl == 4) {
                nachTypFiltern(scanner);
            } else if (auswahl == 5) {
                statusAendern(scanner);
            } else if (auswahl == 6) {
                inventarSpeichern();
            } else if (auswahl == 7) {
                System.out.println("\nProgramm beendet. Auf Wiedersehen!");
            } else {
                System.out.println("Ungültige Auswahl. Bitte 1-7 eingeben.");
            }
        }

        scanner.close();
    }

    // ── Methode 1: Gerät hinzufügen ──────────────────────────
    static void geraetHinzufuegen(Scanner scanner) {
        System.out.println("\n── Neues Gerät hinzufügen ──");

        System.out.print("Gerätename (z.B. Laptop-001): ");
        String name = scanner.nextLine();

        System.out.print("Typ (Laptop / Server / Drucker / Switch): ");
        String typ = scanner.nextLine();

        System.out.print("IP-Adresse (z.B. 192.168.1.100): ");
        String ip = scanner.nextLine();

        System.out.print("Betriebssystem (z.B. Windows 11): ");
        String os = scanner.nextLine();

        Geraet neuesGeraet = new Geraet(name, typ, ip, os);
        inventar.add(neuesGeraet);

        System.out.println("Gerät '" + name + "' wurde hinzugefügt!");
    }

    // ── Methode 2: Alle Geräte anzeigen ──────────────────────
    static void alleGeraeteAnzeigen() {
        System.out.println("\n── Alle Geräte ──");

        if (inventar.size() == 0) {
            System.out.println("Keine Geräte vorhanden.");
            return;
        }

        // Statistik zählen
        int aktiv = 0;
        int inaktiv = 0;

        for (int i = 0; i < inventar.size(); i++) {
            System.out.println((i + 1) + ". " + inventar.get(i).alsText());
            if (inventar.get(i).status.equals("aktiv")) {
                aktiv++;
            } else {
                inaktiv++;
            }
        }

        System.out.println("------------------------------------------");
        System.out.println("Gesamt: " + inventar.size() + " Gerät(e)");
        System.out.println("Aktiv: " + aktiv + " | Inaktiv: " + inaktiv);
    }

    // ── Methode 3: Gerät suchen ───────────────────────────────
    static void geraetSuchen(Scanner scanner) {
        System.out.println("\n── Gerät suchen ──");
        System.out.print("Suchbegriff (Name oder IP): ");
        String suchbegriff = scanner.nextLine().toLowerCase();

        boolean gefunden = false;

        for (int i = 0; i < inventar.size(); i++) {
            Geraet g = inventar.get(i);
            if (g.name.toLowerCase().contains(suchbegriff) ||
                g.ipAdresse.contains(suchbegriff)) {
                System.out.println("Gefunden: " + g.alsText());
                gefunden = true;
            }
        }

        if (!gefunden) {
            System.out.println("Kein Gerät gefunden für: " + suchbegriff);
        }
    }

    // ── Methode 4: Nach Typ filtern ───────────────────────────
    static void nachTypFiltern(Scanner scanner) {
        System.out.println("\n── Nach Typ filtern ──");
        System.out.print("Welcher Typ? (Laptop / Server / Drucker / Switch): ");
        String typ = scanner.nextLine().toLowerCase();

        boolean gefunden = false;

        for (int i = 0; i < inventar.size(); i++) {
            Geraet g = inventar.get(i);
            if (g.typ.toLowerCase().contains(typ)) {
                System.out.println((i + 1) + ". " + g.alsText());
                gefunden = true;
            }
        }

        if (!gefunden) {
            System.out.println("Keine Geräte vom Typ: " + typ);
        }
    }

    // ── Methode 5: Status ändern ──────────────────────────────
    static void statusAendern(Scanner scanner) {
        System.out.println("\n── Status ändern ──");
        alleGeraeteAnzeigen();

        if (inventar.size() == 0) return;

        System.out.print("Nummer des Geräts: ");
        int nummer = scanner.nextInt();
        scanner.nextLine();

        // Nummer prüfen
        if (nummer < 1 || nummer > inventar.size()) {
            System.out.println("Ungültige Nummer.");
            return;
        }

        Geraet g = inventar.get(nummer - 1);

        // Status umschalten
        if (g.status.equals("aktiv")) {
            g.status = "inaktiv";
            System.out.println("Gerät '" + g.name + "' ist jetzt INAKTIV.");
        } else {
            g.status = "aktiv";
            System.out.println("Gerät '" + g.name + "' ist jetzt AKTIV.");
        }
    }

    // ── Methode 6: Inventar speichern ────────────────────────
    static void inventarSpeichern() {
        try {
            String dateiname = "inventar_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".txt";

            FileWriter writer = new FileWriter(dateiname);
            writer.write("IT-INVENTAR BERICHT\n");
            writer.write("==========================================\n");
            writer.write("Erstellt am: " +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")) + "\n");
            writer.write("Geräte gesamt: " + inventar.size() + "\n");
            writer.write("==========================================\n\n");

            // Aktive Geräte zuerst
            writer.write("AKTIVE GERÄTE:\n");
            writer.write("------------------------------------------\n");
            int aktiv = 0;
            for (int i = 0; i < inventar.size(); i++) {
                if (inventar.get(i).status.equals("aktiv")) {
                    writer.write((aktiv + 1) + ". " + inventar.get(i).alsText() + "\n");
                    aktiv++;
                }
            }

            // Inaktive Geräte danach
            writer.write("\nINAKTIVE GERÄTE:\n");
            writer.write("------------------------------------------\n");
            int inaktiv = 0;
            for (int i = 0; i < inventar.size(); i++) {
                if (inventar.get(i).status.equals("inaktiv")) {
                    writer.write((inaktiv + 1) + ". " + inventar.get(i).alsText() + "\n");
                    inaktiv++;
                }
            }

            writer.write("\n==========================================\n");
            writer.write("Aktiv: " + aktiv + " | Inaktiv: " + inaktiv + "\n");
            writer.close();

            System.out.println("Inventar gespeichert in: " + dateiname);

        } catch (IOException e) {
            System.out.println("Fehler beim Speichern.");
        }
    }

    // ── Demo-Daten laden ─────────────────────────────────────
    static void demoDatenLaden() {
        inventar.add(new Geraet("Laptop-001",  "Laptop",  "192.168.1.101", "Windows 11"));
        inventar.add(new Geraet("Laptop-002",  "Laptop",  "192.168.1.102", "Windows 11"));
        inventar.add(new Geraet("Server-001",  "Server",  "192.168.1.10",  "Ubuntu 22.04"));
        inventar.add(new Geraet("Drucker-001", "Drucker", "192.168.1.200", "Firmware v3.1"));
        inventar.add(new Geraet("Switch-001",  "Switch",  "192.168.1.1",   "Cisco IOS"));
        System.out.println("5 Demo-Geräte geladen.");
    }
}