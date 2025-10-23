public class Klub implements IStatystyki {
    protected String nazwa;
    protected String liga;
    protected int zwyciestwa;
    protected int remisy;
    protected int porazki;

    public Klub(String nazwa, String liga) {
        this.nazwa = nazwa;
        this.liga = liga;
    }

    public void dodajZwyciestwo(){
        zwyciestwa++;
    }
    public void dodajRemis(){
        remisy++;
    }
    public void dodajPorażkę(){
        porazki++;
    }

    public int obliczPunkty() {
        return zwyciestwa * 3 + remisy;
    }

    public String getLiga() {
        return liga;
    }

    public void wyswietlInfo() {
        System.out.println(nazwa + " (" + liga + ") - Punkty: " + obliczPunkty());
    }
}
