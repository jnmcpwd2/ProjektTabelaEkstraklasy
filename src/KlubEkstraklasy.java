public class KlubEkstraklasy extends Klub {
    private String stadion;

    public KlubEkstraklasy(String nazwa, String stadion) {
        super(nazwa, "Ekstraklasa");
        this.stadion = stadion;
    }

    public void wyswietlInfo() {
        System.out.println("[Ekstraklasa] " + nazwa + " - Stadion: " + stadion + " - Punkty: " + obliczPunkty());
    }
}
