void main() {
    Mieter anna = new Mieter("Anna Berger", 2000);
    Wohnung wohnung = new Wohnung("Hauptstraße 12/3", 800);

    wohnung.setMieter(anna);
    wohnung.print();

    // TODO: alle Methoden von Mieter und Wohnung testen
}
