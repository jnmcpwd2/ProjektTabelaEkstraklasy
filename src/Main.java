public class Main {
    public static void main(String[] args) {
        KlubEkstraklasy jagiellonia = new KlubEkstraklasy("Jagiellonia Białystok", "Stadion Miejski w Białymstoku");
        KlubEkstraklasy gornik = new KlubEkstraklasy("Górnik Zabrze", "Arena Zabrze");
        KlubEkstraklasy cracovia = new KlubEkstraklasy("Cracovia", "Stadion Cracovii im. Józefa Piłsudskiego");
        KlubEkstraklasy wislaPlock = new KlubEkstraklasy("Wisła Płock", "Stadion im. Kazimierza Górskiego");
        KlubEkstraklasy korona = new KlubEkstraklasy("Korona Kielce", "Suzuki Arena");
        KlubEkstraklasy lech = new KlubEkstraklasy("Lech Poznań", "Stadion Miejski w Poznaniu");
        KlubEkstraklasy zaglebie = new KlubEkstraklasy("Zagłębie Lubin", "Stadion Zagłębia Lubin");
        KlubEkstraklasy widzew = new KlubEkstraklasy("Widzew Łódź", "Stadion Widzewa");
        KlubEkstraklasy legia = new KlubEkstraklasy("Legia Warszawa", "Stadion Wojska Polskiego");
        KlubEkstraklasy radomiak = new KlubEkstraklasy("Radomiak Radom", "Stadion MOSiR Radom");
        KlubEkstraklasy rakow = new KlubEkstraklasy("Raków Częstochowa", "Stadion Rakowa");
        KlubEkstraklasy pogon = new KlubEkstraklasy("Pogoń Szczecin", "Stadion im. Floriana Krygiera");
        KlubEkstraklasy arka = new KlubEkstraklasy("Arka Gdynia", "Stadion Miejski w Gdyni");
        KlubEkstraklasy gksKatowice = new KlubEkstraklasy("GKS Katowice", "Stadion Miejski w Katowicach");
        KlubEkstraklasy motor = new KlubEkstraklasy("Motor Lublin", "Arena Lublin");
        KlubEkstraklasy lechia = new KlubEkstraklasy("Lechia Gdańsk", "Polsat Plus Arena Gdańsk");
        KlubEkstraklasy brukbet = new KlubEkstraklasy("Bruk-Bet Termalica", "Stadion Bruk-Betu Termaliki");
        KlubEkstraklasy piast = new KlubEkstraklasy("Piast Gliwice", "Stadion Miejski w Gliwicach");




        Klub1Liga wislaKrakow = new Klub1Liga("Wisła Kraków", "Stadion Miejski im. Henryka Reymana");
        Klub1Liga slask = new Klub1Liga("Śląsk Wrocław", "Tarczyński Arena Wrocław");
        Klub1Liga wieczysta = new Klub1Liga("Wieczysta Kraków", "Stadion Wieczystej Kraków");
        Klub1Liga pogonGrodzisk = new Klub1Liga("Pogoń Grodzisk Mazowiecki", "Stadion Pogoni Grodzisk");
        Klub1Liga chrobry = new Klub1Liga("Chrobry Głogów", "Stadion Chrobrego Głogów");
        Klub1Liga polonia = new Klub1Liga("Polonia Warszawa", "Stadion Polonii Warszawa");
        Klub1Liga stal = new Klub1Liga("Stal Rzeszów", "Stadion Miejski w Rzeszowie");
        Klub1Liga lks = new Klub1Liga("ŁKS Łódź", "Stadion im. Władysława Króla");
        Klub1Liga odra = new Klub1Liga("Odra Opole", "Stadion Miejski w Opolu");
        Klub1Liga ruch = new Klub1Liga("Ruch Chorzów", "Stadion Śląski");
        Klub1Liga pogonSiedlce = new Klub1Liga("Pogoń Siedlce", "Stadion ROSRRiT w Siedlcach");
        Klub1Liga miedz = new Klub1Liga("Miedź Legnica", "Stadion im. Orła Białego");
        Klub1Liga poloniaBytom = new Klub1Liga("Polonia Bytom", "Stadion im. Edwarda Szymkowiaka");
        Klub1Liga gksTychy = new Klub1Liga("GKS Tychy", "Stadion Miejski w Tychach");
        Klub1Liga puszcza = new Klub1Liga("Puszcza Niepołomice", "Stadion Miejski w Niepołomicach");
        Klub1Liga stalMielec = new Klub1Liga("Stal Mielec", "Stadion Miejski w Mielcu");
        Klub1Liga gornikLeczna = new Klub1Liga("Górnik Łęczna", "Stadion Górnika Łęczna");
        Klub1Liga znicz = new Klub1Liga("Znicz Pruszków", "Stadion Znicza Pruszków");


        KlubAmatorski gks = new KlubAmatorski("GKS Brzeziny");
        KlubAmatorski odraWodzislawSlaski = new KlubAmatorski("Odra Wodzisław Śląski");

        new Mecz(legia, lech, 0, 5);
        new Mecz(gksKatowice, legia, 0, 5);
        new Mecz(lks, ruch, 10, 0);
        new Mecz(gks, odraWodzislawSlaski, 1, 2);

        System.out.println("\nTabela Ekstraklasy:");
        legia.wyswietlInfo();
        lech.wyswietlInfo();

        System.out.println("\nTabela 1 Ligi:");
        lks.wyswietlInfo();

        System.out.println("\nPozostałe Kluby:");
        odraWodzislawSlaski.wyswietlInfo();
    }
}
