public class Klub1Liga extends Klub {
    private String stadion;

    public Klub1Liga(String nazwa, String stadion) {
        super(nazwa, "1 Liga");
        this.stadion = stadion;
    }

    public void wyswietlInfo() {
        System.out.println("[1 Liga] " + nazwa + " - Stadion: " + stadion + " - Punkty: " + obliczPunkty());
    }
}
