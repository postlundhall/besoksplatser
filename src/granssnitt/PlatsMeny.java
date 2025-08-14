package granssnitt;

import register.Platser;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.time.LocalDate;

public class PlatsMeny {

private Platser platsRegister;

private final Scanner inMatning;

public PlatsMeny() {
    inMatning = new Scanner(System.in);
}

public static int inputInt(Scanner inMatning) {
    int input = 0;
    boolean correctInputValueType = false;

    while (!correctInputValueType) {
        if (inMatning.hasNextInt()) {
            input = Integer.parseInt(inMatning.nextLine());
            correctInputValueType = true;
        } else {
            System.out.println("Inmatningsfel. Vänligen ange ett heltal, t.ex. 5.");
            inMatning.nextLine(); //Rensa inmatning med felaktig datatyp.
        }
    }
    return input;
}

    public static double inputDouble(Scanner inMatning) {
        double input = 0;
        boolean correctInputValueType = false;
        inMatning.useLocale(Locale.US);

        while (!correctInputValueType) {
            if (inMatning.hasNextDouble()) {
                input = Double.parseDouble(inMatning.nextLine());
                correctInputValueType = true;
            } else {
                System.out.println("Inmatningsfel. Vänligen ange en double t.ex. 3 eller 3.25.");
                inMatning.nextLine(); //Rensa inmatning med felaktig datatyp.
            }
        }
        return input;
    }

    public static String inputString(Scanner inMatning) {
        String input = "";
        boolean correctInputValueType = false;

        while (!correctInputValueType) {
            if (inMatning.hasNext()) {
                input = inMatning.nextLine();
                correctInputValueType = true;
            } else {
                System.out.println("Inmatningsfel. Vänligen ange en textsträng t.ex. Västra Storhogna.");
                inMatning.nextLine(); //Rensa inmatning med felaktig datatyp.
            }
        }
        return input;
    }

    public static LocalDate inputDate(Scanner inMatning) {
        LocalDate input = LocalDate.of(2001, 1, 1);
        boolean correctInputValueType = false;

        while (!correctInputValueType) {
            try {
                if (inMatning.hasNext()) {
                    input = LocalDate.parse(inMatning.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                    correctInputValueType = true;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Inmatningsfel. Vänligen ange en ett datum i format t.ex. 2023-09-22.");
            }
        }
        return input;
    }

public int visaMeny() {
    System.out.println("\n------ Meny ------");
    System.out.println("1.\tVisa platser");
    System.out.println("2.\tVisa detaljerad betygssättning för en plats.");
    System.out.println("3.\tLägg till plats");
    System.out.println("4.\tTa bort plats");
    System.out.println("5.\tUppdatera plats");
    System.out.println("6.\tSpara och avsluta\n");
    System.out.print("Ange siffra som motsvarar menyval: ");
    int anvandarVal = inputInt(inMatning);
    return anvandarVal;
}

public void visaBetygssattningsAttributerNatur(int platsNummer) {
    System.out.println("--- Ange den betygssättning du vill uppdatera  ---");
    System.out.println("1.\tVäxtlighet");
    System.out.println("2.\tStigar");
    System.out.println("3.\tBergslighet");
    System.out.println("4.\tVatten");
    System.out.println("5.\tUtsikt");
    System.out.println("6.\tAvbryt");
    System.out.println("Ange siffra som motsvarar menyval: ");

    int menyVal = inputInt(inMatning);
    double betyg;

    switch (menyVal) {
        case 1:
            System.out.println("--- Ange nytt växtlighetsbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om växtlighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 2:
            System.out.println("--- Ange nytt stigbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om stigar saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 3:
            System.out.println("--- Ange nytt bergslighetsbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om bergslighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 4:
            System.out.println("--- Ange nytt vattenbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om vatten saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 5:
            System.out.println("--- Ange nytt utsiktsbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om utsikt saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 6:
            break;
        default:
            System.out.println("Ogiltigt val. Försök igen.");
            visaBetygssattningsAttributerNatur(platsNummer);
        }
    }

public void visaBetygssattningsAttributerBebyggelse(int platsNummer) {
    System.out.println("--- Ange den betygssättning du vill uppdatera  ---");
    System.out.println("1.\tArkitektur");
    System.out.println("2.\tBekvämlighet");
    System.out.println("3.\tInnovativitet");
    System.out.println("4.\tMänskligt bemötande");
    System.out.println("5.\tHistoria");
    System.out.println("6.\tAvbryt");
    System.out.println("Ange siffra som motsvarar menyval: ");

    int menyVal = inputInt(inMatning);
    double betyg;

    switch (menyVal) {
        case 1:
            System.out.println("--- Ange nytt arkitektursbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om arkitektur saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 2:
            System.out.println("--- Ange nytt bekvämlighetsbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om bekvämlighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 3:
            System.out.println("--- Ange nytt innovativitetsbetyg för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om innovativitet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 4:
            System.out.println("--- Ange nytt betyg om mänskligt bemötande för platsen på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om mänskligt bemötande saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 5:
            System.out.println("--- Ange nytt betyg om platsens historia på skala 1.0 till 5.0 ---");
            System.out.println("--- (Ange 0 om historia saknas och/eller dess betygssättning inte är tillämpbar)  ---");
            betyg = inmatningsKontrollBetyg(inputDouble(inMatning));
            platsRegister.updateBetyg(platsNummer, menyVal, betyg);
            visaBetygssattningsAttributerNatur(platsNummer);
            break;
        case 6:
            break;
        default:
            System.out.println("Ogiltigt val. Försök igen.");
            visaBetygssattningsAttributerBebyggelse(platsNummer);
    }
}

public void visaUppdateringsMeny() {
    if (platsRegister.getArrayList().isEmpty()) {
        System.out.println("Inga platser finns registrerade. Lägg till platser. ");
    } else {
        // Hämta indexpos för plats som ska uppdateras.
        System.out.println("--- Ange plats# för platsen som ska uppdateras ---");
        System.out.println("--------------------------------------------------");
        platsRegister.skrivUtInfo();
        int platsNummer = inputInt(inMatning) - 1;
        if (platsNummer + 1 > platsRegister.getArrayList().size() || platsNummer + 1 <= 0) {
            System.out.println(platsNummer + 1 + " är inte en giltigt registrerad plats. Försök igen.");
            visaUppdateringsMeny();
        } else {
            visaAttributMeny(platsNummer);
        }
    }
}

public void visaAttributMeny(int platsNummer) {
    // Hämta attributen som ska uppdateras.
    System.out.println("--- Ange den attribut du vill uppdatera  ---");
    System.out.println("1.\tUppdatera platsens namn");
    System.out.println("2.\tUppdatera besöksdatum");
    System.out.println("3.\tUppdatera platsens betygssättning");
    System.out.println("4.\tAvbryt");
    System.out.println("Ange siffra som motsvarar menyval: ");

    int menyVal = inputInt(inMatning);

    // Kör uppdateringsoperation beroende på vilken attribut som angivits.
    switch (menyVal) {
        case 1:
            System.out.println("--- Ange nytt namn för platsen  ---");
            System.out.println("-----------------------------------");
            String platsNamn = inputString(inMatning);
            platsRegister.updatePlats(platsNummer, menyVal, platsNamn,
                    platsRegister.getPlats(platsNummer).getBesoksDatum());
            visaAttributMeny(platsNummer);
            break;
        case 2:
            System.out.println("--- Ange nytt besöksdatum (enligt följande format: 2023-09-20) ---");
            System.out.println("-----------------------------------------------------------------------------");
            LocalDate besoksDatum = inputDate(inMatning);
            platsRegister.updatePlats(platsNummer, menyVal, platsRegister.getPlats(platsNummer).getPlatsNamn(),
                    besoksDatum);
            visaAttributMeny(platsNummer);
            break;
        case 3:
            if (Objects.equals(platsRegister.getPlats(platsNummer).getPlatsTyp(), "Natur")) {
                visaBetygssattningsAttributerNatur(platsNummer);
            } else if (Objects.equals(platsRegister.getPlats(platsNummer).getPlatsTyp(), "Bebyggelse")) {
                visaBetygssattningsAttributerBebyggelse(platsNummer);
            }
            visaAttributMeny(platsNummer);
            break;
        case 4:
            break;
        default:
            System.out.println("Ogiltigt val. Försök igen.");
            visaAttributMeny(platsNummer);
    }
}

public void setPlatsRegister(Platser platsRegister) {
    this.platsRegister = platsRegister;
}

public void visaPlatser() {
    System.out.println("--- Visa platser ---");
    System.out.println("----------------------");
    platsRegister.skrivUtInfo();
}

public void visaDetaljeradBetygssattning() {
    if (platsRegister.getArrayList().isEmpty()) {
        System.out.println("Inga platser finns registrerade. Lägg till platser. ");
    } else {

    System.out.println("--- Ange plats# av den plats du vill se detaljerad betygssättning för ---");
    System.out.println("--------------------------------------------------------------------------");
    platsRegister.skrivUtInfo();
    int platsNummer = inputInt(inMatning) - 1;
    if (platsNummer + 1 > platsRegister.getArrayList().size() || platsNummer + 1 <= 0) {
        System.out.println(platsNummer + 1 + " är inte en giltigt registrerad plats. Försök igen.");
        visaDetaljeradBetygssattning();
    } else {
        platsRegister.skrivUtDetaljeradBetygssattning(platsNummer);
        }
    }
}

public double inmatningsKontrollBetyg(double inmatning) {
    while ((inmatning < 1.0 || inmatning  > 5.0) && inmatning != 0.0) {
        System.out.println("Inmatningsfel. Vänligen ange betyg i skala 1.0 till 5.0");
        inmatning = inputDouble(inMatning);
    }
    return inmatning;
}

    public int inmatningsKontrollPlatsTyp(int inmatning) {
        while (inmatning < 1 || inmatning  > 2) {
            System.out.println("Inmatningsfel. Vänligen ange 1 för natur, eller 2 för bebyggelse.");
            inmatning = inputInt(inMatning);
        }
        return inmatning;
    }

public void laggTillPlats() {
    System.out.println("--- Lägg till plats genom att ange platsens namn  ---");
    System.out.println("-------------------------------------------------");
    String platsNamn = inputString(inMatning);
    System.out.println("--- Ange platstyp.   ---");
    System.out.println("1.\tNatur");
    System.out.println("2.\tBebyggelse");
    System.out.println("Ange siffra som motsvarar menyval: ");

    int menyVal = inmatningsKontrollPlatsTyp(inputInt(inMatning));
    String platsTyp;

    if (menyVal == 1) {
        platsTyp = "Natur";
        laggTillNatur(platsNamn, platsTyp);
    } else if (menyVal == 2) {
        platsTyp = "Bebyggelse";
        laggTillBebyggelse(platsNamn, platsTyp);
    }
  }

public void laggTillNatur(String platsNamn, String platsTyp) {
    System.out.println("--- Ange datumet då du besökte platsen enligt följande format: 2023-09-20 ---");
    System.out.println("-----------------------------------------------------------------------------");
    LocalDate besoksDatum = inputDate(inMatning);

    // Betygssättning och beräkning av helhetsbetyg
    System.out.println("--- Ange betyg av platsens växtlighet på skala 1.0 till 5.0 ---");
    System.out.println("--- (Ange 0 om växtlighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
    double vaxtlighetsBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

    System.out.println("--- Ange tillgång till, och nivån för platsens stigar på skala 1.0 till 5.0 ---");
    System.out.println("--- (Ange 0 om stigar saknas och/eller dess betygssättning inte är tillämpbar)  ---");
    double stigBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

    System.out.println("--- Ange betyg av platsens bergslighet på skala 1.0 till 5.0 ---");
    System.out.println("--- (Ange 0.0 om bergslighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
    double bergslighetsBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

    System.out.println("--- Ange betyg av platsens tillgång till, och nivån av naturligt vatten, " +
            "t.ex. bäckar, åar, sjöar, hav, etc. Skala 1.0 till 5.0 ---");
    System.out.println("--- (Ange 0.0 om vatten saknas och/eller dess betygssättning inte är tillämpbar)  ---");
    double vattenBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

    System.out.println("--- Ange betyg av platsens utsikter på skala 1.0 till 5.0 ---");
    System.out.println("--- (Ange 0.0 om utsikter saknas och/eller dess betygssättning inte är tillämpbar)  ---");
    double utsiktsBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

    platsRegister.addPlats(platsNamn, platsTyp, besoksDatum,
            vaxtlighetsBetyg, stigBetyg, bergslighetsBetyg, vattenBetyg, utsiktsBetyg);
}

    public void laggTillBebyggelse(String platsNamn, String platsTyp) {
        System.out.println("--- Ange datumet då du besökte platsen enligt följande format: 2023-09-20 ---");
        System.out.println("-----------------------------------------------------------------------------");
        LocalDate besoksDatum = inputDate(inMatning);

        // Betygssättning och beräkning av helhetsbetyg
        System.out.println("--- Ange betyg om platsens arkitektur på skala 1.0 till 5.0 ---");
        System.out.println("--- (Ange 0 om arkitektur saknas och/eller dess betygssättning inte är tillämpbar)  ---");
        double arkitektursBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

        System.out.println("--- Ange betyg om platsens bekvämlighet på skala 1.0 till 5.0 ---");
        System.out.println("--- (Ange 0 om bekvämlighet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
        double bekvamlighetsBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

        System.out.println("--- Ange betyg av innovativiteten för platsen på skala 1.0 till 5.0 ---");
        System.out.println("--- (Ange 0.0 om innovativitet saknas och/eller dess betygssättning inte är tillämpbar)  ---");
        double innovativitetsBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

        System.out.println("--- Ange betyg av mänskligt bemötandet på platsen på skala 1.0 till 5.0 ---");
        System.out.println("--- (Ange 0.0 om mänskligt bemötande saknas och/eller dess betygssättning inte är tillämpbar)  ---");
        double manskligtBemotandeBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

        System.out.println("--- Ange betyg om platsens historia på skala 1.0 till 5.0 ---");
        System.out.println("--- (Ange 0.0 om historia saknas och/eller dess betygssättning inte är tillämpbar)  ---");
        double historiaBetyg = inmatningsKontrollBetyg(inputDouble(inMatning));

        platsRegister.addPlats(platsNamn, platsTyp, besoksDatum,
                arkitektursBetyg, bekvamlighetsBetyg, innovativitetsBetyg, manskligtBemotandeBetyg, historiaBetyg);
    }

    public void taBortPlats() {
        if (platsRegister.getArrayList().isEmpty()) {
            System.out.println("Inga platser finns registrerade. Lägg till platser. ");
        } else {
        visaPlatser();
        System.out.println("\n--- Ange plats# för platsen som ska tas bort. Ange 0 för att avbryta ---");
        int platsNummer = inputInt(inMatning) - 1;
        if (platsNummer + 1 > platsRegister.getArrayList().size() || platsNummer + 1 < 0) {
            System.out.println(platsNummer + 1 + " är inte en giltigt registrerad plats. Försök igen.");
            taBortPlats();
        } else if (platsNummer == -1) { //Avbryt om platsNummer är -1. Se även deklaration av platsNummer.
            return;
        } else {
            platsRegister.removePlats(platsNummer);
        }
    }
}

public void avsluta(String filNamn) {
    System.out.println("--- Programmet avslutas. ---");
    System.out.println("----------------------------");
    try {
        platsRegister.writeToFile(filNamn);
        System.out.println("Platser har sparats ned i fil: " + filNamn);

    } catch(IOException ex) {
        System.out.println("Fel vid filregistrering av platser i samband med avslutning av programmet. " +
                "Registrering till fil " + filNamn + " försöktes.");
        }
    }
}

