import java.util.ArrayList;

public class Spieler {

    public ArrayList<Karte> SpielerStapel = new ArrayList<>();
    public ArrayList<Karte> HandKarten = new ArrayList<>();
    public ArrayList<Karte>[] HilfsStapel = new ArrayList[4];

    public boolean IstAmZug = true;
    public boolean DarfZiehen = false;

    public int [] xPositionHilfsStapel = new int[4];
    public int [] yPositionHilfsStapel = new int[4];
    public int xPositionSpielerStapel = 756;
    public int yPositionSpielerStapel = 704;
    public int [] xPositionHandKarten = new int[5];
    public int [] yPositionHandKarten = new int[5];

    Spieler() {

        for (int i = 0; i < 4; i++) {

            HilfsStapel[i] = new ArrayList<Karte>();
            xPositionHilfsStapel[i] = 889 + (i * 100);
            yPositionHilfsStapel[i] = 704;
        }

        for(int i = 0; i < 5; i++){

            xPositionHandKarten[i] = 222 + (i * 100);
            yPositionHandKarten[i] = 704;
        }
    }

    public void ziehen() {

        for (int i = 0; i < 5; i++) {

            if (HandKarten.get(i).abgelget) {

                HandKarten.set(i, Spielen.Spiel1.ZiehStapel.get(0));
                HandKarten.get(i).KarteLaden(xPositionHandKarten[i], yPositionHandKarten[i]);
                Spielen.Spiel1.ZiehStapel.remove(0);
            }
        }

        DarfZiehen = false;

        for(int i = 0; i < 4; i++){     //damit Karten von Hilfsstapel gelegt werden können

            if(HilfsStapel[i].size() >= 1) {
                HilfsStapel[i].get(HilfsStapel[i].size() - 1).abgelget = false;
            }

            for(int j = 0; j < 5; j++){
                Spielen.Spiel1.Spieler1.HandKarten.get(j).isSelected = false;
            }

            for(int h = 0; h < 4; h++){

                try {
                    Spielen.Spiel1.Spieler1.HilfsStapel[h].get(Spielen.Spiel1.Spieler1.HilfsStapel[h].size() - 1).isSelected = false;
                }catch (Exception E){

                }
            }
            Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = false;
        }
    }

    public void NeuZiehen(){

        if(HandKarten.get(0).abgelget && HandKarten.get(1).abgelget && HandKarten.get(2).abgelget && HandKarten.get(3).abgelget && HandKarten.get(4).abgelget ){
            ziehen();
        }
    }

    public void KarteAblegen(int index, int StapelNummer) {

        switch (index) {
            case 0:                 //Index Handkarte

                HilfsStapel[StapelNummer - 1].add(HandKarten.get(0));
                HandKarten.get(0).abgelget = true;
                HandKarten.get(0).isSelected = false;
                main.fenster.SpielPanel.remove(HandKarten.get(0));
                HilfsStapel[StapelNummer - 1].get(HilfsStapel[StapelNummer - 1].size() - 1).KarteLaden(xPositionHilfsStapel[StapelNummer - 1], yPositionHilfsStapel[StapelNummer - 1]);
            break;

            case 1:

                HilfsStapel[StapelNummer - 1].add(HandKarten.get(1));
                HandKarten.get(1).abgelget = true;
                HandKarten.get(1).isSelected = false;
                main.fenster.SpielPanel.remove(HandKarten.get(1));
                HilfsStapel[StapelNummer - 1].get(HilfsStapel[StapelNummer - 1].size() - 1).KarteLaden(xPositionHilfsStapel[StapelNummer - 1], yPositionHilfsStapel[StapelNummer - 1]);
            break;

            case 2:

                HilfsStapel[StapelNummer - 1].add(HandKarten.get(2));
                HandKarten.get(2).abgelget = true;
                HandKarten.get(2).isSelected = false;
                main.fenster.SpielPanel.remove(HandKarten.get(2));
                HilfsStapel[StapelNummer - 1].get(HilfsStapel[StapelNummer - 1].size() - 1).KarteLaden(xPositionHilfsStapel[StapelNummer - 1], yPositionHilfsStapel[StapelNummer - 1]);
            break;

            case 3:

                HilfsStapel[StapelNummer - 1].add(HandKarten.get(3));
                HandKarten.get(3).abgelget = true;
                HandKarten.get(3).isSelected = false;
                main.fenster.SpielPanel.remove(HandKarten.get(3));
                HilfsStapel[StapelNummer - 1].get(HilfsStapel[StapelNummer - 1].size() - 1).KarteLaden(xPositionHilfsStapel[StapelNummer - 1], yPositionHilfsStapel[StapelNummer - 1]);
            break;

            case 4:

                HilfsStapel[StapelNummer - 1].add(HandKarten.get(4));
                HandKarten.get(4).abgelget = true;
                HandKarten.get(4).isSelected = false;
                main.fenster.SpielPanel.remove(HandKarten.get(4));
                HilfsStapel[StapelNummer - 1].get(HilfsStapel[StapelNummer - 1].size() - 1).KarteLaden(xPositionHilfsStapel[StapelNummer - 1], yPositionHilfsStapel[StapelNummer - 1]);
            break;

        }

        if(index >= 5){

            for(int j = 0; j < 5; j++){
                Spielen.Spiel1.Spieler1.HandKarten.get(j).isSelected = false;
            }

            for(int h = 0; h < 4; h++){

                try {
                    Spielen.Spiel1.Spieler1.HilfsStapel[h].get(Spielen.Spiel1.Spieler1.HilfsStapel[h].size() - 1).isSelected = false;
                }catch (Exception E){
                }
            }

            Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = false;
            return;
        }

        for(int i = 0; i < 4; i++) {

                if (HilfsStapel[i].size() > 1) {
                    main.fenster.SpielPanel.remove(HilfsStapel[i].get(HilfsStapel[i].size() - 2));
                     HilfsStapel[i].get(HilfsStapel[i].size() - 2).isSelected = false;
            }
        }

        Spielen.Spiel1.Spieler1.IstAmZug = false;
    }

    public boolean KarteLegen(int Art, int index)  {

        int Hand = 5;   //Übermittelt welche Handkarte
        int Hilfe = 5;  // Übermittelt welcher Hilfsstapel
        switch (Art) {

            case 5:
                if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[index].size(), SpielerStapel.get(0))) {

                    SpielerStapel.get(0).isSelected = false;
                    Spielen.Spiel1.AblegeStapel[index].add(SpielerStapel.get(0));
                    main.fenster.SpielPanel.remove(SpielerStapel.get(0));
                    SpielerStapel.remove(0);
                    main.fenster.GroesseAblegeStapel[index].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[index].size()));

                    if (Spielen.Spiel1.AblegeStapel[index].size() - 1  > 1) {
                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 2));
                    } else {
                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(0));
                    }

                    Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[index], Spielen.Spiel1.yPositionAblegeStapel[index]);

                    try {
                        main.fenster.GroesseSpielerStapel[0].setText(Integer.toString(SpielerStapel.size()));

                        SpielerStapel.get(0).KarteLaden(xPositionSpielerStapel, yPositionSpielerStapel);

                    }catch (IndexOutOfBoundsException e){

                        Spielen.Spiel1.Gewonnen(1);
                    }

                }
            break;

            case 0:
                Hand = 0;
                break;
            case 1:
                Hand = 1;
                break;
            case 2:
                Hand = 2;
                break;
            case 3:
                Hand = 3;
                break;
            case 4:
                Hand = 4;
                break;

            case 6:
                Hilfe = 0;
                break;
            case 7:
                Hilfe = 1;
                break;
            case 8:
                Hilfe = 2;
                break;
            case 9:
                Hilfe = 3;
                break;


            default:
                KarteLegen(Art, index);

        }


        if (Hand < 5) {

            if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[index].size(), HandKarten.get(Hand))) {

                HandKarten.get(Hand).isSelected = false;
                Spielen.Spiel1.AblegeStapel[index].add(HandKarten.get(Hand));
                main.fenster.SpielPanel.remove(HandKarten.get(Hand));
                main.fenster.GroesseAblegeStapel[index].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[index].size()));
                HandKarten.get(Hand).abgelget = true;

                if (Spielen.Spiel1.AblegeStapel[index ].size() - 1 > 1) {
                    main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 2));
                } else {
                    main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(0));
                }

                Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[index], Spielen.Spiel1.yPositionAblegeStapel[index]);
            }
        }
                                         // Im moment nicht möglich, da ZugPrüfen falsch ausgibt, da Wert 14

        if(Hilfe < 5) {

            if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[index].size(), HilfsStapel[Hilfe].get(HilfsStapel[Hilfe].size() - 1))) {

                HilfsStapel[Hilfe].get(HilfsStapel[Hilfe].size() - 1).isSelected = false;
                Spielen.Spiel1.AblegeStapel[index].add(HilfsStapel[Hilfe].get(HilfsStapel[Hilfe].size() - 1));
                main.fenster.SpielPanel.remove(HilfsStapel[Hilfe].get(HilfsStapel[Hilfe].size() - 1));
                HilfsStapel[Hilfe].remove(HilfsStapel[Hilfe].get(HilfsStapel[Hilfe].size() - 1));
                main.fenster.GroesseAblegeStapel[index].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[index].size()));

                if (Spielen.Spiel1.AblegeStapel[index].size() > 1) {
                    main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 2));

                } else {
                    main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[index].get(0));
                }

                if(this.HilfsStapel[Hilfe].size() >= 1){
                    this.HilfsStapel[Hilfe].get(this.HilfsStapel[Hilfe].size() - 1).KarteLaden(xPositionHilfsStapel[Hilfe], yPositionHilfsStapel[Hilfe]);
                }

                Spielen.Spiel1.AblegeStapel[index].get(Spielen.Spiel1.AblegeStapel[index].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[index], Spielen.Spiel1.yPositionAblegeStapel[index]);
            }
        }

        try {

            Spielen.Spiel1.AblegeStapelGrößePrüfen();
        }catch (Exception e){

        }

        Spielen.Spiel1.KartenDeck1.ZiehStapelAuffuellen();
        NeuZiehen();
        return true;
    }

}

