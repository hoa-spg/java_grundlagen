public class Wohnung {

    private String adresse;
    private Mieter mieter;
    private int miete;
    private int mieteinnahmen;

    public Wohnung() {
        setAdresse("n/a");
        setMiete(800);
        mieteinnahmen = 0;
    }

    public Wohnung(String adresse, int miete) {
        setAdresse(adresse);
        setMiete(miete);
        mieteinnahmen = 0;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        if (adresse != null && !adresse.isBlank()) {
            this.adresse = adresse;
        } else {
            System.out.println("Fehler: ungueltige Adresse: " + adresse);
        }
    }

    public Mieter getMieter() {
        return mieter;
    }

    public void setMieter(Mieter mieter) {
        this.mieter = mieter;
    }

    public int getMiete() {
        return miete;
    }

    public void setMiete(int miete) {
        if (miete >= 0) {
            this.miete = miete;
        } else {
            System.out.println("Fehler: ungueltige Miete: " + miete);
        }
    }

    // keine Set-Methode: wird nur von mieteEinheben verändert
    public int getMieteinnahmen() {
        return mieteinnahmen;
    }

    // ruft bezahlen des Mieters auf, gibt die Zahlung aus und
    // addiert sie zu den Mieteinnahmen
    public void mieteEinheben() {
        // TODO
    }

    // entfernt den Mieter (falls vorhanden)
    public void mieterKuendigen() {
        // TODO
    }

    public String toString() {
        // TODO: toString des Mieters verwenden
        return "";
    }

    public void print() {
        System.out.println(this);
    }
}
