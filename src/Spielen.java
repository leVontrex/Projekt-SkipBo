public class Spielen {
public static Spiel Spiel1;

    public Spielen(int KartenAnzahlSpielerStapel, int AnzahlGegner, int KartenSatz) throws InterruptedException {

            Spiel1 = new Spiel(KartenAnzahlSpielerStapel, AnzahlGegner, KartenSatz);
            Spiel1.SpielStarten();

    }
}