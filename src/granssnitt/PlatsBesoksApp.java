package granssnitt;

import register.Platser;
import java.io.IOException;

public class PlatsBesoksApp {
    public static void main(String[] args) {

        Platser platsRegister = new Platser();
        PlatsMeny meny = new PlatsMeny();
        meny.setPlatsRegister(platsRegister);

        try {
            platsRegister.readFromFile("platser.csv");
        } catch (IOException ex) {
            System.out.println("Det uppstod problem vid läsning av filen.");
        }

        int menyVal = 0;
        while (menyVal != 6) {
            menyVal = meny.visaMeny();
            switch (menyVal) {
                case 1:
                    meny.visaPlatser(); // no diff
                    break;
                case 2:
                    meny.visaDetaljeradBetygssattning(); // olika operationer beroende på platstyp. Kanske går att rationalisera om betygssättning lagras i lista i Plats.
                    break;
                case 3:
                    meny.laggTillPlats(); // olika operationer beroende på platstyp
                    break;
                case 4:
                    meny.taBortPlats(); // no diff
                    break;
                case 5:
                    meny.visaUppdateringsMeny(); // olika operationer beroende på platstyp
                    break;
                case 6:
                    meny.avsluta("platser.csv"); // no diff
                    System.exit(0);
                    break;
                default:
                    System.out.println("Ogiltigt val. Försök igen.");

            }
        }

            }
        }