// Testas i IntelliJ

package register;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class SkrivUtDetaljeradBetygssattningTest {
    @Test
    void skrivUtDetaljeradBetygssattning() {
        System.out.println("skrivUtDetaljeradBetygssattning");
        final Scanner inMatning = new Scanner(System.in);

        // Initialisera Platser-objekt.
        Platser platser = new Platser();

        // Sätt värden som sedan ska sättas i platsen (för enklare modifikation vid test av olika värden, edge cases).
        String naturPlatsNamn = "Grunda Bäcken";
        String naturPlatsTyp = "Natur";
        LocalDate naturBesoksDatum = LocalDate.of(2034, 3, 13);

        //Variabelvärden där 2 variabler är satta till 0 (dvs N/A) för en bebyggelseplats.
        double vaxtlighetsBetyg = -95846.421;
        double stigBetyg = -4;
        double bergslighetsBetyg = 0;
        double vattenBetyg = 3.32321357;
        double utsiktsBetyg = 0.00;

        // Sätt värden på naturplatsens attributer.
        platser.addPlats(naturPlatsNamn, naturPlatsTyp, naturBesoksDatum,
                vaxtlighetsBetyg, stigBetyg, bergslighetsBetyg, vattenBetyg, utsiktsBetyg);

        double naturHelHetsBetyg = platser.getPlats(0).getHelhetsBetyg();

        // Variabelvärden där 0 variabler är satta till 0 (dvs N/A) för en bebyggelseplats.
        double arkitektursBetyg = 35448.14343636;
        double bekvamlighetsBetyg = 7;
        double innovativitetsBetyg = 4.32;
        double manskligtBemotandeBetyg = -4.3;
        double historiaBetyg = -7658675.56575;

        // Sätt värden som sedan ska sättas i platsen (för enklare modifikation vid test av olika värden, edge cases).
        String bebyggelsePlatsNamn = "Nordvästra Piteå";
        String bebyggelsePlatsTyp = "Bebyggelse";
        LocalDate bebyggelseBesoksDatum = LocalDate.of(2034, 3, 13);

        // Lägg till plats med ovanstående värden.
        platser.addPlats(bebyggelsePlatsNamn, bebyggelsePlatsTyp, bebyggelseBesoksDatum,
                arkitektursBetyg, bekvamlighetsBetyg, innovativitetsBetyg, manskligtBemotandeBetyg, historiaBetyg);


        double bebyggelseHelHetsBetyg = platser.getPlats(1).getHelhetsBetyg();

        // Expected strängar med tillagd \r\n för varje println() som används i SkrivUtDetaljeradBetygssattning.
        // Tre stycken println() används i metoden, därav \r\n i sträcken nedanför.
        String expectedNaturBetygssattning = "#\tPlats\t\t\tBesöksdatum\t\tHelhetsbetyg\r\n" +
                "Helhetsbetyget " + naturHelHetsBetyg + " för " + naturPlatsNamn +
                " är genomsnittet av följande betygssättning\n" + "där betyg 0.0 ej räknas in:\n" +
                "-----------------------------------------------------------------------------\r\n" +
                "Växtlighetsbetyg: " + vaxtlighetsBetyg + "\n" +
                "Stigbetyg: " + stigBetyg + "\n" +"Bergslighetsbetyg: " + bergslighetsBetyg + "\n" +
                "Vattenbetyg: " + vattenBetyg + "\n" + "Utsiktsbetyg: " + utsiktsBetyg + "\r\n";

        String expectedBebyggelseBetygssattning = "#\tPlats\t\t\tBesöksdatum\t\tHelhetsbetyg\r\n" +
                "Helhetsbetyget " + bebyggelseHelHetsBetyg + " för " + bebyggelsePlatsNamn +
                " är genomsnittet av följande betygssättning\n" + "där betyg 0.0 ej räknas in:\n" +
                "-----------------------------------------------------------------------------\r\n" +
                "Arkitektursbetyg: " + arkitektursBetyg +
                "\nBekvämlighetsbetyg: " + bekvamlighetsBetyg + "\nInnovativitetsbetyg: " + innovativitetsBetyg +
                "\nBetyg om mänskligt bemötande: " + manskligtBemotandeBetyg
                + "\nBetyg om platsens historia: " + historiaBetyg + "\r\n";

        // Börja lagra print.out i variabeln outputStreamNatur.
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStreamNatur = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamNatur));

        // Testa köra utskriftsmetoden.
        platser.skrivUtDetaljeradBetygssattning(0);
        String naturActualResult = outputStreamNatur.toString();

        // Sluta lagra print.out i variabeln outputStreamNatur.
        System.setOut(originalOut);

        byte[] naturExpectedBytes = expectedNaturBetygssattning.getBytes(StandardCharsets.UTF_8);
        byte[] naturActualBytes = naturActualResult.getBytes(StandardCharsets.UTF_8);

        // Börja lagra print.out i variabeln outputStreamNatur.
        ByteArrayOutputStream outputStreamBebyggelse = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamBebyggelse));

        // Testa köra utskriftsmetoden.
        platser.skrivUtDetaljeradBetygssattning(1);
        String bebyggelseActualResult = outputStreamBebyggelse.toString();
        byte[] bebyggelseExpectedBytes = expectedBebyggelseBetygssattning.getBytes(StandardCharsets.UTF_8);
        byte[] bebyggelseActualBytes = bebyggelseActualResult.getBytes(StandardCharsets.UTF_8);

        // Sluta lagra print.out i variabeln outputStreamBebyggelse.
        System.setOut(originalOut);

        // Kontrollera expected mot actual, för naturplatsen och bebyggelseplatsen.
        assertArrayEquals(naturExpectedBytes, naturActualBytes);
        assertEquals(expectedNaturBetygssattning, naturActualResult);
        assertArrayEquals(bebyggelseExpectedBytes, bebyggelseActualBytes);
        assertEquals(expectedBebyggelseBetygssattning, bebyggelseActualResult);
    }
}