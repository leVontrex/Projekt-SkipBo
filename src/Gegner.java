import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

public class Gegner {

    public ArrayList<Karte> SpielerStapel;
    public ArrayList<Karte> HandKarten;
    public ArrayList<Karte>[] HilfsStapel = new ArrayList[4];

    int AnzahlHandKarten = 5;
    public int xPositionSpielerStapel;
    public int yPositionSpielerStapel;
    public int [] xPositionHilfsStapel = new int[4];
    public int [] yPositionHilfsStapel = new int[4];

    boolean KannLegenSpielerStapel = false;
    boolean KannLegenHilfsStapel = false;
    boolean KannLegenHandKarten = false;

    public Gegner(int GegnerIndex) {

        SpielerStapel = new ArrayList<>();
        HandKarten = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            HilfsStapel[i] = new ArrayList<Karte>();
        }

        switch (main.fenster.AM.AnzahlGegner) {

            case 1:
                xPositionSpielerStapel = 539;
                yPositionSpielerStapel = 100;
                for (int i = 0; i < 4; i++) {
                    xPositionHilfsStapel[i] = 672 + i * 100;
                    yPositionHilfsStapel[i] = 100;
                }
            break;

            case 2:
                switch (GegnerIndex) {

                    case 0:
                        xPositionSpielerStapel = 72;
                        yPositionSpielerStapel = 292;

                        for (int i = 0; i < 4; i++) {
                            xPositionHilfsStapel[i] = 205 + i * 100;
                            yPositionHilfsStapel[i] = 292;
                        }

                    break;

                    case 1:
                        xPositionSpielerStapel = 1006;
                        yPositionSpielerStapel = 292;

                        for (int i = 0; i < 4; i++) {
                            xPositionHilfsStapel[i] = 1139 + i * 100;
                            yPositionHilfsStapel[i] = 292;
                        }

                    break;
                }

            break;

            case 3:
            switch (GegnerIndex) {

                case 0:
                    xPositionSpielerStapel = 72;
                    yPositionSpielerStapel = 292;

                    for (int i = 0; i < 4; i++) {
                        xPositionHilfsStapel[i] = 205 + i * 100;
                        yPositionHilfsStapel[i] = 292;
                    }

                break;

                case 1:
                    xPositionSpielerStapel = 539;
                    yPositionSpielerStapel = 100;

                    for (int i = 0; i < 4; i++) {
                        xPositionHilfsStapel[i] = 672 + i * 100;
                        yPositionHilfsStapel[i] = 100;
                    }

                break;

                case 2:
                    xPositionSpielerStapel = 1006;
                    yPositionSpielerStapel = 292;

                    for (int i = 0; i < 4; i++) {
                        xPositionHilfsStapel[i] = 1139 + i * 100;
                        yPositionHilfsStapel[i] = 292;
                    }

                break;
            }
            break;
        }
    }

    public void ziehen() {

        for (int i = 0; i < 5; i++) {

            if (HandKarten.get(i).abgelget) {
                HandKarten.set(i, Spielen.Spiel1.ZiehStapel.get(0));
                Spielen.Spiel1.ZiehStapel.remove(0);
            }
        }

        for(int i = 0; i < 4; i++){      //damit Karten von Hilfsstapel gelegt werden können

            if(HilfsStapel[i].size() >= 1) {
                HilfsStapel[i].get(HilfsStapel[i].size() - 1).abgelget = false;
            }
        }

        AnzahlHandKarten = 5;
    }

    public void NeuZiehen() {

        if (HandKarten.get(0).abgelget && HandKarten.get(1).abgelget && HandKarten.get(2).abgelget && HandKarten.get(3).abgelget && HandKarten.get(4).abgelget) {
            ziehen();
        }
    }

    public void KarteSpielerStapelLegen(int GegnerIndex) throws InterruptedException {        do {

        KannLegenSpielerStapel = false;

        try {

            for (int i = 0; i < 4; i++) {

                if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[i].size(), this.SpielerStapel.get(0))) {

                    TimeUnit.SECONDS.sleep(1);
                    Spielen.Spiel1.AblegeStapel[i].add(SpielerStapel.get(0));
                    main.fenster.SpielPanel.remove(SpielerStapel.get(0));
                    main.fenster.GroesseAblegeStapel[i].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[i].size()));

                    if (Spielen.Spiel1.AblegeStapel[i].size() > 1) {
                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[i].get(Spielen.Spiel1.AblegeStapel[i].size() - 2));
                    } else {
                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[i].get(0));
                    }

                    Spielen.Spiel1.AblegeStapel[i].get(Spielen.Spiel1.AblegeStapel[i].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[i], Spielen.Spiel1.yPositionAblegeStapel[i]);
                    KannLegenSpielerStapel = true;
                    SpielerStapel.remove(0);
                    SpielerStapel.get(0).KarteLaden(xPositionSpielerStapel, yPositionSpielerStapel);
                    main.fenster.GroesseSpielerStapel[GegnerIndex].setText(Integer.toString(SpielerStapel.size()));

                }
            }
        } catch (IndexOutOfBoundsException e){
                 Spielen.Spiel1.Gewonnen(GegnerIndex + 1);
                 TimeUnit.SECONDS.sleep(100);
        }

    } while (KannLegenSpielerStapel);
    }

    public boolean KarteHilfStapelLegen() throws InterruptedException {

    KannLegenHilfsStapel = false;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                if (HilfsStapel[i].size() >= 1) {

                    if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[j].size(), HilfsStapel[i].get(HilfsStapel[i].size() - 1))) {

                        TimeUnit.SECONDS.sleep(1);
                        Spielen.Spiel1.AblegeStapel[j].add(HilfsStapel[i].get(HilfsStapel[i].size() - 1));
                        main.fenster.SpielPanel.remove(HilfsStapel[i].get(HilfsStapel[i].size() - 1));
                        main.fenster.GroesseAblegeStapel[j].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[j].size()));
                        Spielen.Spiel1.AblegeStapel[j].get(Spielen.Spiel1.AblegeStapel[j].size() - 1).abgelget = false;
                        HilfsStapel[i].remove(HilfsStapel[i].get(HilfsStapel[i].size() - 1));

                        if (HilfsStapel[i].size() >= 1) { // nochmal prüfen da vorher oberste Karte removed
                            HilfsStapel[i].get(HilfsStapel[i].size() - 1).KarteLaden(xPositionHilfsStapel[i], yPositionHilfsStapel[i]);
                        }
                        if (Spielen.Spiel1.AblegeStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[j].get(Spielen.Spiel1.AblegeStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[j].get(0));
                        }

                        Spielen.Spiel1.AblegeStapel[j].get(Spielen.Spiel1.AblegeStapel[j].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[j], Spielen.Spiel1.yPositionAblegeStapel[j]);
                        KannLegenHilfsStapel = true;

                        return KannLegenHilfsStapel;
                    }
                }
            }
        }

        return KannLegenHilfsStapel;
    }

    public boolean HandKarteLegen(int GegnerIndex) throws InterruptedException {

        KannLegenHandKarten = false;

        for (int i = 0; i < 5; i++) {

            for (int j = 0; j < 4; j++) {

                if (HandKarten.get(i).value != 0) {

                    if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[j].size(), HandKarten.get(i))) {

                        TimeUnit.SECONDS.sleep(1);
                        Spielen.Spiel1.AblegeStapel[j].add(HandKarten.get(i));
                        main.fenster.SpielPanel.remove(HandKarten.get(i));
                        HandKarten.get(i).abgelget = true;
                        main.fenster.GroesseAblegeStapel[j].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[j].size()));

                        if (Spielen.Spiel1.AblegeStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[j].get(Spielen.Spiel1.AblegeStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[j].get(0));
                        }

                        Spielen.Spiel1.AblegeStapel[j].get(Spielen.Spiel1.AblegeStapel[j].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[j], Spielen.Spiel1.yPositionAblegeStapel[j]);
                        KarteSpielerStapelLegen(GegnerIndex);
                        KannLegenHandKarten = true;
                        Spielen.Spiel1.KartenDeck1.ZiehStapelAuffuellen();
                        NeuZiehen();

                        return KannLegenHandKarten;
                    }
                }
            }
        }

        for(int i = 0; i < 5; i++){

            if(HandKarten.get(i).value == 0) {

                int min = 13; //prüft welcher AblegeStapel geringsten Abstand zu Spielerstapel Karte hat
                int Stapel = 0;
                int AnzahlSkipBos = 0;

                for (int j = 0; j < 4; j++) {

                    if(Spielen.Spiel1.AblegeStapel[j].size() > SpielerStapel.get(0).value){    //Wert überhalb
                        if(12 - Spielen.Spiel1.AblegeStapel[j].size() + SpielerStapel.get(0).value < min){
                            min = 12 - Spielen.Spiel1.AblegeStapel[j].size() + SpielerStapel.get(0).value ;
                        }
                    }
                    else if(Spielen.Spiel1.AblegeStapel[j].size() < SpielerStapel.get(0).value){
                        if(SpielerStapel.get(0).value - Spielen.Spiel1.AblegeStapel[j].size() < min){    //Wert unterhalb
                            min = SpielerStapel.get(0).value - Spielen.Spiel1.AblegeStapel[j].size();
                        }

                    }

                }

                for (int l = 0; l < 4; l++) {

                    if (SpielerStapel.get(0).value - Spielen.Spiel1.AblegeStapel[l].size() == min) {
                        Stapel = l;
                        l = 5;
                    }
                    else if(12 - Spielen.Spiel1.AblegeStapel[l].size() + SpielerStapel.get(0).value == min){
                        Stapel = l;
                        l = 5;
                    }
                }

                for(int l = 0; l < 5; l++){

                    if(HandKarten.get(l).value == 0){
                        AnzahlSkipBos++;
                    }
                }

                for(int j = AnzahlSkipBos; j>0; j--) {  //testet für alle möglichen Anzahlen von gelgeten SkipBos

                    for (int l = 0; l < 5; l++) {

                        try {

                            if (Spielen.Spiel1.AblegeStapel[Stapel].size() + 1 + j == HandKarten.get(l).value || Spielen.Spiel1.AblegeStapel[Stapel].size() + 1 + j == SpielerStapel.get(0).value || Spielen.Spiel1.AblegeStapel[Stapel].size() + 1 + j == HilfsStapel[l].get(HilfsStapel[l].size() - 1).value){ //Bedingungen dass SkipBO gelegt wird

                                if (Spielen.Spiel1.ZugPrüfen(Spielen.Spiel1.AblegeStapel[Stapel].size(), HandKarten.get(i))) {
                                    TimeUnit.SECONDS.sleep(1);
                                    Spielen.Spiel1.AblegeStapel[Stapel].add(HandKarten.get(i));
                                    main.fenster.SpielPanel.remove(HandKarten.get(i));
                                    main.fenster.GroesseAblegeStapel[Stapel].setText(Integer.toString(Spielen.Spiel1.AblegeStapel[Stapel].size()));
                                    HandKarten.get(i).abgelget = true;

                                    if (Spielen.Spiel1.AblegeStapel[Stapel].size() > 1) {
                                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[Stapel].get(Spielen.Spiel1.AblegeStapel[Stapel].size() - 2));
                                    } else {
                                        main.fenster.SpielPanel.remove(Spielen.Spiel1.AblegeStapel[Stapel].get(0));
                                    }

                                    Spielen.Spiel1.AblegeStapel[Stapel].get(Spielen.Spiel1.AblegeStapel[Stapel].size() - 1).KarteLaden(Spielen.Spiel1.xPositionAblegeStapel[Stapel], Spielen.Spiel1.yPositionAblegeStapel[Stapel]);
                                    KarteSpielerStapelLegen(GegnerIndex);
                                    KannLegenHandKarten = true;
                                    Spielen.Spiel1.AblegeStapelGrößePrüfen();
                                    Spielen.Spiel1.KartenDeck1.ZiehStapelAuffuellen();
                                    NeuZiehen();

                                    return KannLegenHandKarten;
                                }
                            }
                        }catch(Exception e){
                            continue;
                        }
                    }
                }
            }
        }

        return KannLegenHandKarten;
    }

    public void KarteLegen(int GegnerIndex) throws InterruptedException {

        TimeUnit.SECONDS.sleep(1);
        ziehen();

        do{
            AnzahlHandKarten = 5;
            for(int i = 0; i < 5; i++){
                if(HandKarten.get(i).abgelget)
                AnzahlHandKarten--;
            }

            main.fenster.HandKartenGegner[GegnerIndex - 1].setText(Integer.toString(AnzahlHandKarten));
            Spielen.Spiel1.AblegeStapelGrößePrüfen();
            KarteSpielerStapelLegen(GegnerIndex);
            Spielen.Spiel1.AblegeStapelGrößePrüfen();

            if (KarteHilfStapelLegen()) {
                continue;
            }

            Spielen.Spiel1.AblegeStapelGrößePrüfen();
          HandKarteLegen(GegnerIndex);

        }while (KannLegenSpielerStapel || KannLegenHilfsStapel || KannLegenHandKarten);

        TimeUnit.SECONDS.sleep(1);
        KarteAblegen();
        AnzahlHandKarten = 5;

        for(int i = 0; i < 5; i++){
            if(HandKarten.get(i).abgelget)
                AnzahlHandKarten--;
        }

        main.fenster.HandKartenGegner[GegnerIndex - 1].setText(Integer.toString(AnzahlHandKarten));
    }

    public void KarteAblegen() {

        boolean test = false;
        for (int i = 0; i < 5; i++) {

            if (HandKarten.get(i).abgelget) {
                continue;
            }

            for (int j = 0; j < 4; j++){

                if (HilfsStapel[j].size() == 1) { //Genau eine Karte auf HilfsStapel
                    if (HilfsStapel[j].get(HilfsStapel[j].size() - 1).value - 1 == HandKarten.get(i).value) {   //Straße

                        HilfsStapel[j].add(HandKarten.get(i));
                        HandKarten.get(i).abgelget = true;
                        main.fenster.SpielPanel.remove(HandKarten.get(i));

                        if (HilfsStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(HilfsStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(0));
                        }

                        HilfsStapel[j].get(HilfsStapel[j].size() - 1).KarteLaden(xPositionHilfsStapel[j], yPositionHilfsStapel[j]);
                        j = 5;
                        i = 5;
                        test = true;
                    } else if (HilfsStapel[j].get(HilfsStapel[j].size() - 1).value == HandKarten.get(i).value) {   // gleiche Karten

                        HilfsStapel[j].add(HandKarten.get(i));
                        HandKarten.get(i).abgelget = true;
                        main.fenster.SpielPanel.remove(HandKarten.get(i));
                        if (HilfsStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(HilfsStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(0));
                        }
                        HilfsStapel[j].get(HilfsStapel[j].size() - 1).KarteLaden(xPositionHilfsStapel[j], yPositionHilfsStapel[j]);
                        j = 5;
                        i = 5;
                        test = true;
                    }
                } else if (HilfsStapel[j].size() > 1) {   //Mehrere Karten auf AblegeStapel, damit geprüft werden kann, ob bereits eine AblegeStrategie (Straße, GleicheKarte) verwendet wird

                    if (HilfsStapel[j].get(HilfsStapel[j].size() - 1).value - 1 == HandKarten.get(i).value && HilfsStapel[j].get(HilfsStapel[j].size() - 2).value - 2 == HandKarten.get(i).value) {   //Straße

                        HilfsStapel[j].add(HandKarten.get(i));
                        HandKarten.get(i).abgelget = true;
                        main.fenster.SpielPanel.remove(HandKarten.get(i));

                        if (HilfsStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(HilfsStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(0));
                        }

                        HilfsStapel[j].get(HilfsStapel[j].size() - 1).KarteLaden(xPositionHilfsStapel[j], yPositionHilfsStapel[j]);
                        j = 5;
                        i = 5;
                        test = true;
                    } else if(HilfsStapel[j].get(HilfsStapel[j].size() - 1).value == HandKarten.get(i).value && HilfsStapel[j].get(HilfsStapel[j].size() - 2).value == HandKarten.get(i).value){

                        HilfsStapel[j].add(HandKarten.get(i));
                        HandKarten.get(i).abgelget = true;
                        main.fenster.SpielPanel.remove(HandKarten.get(i));

                        if (HilfsStapel[j].size() > 1) {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(HilfsStapel[j].size() - 2));
                        } else {
                            main.fenster.SpielPanel.remove(HilfsStapel[j].get(0));
                        }

                        HilfsStapel[j].get(HilfsStapel[j].size() - 1).KarteLaden(xPositionHilfsStapel[j], yPositionHilfsStapel[j]);
                        j = 5;
                        i = 5;
                        test = true;
                    }
                }
            }
        }

        if (!test) {
            int max = 0;
            for (int x = 0; x < 5; x++) {    //maximalen Wert Handkarte

                if(HandKarten.get(x).abgelget){
                    continue;
                }

                if (HandKarten.get(x).value > max) {
                    max = HandKarten.get(x).value;
                }
            }

            int y = 3;    //falls kein Stapel frei wird auf letzten Stapel abgelegt

            for (int x = 0; x < 4; x++) {
                if (HilfsStapel[x].size() == 0) {
                    y = x;
                    x = 5;
                }
            }

            for (int x = 0; x < 5; x++) {

                if (HandKarten.get(x).value == max) {

                    HilfsStapel[y].add(HandKarten.get(x));
                    HandKarten.get(x).abgelget = true;
                    main.fenster.SpielPanel.remove(HandKarten.get(x));

                    if (HilfsStapel[y].size() > 1) {
                        main.fenster.SpielPanel.remove(HilfsStapel[y].get(HilfsStapel[y].size() - 2));
                    } else {
                        main.fenster.SpielPanel.remove(HilfsStapel[y].get(0));
                    }

                    HilfsStapel[y].get(HilfsStapel[y].size() - 1).KarteLaden(xPositionHilfsStapel[y], yPositionHilfsStapel[y]);
                    x = 5;
                }
            }
        }
    }
}



