package register;

public class Bebyggelse extends Plats {
    // Betygssättningsvariabler
    Double arkitektursBetyg; Double bekvamlighetsBetyg; Double innovativitetsBetyg;
    Double manskligtBemotandeBetyg; Double historiaBetyg;

    public double getArkitektursBetyg() {
        return arkitektursBetyg;
    }

    public void setArkitektursBetyg(double arkitektursBetyg) {
        this.arkitektursBetyg = arkitektursBetyg;
    }

    public double getBekvamlighetsBetyg() {
        return bekvamlighetsBetyg;
    }

    public void setBekvamlighetsBetyg(double bekvamlighetsBetyg) {
        this.bekvamlighetsBetyg = bekvamlighetsBetyg;
    }
    public double getInnovativitetsBetyg() {
        return innovativitetsBetyg;
    }

    public void setInnovativitetsBetyg(double innovativitetsBetyg) {
        this.innovativitetsBetyg = innovativitetsBetyg;
    }
    public double getManskligtBemotandeBetyg() {
        return manskligtBemotandeBetyg;
    }

    public void setManskligtBemotandeBetyg(double manskligtBemotandeBetyg) {
        this.manskligtBemotandeBetyg = manskligtBemotandeBetyg;
    }
    public double getHistoriaBetyg() {
        return historiaBetyg;
    }

    public void setHistoriaBetyg(double historiaBetyg) {
        this.historiaBetyg = historiaBetyg;
    }

    public void helHetsbetyg() {
        double [] betygssattning = {arkitektursBetyg, bekvamlighetsBetyg, innovativitetsBetyg,
                manskligtBemotandeBetyg, historiaBetyg};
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
