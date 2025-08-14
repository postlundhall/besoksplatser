// Testas i IntelliJ

package register;

import org.junit.jupiter.api.Test;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import static org.junit.jupiter.api.Assertions.*;

class WriteToFileTest {
    @Test
    void writeToFile() throws IOException {
        System.out.println("writeToFile");
        // Initialisera Platser-objekt och det Natur-objekt som ska ingå i platser.
        Natur nyNaturPlats = new Natur();
        Platser platser = new Platser();

        // Sätt värden som sedan ska sättas i platsen (för enklare modifikation vid test av olika värden, edge cases).
        String platsNamn = "Södra berget";
        String platsTyp = "Natur";
        LocalDate besoksDatum = LocalDate.of(2013, 1, 1);
        double vaxtlighetsBetyg = 3545678.14336; // precisionsinkompatibelt double-värde
        double stigBetyg = 7;
        double bergslighetsBetyg = 4.32;
        double vattenBetyg = -4.3;
        double utsiktsBetyg = 0.00;

        // Lägg till plats med ovanstående värden.
        platser.addPlats(platsNamn, platsTyp, besoksDatum,
                vaxtlighetsBetyg, stigBetyg, bergslighetsBetyg, vattenBetyg, utsiktsBetyg);
        double helHetsBetyg = platser.getPlats(0).getHelhetsBetyg();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);

        String filNamn = "test/testfiles/testFile_" + timestamp + ".csv";
        FileWriter fw = new FileWriter(filNamn);

        // Kör metoden på Platser-objektet, läs sedan av filinnehåll
        // och jämför om utkomsten blev densamma som förväntade utkomsten.
        try {
            platser.writeToFile(filNamn);
            String inLastStrang = "";
            try {
                FileReader fr = new FileReader(filNamn);
                BufferedReader br = new BufferedReader(fr);
                String rad;
                while ((rad = br.readLine()) != null) {
                    inLastStrang = rad;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            String expResultNatur = platsNamn + "," + platsTyp + "," + besoksDatum + ","
                    + vaxtlighetsBetyg + "," + stigBetyg + "," + bergslighetsBetyg + "," + vattenBetyg + ","
                    + utsiktsBetyg + "," + helHetsBetyg;

            assertEquals(expResultNatur, inLastStrang);
        } finally {
            fw.close();
        }
    }
}