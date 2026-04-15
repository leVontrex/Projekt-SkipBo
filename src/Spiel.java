import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;


public class Spiel {

    public ArrayList<Karte> ZiehStapel = new ArrayList<>();
    public ArrayList<Karte>[] AblegeStapel = new ArrayList[4];

    public Gegner[] GegnerArray;

    public KartenDeck KartenDeck1;
    public Spieler Spieler1;

    int KartenAnzahlSpielerStapel = 10;
    int AnzahlGegner = 3;
    int KartenSatz = 0;
    public int[] xPositionAblegeStapel = new int[4];
    public int[] yPositionAblegeStapel = new int[4];
    public int xPositionZiehstapel = 956;
    public int yPositionZiehStapel = 483;

    public SelectionManager selectionManager;

    public Spiel(int KartenAnzahlSpielerStapelp, int AnzahlGegnerp, int KartenSatzp) {

        for(int i = 0; i <4; i++){
            xPositionAblegeStapel[i] = (556 + i * 100);
            yPositionAblegeStapel[i] = 483;
        }

        KartenAnzahlSpielerStapel = KartenAnzahlSpielerStapelp;
        AnzahlGegner = AnzahlGegnerp;
        KartenSatz = KartenSatzp;
        GegnerArray = new Gegner[AnzahlGegner];

        for(int i = 0; i < AnzahlGegner; i++){
            GegnerArray[i] = new Gegner(i);

        }

        Spieler1 = new Spieler();
        KartenDeck1 = new KartenDeck(); //Erzeugt Objekt KartenDeck

        for (int i = 0; i < 4; i++) {
            AblegeStapel[i] = new ArrayList<Karte>();
        }

    }

    public void SpielStarten() throws InterruptedException {

        KartenDeck1.DeckErzeugen(KartenAnzahlSpielerStapel, AnzahlGegner, KartenSatz);
        KartenDeck1.mischen();
        KartenDeck1.austeilen(KartenAnzahlSpielerStapel);

        main.fenster.SpielPanelInitalisieren();
        selectionManager = new SelectionManager();

        for (int i = 0; i <= AnzahlGegner; i++) {
            KartenDeck1.AnfangsKartenLaden(i, KartenSatz);
        }

        while (true) {

            Thread.sleep(1000);

            if (!Spielen.Spiel1.Spieler1.IstAmZug) {

                for (int i = 0; i < GegnerArray.length; i++) {
                    GegnerArray[i].KarteLegen(i + 1);
                }

                Spielen.Spiel1.Spieler1.DarfZiehen = true;
                Spielen.Spiel1.Spieler1.IstAmZug = true;
            }
        }
    }

    public boolean ZugPrüfen(int wert1, Karte Karte){

        if((wert1 - Karte.value == wert1 || wert1 - Karte.value == -1) && !Karte.abgelget){
            return true;
        }
        else{
            return false;
        }
    }
    public void KartenZurücklegen(int AblegeStapelIndex){

        for (int i = 0; i < 12; i++) {
            KartenDeck1.add(AblegeStapel[AblegeStapelIndex].get(i));
        }

        main.fenster.SpielPanel.remove(AblegeStapel[AblegeStapelIndex].get(AblegeStapel[AblegeStapelIndex].size() - 1));
        AblegeStapel[AblegeStapelIndex].clear();
    }

    public void AblegeStapelGrößePrüfen() throws InterruptedException {

        for(int i = 0; i < 4; i++){

            if(AblegeStapel[i].size() >= 12){
                TimeUnit.SECONDS.sleep((long) 0.5);
                KartenZurücklegen(i);
                main.fenster.GroesseAblegeStapel[i].setText(Integer.toString(AblegeStapel[i].size()));
            }
        }
    }

    public void Gewonnen(int Sieger){

        JTextField textfeld = new JTextField("Spieler " + Sieger + " hat gewonnen!");
        Font font = textfeld.getFont();
        textfeld.setFont(new Font(font.getFontName(), font.getStyle(), 36));
        textfeld.setBorder(null);
        textfeld.setBounds(0, -100,  1600, 900);
        textfeld.setForeground(Color.white);
        textfeld.setHorizontalAlignment(JTextField.CENTER);
        textfeld.setEditable(false);
        textfeld.setVisible(true);
        textfeld.setOpaque(false);
        textfeld.setHighlighter(null);

        JButton Beenden = new JButton();
        Beenden.addMouseListener( new MouseAdapter()
        {
            public void mouseClicked( MouseEvent aEv ) {
                System.exit(0);
            }
        });
        Beenden.setText("Spiel Beenden");
        Beenden.setBounds(700, 375, 200, 50);

        main.fenster.SpielPanel.add(Beenden);
        main.fenster.SpielPanel.add(textfeld);
    }
}
