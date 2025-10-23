public class KlubAmatorski extends Klub {
    public KlubAmatorski(String nazwa) {
        super(nazwa, "Amatorska");
    }

    public void wyswietlInfo() {
        System.out.println("[Amatorski] " + nazwa + " - Punkty: " + obliczPunkty());
    }
}
