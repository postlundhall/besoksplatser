package register;

import java.time.LocalDate;

public class Plats {

    String platsNamn;
    String platsTyp;
    LocalDate besoksDatum;
    Double helhetsBetyg;

    public String getPlatsNamn() {
        return platsNamn;
    }

    public void setPlatsNamn(String platsNamn) {
        this.platsNamn = platsNamn;
    }

    public String getPlatsTyp() {
        return platsTyp;
    }

    public void setPlatsTyp(String platsTyp) {
        this.platsTyp = platsTyp;
    }

    public LocalDate getBesoksDatum() {
        return besoksDatum;
    }

    public void setBesoksDatum(LocalDate besoksDatum) {
        this.besoksDatum = besoksDatum;
    }

    public double getHelhetsBetyg() {
        return helhetsBetyg;
    }
    public void setHelhetsBetyg(double helhetsBetyg) {
        this.helhetsBetyg = helhetsBetyg;
    }

}