public class Mecz {
    private Klub klubA;
    private Klub klubB;
    private int goleA;
    private int goleB;

    public Mecz(Klub klubA, Klub klubB, int goleA, int goleB) {
        this.klubA = klubA;
        this.klubB = klubB;
        this.goleA = goleA;
        this.goleB = goleB;

        if (czyTaSamaLiga()){
            aktualizujWynik();
        }else{
            System.out.println("Mecz niemożliwy: " + klubA.nazwa + " (" + klubA.getLiga() + ") nie może grać z " + klubB.nazwa + " (" + klubB.getLiga() + ")");
        }
    }

    private boolean czyTaSamaLiga() {
        return klubA.getLiga().equals(klubB.getLiga());
    }

    private void aktualizujWynik() {
        if (goleA > goleB) {
            klubA.dodajZwyciestwo();
            klubB.dodajPorażkę();
        } else if (goleA < goleB) {
            klubB.dodajZwyciestwo();
            klubA.dodajPorażkę();
        } else {
            klubA.dodajRemis();
            klubB.dodajRemis();
        }
    }
}
