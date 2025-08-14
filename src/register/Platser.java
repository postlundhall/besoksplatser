package register;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Platser {

    private final List<Plats> platser;

    public Platser() {
        platser = new ArrayList<>();
    }

    public void addPlats(String platsNamn, String platsTyp, LocalDate besoksDatum, double betyg1, double betyg2,
                         double betyg3, double betyg4, double betyg5) {

        if (Objects.equals(platsTyp, "Natur")) {
            Natur nyPlats = new Natur();
            nyPlats.setPlatsNamn(platsNamn);
            nyPlats.setPlatsTyp(platsTyp);
            nyPlats.setBesoksDatum(besoksDatum);
            nyPlats.setVaxtlighetsBetyg(betyg1);
            nyPlats.setStigBetyg(betyg2);
            nyPlats.setBergslighetsBetyg(betyg3);
            nyPlats.setVattenBetyg(betyg4);
            nyPlats.setUtsiktsBetyg(betyg5);
            nyPlats.helHetsbetyg();
            platser.add(nyPlats);
        } else if (Objects.equals(platsTyp, "Bebyggelse")) {
            Bebyggelse nyPlats = new Bebyggelse();
            nyPlats.setPlatsNamn(platsNamn);
            nyPlats.setPlatsTyp(platsTyp);
            nyPlats.setBesoksDatum(besoksDatum);
            nyPlats.setArkitektursBetyg(betyg1);
            nyPlats.setBekvamlighetsBetyg(betyg2);
            nyPlats.setInnovativitetsBetyg(betyg3);
            nyPlats.setManskligtBemotandeBetyg(betyg4);
            nyPlats.setHistoriaBetyg(betyg5);
            nyPlats.helHetsbetyg();
            platser.add(nyPlats);
        }
    }

    public void updatePlats(int index, int attribut, String platsNamn, LocalDate besoksDatum) {
        Plats uppdateringsPlats = platser.get(index);
        if (Objects.equals(attribut, 1)) {
            uppdateringsPlats.setPlatsNamn(platsNamn);
        } else if (Objects.equals(attribut, 2)) {
            uppdateringsPlats.setBesoksDatum(besoksDatum);
        }
    }

    public void removePlats(int index) {
        platser.remove(index);
    }


    public Plats getPlats(int index) {
        return platser.get(index);
    }

    public List<Plats> getArrayList() {
        return platser;
    }

    public void updateBetyg(int index, int attributVal, double betyg) {
        if (Objects.equals(this.getPlats(index).getPlatsTyp(), "Natur")) {
            Natur uppdateringsNaturPlats = (Natur) this.getPlats(index);
            switch (attributVal) {
                case 1:
                    uppdateringsNaturPlats.setVaxtlighetsBetyg(betyg);
                    uppdateringsNaturPlats.helHetsbetyg();
                    break;
                case 2:
                    uppdateringsNaturPlats.setStigBetyg(betyg);
                    uppdateringsNaturPlats.helHetsbetyg();
                    break;
                case 3:
                    uppdateringsNaturPlats.setBergslighetsBetyg(betyg);
                    uppdateringsNaturPlats.helHetsbetyg();
                    break;
                case 4:
                    uppdateringsNaturPlats.setVattenBetyg(betyg);
                    uppdateringsNaturPlats.helHetsbetyg();
                    break;
                case 5:
                    uppdateringsNaturPlats.setUtsiktsBetyg(betyg);
                    uppdateringsNaturPlats.helHetsbetyg();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Ogiltigt val. Försök igen.");
                    break;
            }
            } else if (Objects.equals(this.getPlats(index).getPlatsTyp(), "Natur")) {
            Bebyggelse uppdateringsBebyggelsePlats = (Bebyggelse) this.getPlats(index);
                switch (attributVal) {
                    case 1:
                        uppdateringsBebyggelsePlats.setArkitektursBetyg(betyg);
                        uppdateringsBebyggelsePlats.helHetsbetyg();
                        break;
                    case 2:
                        uppdateringsBebyggelsePlats.setBekvamlighetsBetyg(betyg);
                        uppdateringsBebyggelsePlats.helHetsbetyg();
                        break;
                    case 3:
                        uppdateringsBebyggelsePlats.setInnovativitetsBetyg(betyg);
                        uppdateringsBebyggelsePlats.helHetsbetyg();
                        break;
                    case 4:
                        uppdateringsBebyggelsePlats.setManskligtBemotandeBetyg(betyg);
                        uppdateringsBebyggelsePlats.helHetsbetyg();
                        break;
                    case 5:
                        uppdateringsBebyggelsePlats.setHistoriaBetyg(betyg);
                        uppdateringsBebyggelsePlats.helHetsbetyg();
                        break;
                    default:
                        System.out.println("Ogiltigt val. Försök igen.");
                        break;
        }
    }

    }
    public void readFromFile(String filNamn) throws IOException {
        BufferedReader textFil = new BufferedReader(new FileReader(filNamn));
        String radInnehall;

        while ((radInnehall = textFil.readLine()) != null) {
            String[] ord = radInnehall.split(",");
            String platsNamn = ord[0];
            String platsTyp = ord[1];
            LocalDate besoksDatum = LocalDate.parse(ord[2], DateTimeFormatter.ofPattern(("yyyy-MM-dd")));
            double betyg1 = Double.parseDouble(ord[3]);
            double betyg2 = Double.parseDouble(ord[4]);
            double betyg3 = Double.parseDouble(ord[5]);
            double betyg4 = Double.parseDouble(ord[6]);
            double betyg5 = Double.parseDouble(ord[7]);

            this.addPlats(platsNamn, platsTyp, besoksDatum, betyg1, betyg2, betyg3, betyg4, betyg5);
        }
        textFil.close();
    }
    public void writeToFile(String filNamn) throws IOException {
        if (filNamn == null) {
            filNamn = "platser.csv";
        }
        FileWriter fw = new FileWriter(filNamn);
        BufferedWriter bw = new BufferedWriter(fw);
        for (Plats p: platser) {
            String radInnehall = p.getPlatsNamn() + "," + p.getPlatsTyp() + "," + p.getBesoksDatum() + ",";
            if (p instanceof Natur n) {
                radInnehall = radInnehall + n.getVaxtlighetsBetyg() + "," + n.getStigBetyg()
                        + "," + n.getBergslighetsBetyg() + "," + n.getVattenBetyg() + "," + n.getUtsiktsBetyg()
                        + "," + p.getHelhetsBetyg();
            } else if (p instanceof Bebyggelse b) {
                radInnehall = radInnehall + b.getArkitektursBetyg() + "," + b.getBekvamlighetsBetyg()
                        + "," + b.getInnovativitetsBetyg() + "," + b.getManskligtBemotandeBetyg()
                        + "," + b.getHistoriaBetyg() + "," + p.getHelhetsBetyg();
            }
            bw.write(radInnehall);
            bw.newLine();
        }
        bw.close();
    }

    public void skrivUtInfo() {
        System.out.printf("%-3s%-25s%-15s%.12s%n", "#", "Plats", "Besöksdatum", "Helhetsbetyg");

        int i = 1;

        for (Plats p : platser) {
            String info = String.format("%-3d%-25s%-15s%.2f", i, p.getPlatsNamn(), p.getBesoksDatum(), p.getHelhetsBetyg());
            i++;
            System.out.println(info);

        }
    }

    public void skrivUtDetaljeradBetygssattning(int index) {
        System.out.println("#\tPlats\t\t\tBesöksdatum\t\tHelhetsbetyg");
        Plats p = platser.get(index);

        System.out.println("Helhetsbetyget " + p.getHelhetsBetyg() + " för " + p.getPlatsNamn() +
                " är genomsnittet av följande betygssättning\ndär betyg 0.0 ej räknas in:\n" +
                "-----------------------------------------------------------------------------");
        if (p instanceof Natur n) {
            String detaljeradBetygssattning = "Växtlighetsbetyg: " + n.getVaxtlighetsBetyg() +
                    "\nStigbetyg: " + n.getStigBetyg() + "\nBergslighetsbetyg: " + n.getBergslighetsBetyg() +
                    "\nVattenbetyg: " + n.getVattenBetyg() + "\nUtsiktsbetyg: " + n.getUtsiktsBetyg();
            System.out.println(detaljeradBetygssattning);

        } else if (p instanceof Bebyggelse b) {
            String detaljeradBetygssattning = "Arkitektursbetyg: " + b.getArkitektursBetyg() +
                    "\nBekvämlighetsbetyg: " + b.getBekvamlighetsBetyg() + "\nInnovativitetsbetyg: " + b.getInnovativitetsBetyg() +
                    "\nBetyg om mänskligt bemötande: " + b.getManskligtBemotandeBetyg()
                    + "\nBetyg om platsens historia: " + b.getHistoriaBetyg();
            System.out.println(detaljeradBetygssattning);
        }
    }

}
