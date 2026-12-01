public class Mieter {

    private String name;
    private int geld;

    public Mieter() {
        setName("n/a");
        setGeld(0);
    }

    public Mieter(String name, int geld) {
        setName(name);
        setGeld(geld);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Fehler: ungueltiger Name: " + name);
        }
    }

    public int getGeld() {
        return geld;
    }

    public void setGeld(int geld) {
        if (geld >= 0) {
            this.geld = geld;
        } else {
            System.out.println("Fehler: ungueltiges Geld: " + geld);
        }
    }

    // bucht betrag vom Geld ab, falls genug vorhanden ist,
    // und liefert den bezahlten Betrag.
    // Sonst: Fehlermeldung und Rückgabewert -1
    public int bezahlen(int betrag) {
        // TODO
        return -1;
    }

    public String toString() {
        // TODO
        return "";
    }

    public void print() {
        System.out.println(this);
    }
}
