package register;

public class Natur extends Plats {
    // Betygssättningsvariabler
    Double vaxtlighetsBetyg; Double stigBetyg; Double bergslighetsBetyg; Double vattenBetyg; Double utsiktsBetyg;

    public double getVaxtlighetsBetyg() {
        return vaxtlighetsBetyg;
    }

    public void setVaxtlighetsBetyg(double vaxtlighetsBetyg) {
        this.vaxtlighetsBetyg = vaxtlighetsBetyg;
    }

    public double getStigBetyg() {
        return stigBetyg;
    }

    public void setStigBetyg(double stigBetyg) {
        this.stigBetyg = stigBetyg;
    }
    public double getBergslighetsBetyg() {
        return bergslighetsBetyg;
    }

    public void setBergslighetsBetyg(double bergslighetsBetyg) {
        this.bergslighetsBetyg = bergslighetsBetyg;
    }
    public double getVattenBetyg() {
        return vattenBetyg;
    }

    public void setVattenBetyg(double vattenBetyg) {
        this.vattenBetyg = vattenBetyg;
    }
    public double getUtsiktsBetyg() {
        return utsiktsBetyg;
    }

    public void setUtsiktsBetyg(double utsiktsBetyg) {
        this.utsiktsBetyg = utsiktsBetyg;
    }

    public void helHetsbetyg() {
        double [] betygssattning = {vaxtlighetsBetyg, stigBetyg, bergslighetsBetyg, vattenBetyg, utsiktsBetyg};
        double sum = 0.0;
        int betygsAntal = 0;
        for (double betyg: betygssattning) {
            if (betyg != 0) {
                sum += betyg;
                betygsAntal ++;
            }
        }
        if (betygsAntal == 0) {
            betygsAntal = 1;}
        helhetsBetyg = sum / betygsAntal;
    }
}
