import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class KartenDeck extends ArrayList<Karte>{  //erbt von ArrayList<Karte>

    public void DeckErzeugen(int KartenAnzahlSpielerStapel, int AnzahlGegner, int KartenSatz){

        // Erzeugt einen Kartenstock mit jeweils 24 von jeder Karte (1, 2, 3, 4, 3, 6, 7, 8, 9, 10,11, 12, Skip-Bo)

        for(int i = 0; i < (((AnzahlGegner + 1) * (5 + KartenAnzahlSpielerStapel) + 100)/12) ; i++){   //formel zur Berechnung der nötigen Kartenzahl

            for(int j = 0; j<13; j++){

                this.add(new Karte(j,KartenSatz));

            }
        }

        // Fügt restlichen Skip-Bo-Karten hinzu
        for(int k = 0; k<((((AnzahlGegner + 1) * (5 + KartenAnzahlSpielerStapel) + 100)/12)/2); k++){
            this.add(new Karte(0,KartenSatz));
        }

   }

    public void mischen() {

        for(int i = 0; i<750; i++) {

            int Karte1;
            int Karte2;
            Random zufall = new Random();
            Random zufall2 = new Random();
            Karte1 = zufall.nextInt(this.size());
            Karte2 = zufall2.nextInt(this.size());
            Collections.swap(this, Karte1, Karte2);       //Tauscht Positionen in Liste mithilfe von Zufallswerten

        }
    }

    public void AnfangsKartenLaden(int Gegnerindex, int KartenSatz) {

        switch (Gegnerindex) {

            case 0:
                for (int i = 0; i < 5; i++) {
                    Spielen.Spiel1.Spieler1.HandKarten.get(i).KarteLaden(Spielen.Spiel1.Spieler1.xPositionHandKarten[i], Spielen.Spiel1.Spieler1.yPositionHandKarten[i]);
                }

                Spielen.Spiel1.Spieler1.SpielerStapel.get(0).KarteLaden(Spielen.Spiel1.Spieler1.xPositionSpielerStapel, Spielen.Spiel1.Spieler1.yPositionSpielerStapel);
            break;

            default:
                Spielen.Spiel1.GegnerArray[Gegnerindex - 1].SpielerStapel.get(0).KarteLaden(Spielen.Spiel1.GegnerArray[Gegnerindex - 1].xPositionSpielerStapel, Spielen.Spiel1.GegnerArray[Gegnerindex - 1].yPositionSpielerStapel);
            break;
        }

        Karte ZiehStapelObersteKarte = new Karte(13,  KartenSatz);
        ZiehStapelObersteKarte.KarteLaden(Spielen.Spiel1.xPositionZiehstapel, Spielen.Spiel1.yPositionZiehStapel);
    }

    public void austeilen(int KartenAnzahlSpielerStapel){

        Spielen.Spiel1.Spieler1.SpielerStapel.add(this.get(0));
        this.remove(0);

        for(int i = 0; i < Spielen.Spiel1.GegnerArray.length; i++) {

            Spielen.Spiel1.GegnerArray[i].SpielerStapel.add(this.get(0));
            this.remove(0);
        }

        for(int i = 0; i < KartenAnzahlSpielerStapel - 1; i++){  //Karten Spielerstapel nicht sichtbar

            Spielen.Spiel1.Spieler1.SpielerStapel.add(this.get(0));
            this.remove(0);// i+1 da erste Karte auf Inex Null schon vorher erzeugt

            for(int j = 0; j < Spielen.Spiel1.GegnerArray.length; j++) {

                Spielen.Spiel1.GegnerArray[j].SpielerStapel.add(this.get(0));
                this.remove(0);
            }

        }

        for(int i = 0; i<5; i++ ){  //Handkarten austeilen

            Spielen.Spiel1.Spieler1.HandKarten.add(this.get(0));
            this.remove(0);

            for(int j = 0; j < Spielen.Spiel1.GegnerArray.length; j++) {
                Spielen.Spiel1.GegnerArray[j].HandKarten.add(this.get(0));
                this.remove(0);
            }
        }

        int Anzahl = this.size();
        for(int i = 0; i<Anzahl; i++){

            Spielen.Spiel1.ZiehStapel.add(this.get(0));
            this.remove(0);

        }
    }

    public boolean ZiehStapelPruefen(){

        if(Spielen.Spiel1.ZiehStapel.size() <= 5){
            return true;
        }
        else{
            return false;
        }
    }

    public void ZiehStapelAuffuellen(){

        if(ZiehStapelPruefen()){

            this.mischen();
            int Anzahl = this.size();

            for(int i = 0; i < Anzahl; i++){
                this.get(0).abgelget = false;
                Spielen.Spiel1.ZiehStapel.add(this.get(0));
                this.remove(0);
            }
        }
    }
}
