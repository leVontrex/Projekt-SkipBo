public class main {

    static Fenster fenster;

    public static void main(String[] args) throws InterruptedException {

        fenster = new Fenster();

        fenster.AM.bestaetigen.addActionListener(e -> {
            fenster.AM.Auslesen();
            fenster.SpielPanelLaden();
        });

        while (!fenster.SpielStarten){
           Thread.sleep(1000);
        }

        Spielen Spielen1 = new Spielen(fenster.AM.AnzahlKartenSpielerStapel, fenster.AM.AnzahlGegner, fenster.AM.KartenSatz);
    }
}




