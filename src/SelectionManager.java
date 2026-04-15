import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class SelectionManager {

    public SelectionManager(){
        main.fenster.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mousePressed(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseExited(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                // TODO Auto-generated method stub

            }

            @Override
            public void mouseClicked(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                if(Spielen.Spiel1.Spieler1.IstAmZug && !Spielen.Spiel1.Spieler1.DarfZiehen) {

                    if (NoCardSelected()) {

                        for (int i = 0; i < 5; i++) {

                            if (Spielen.Spiel1.Spieler1.xPositionHandKarten[i] <= x && x <= Spielen.Spiel1.Spieler1.xPositionHandKarten[i] + main.fenster.KarteWidth && Spielen.Spiel1.Spieler1.yPositionHandKarten[i] <= y && y <= Spielen.Spiel1.Spieler1.yPositionHandKarten[i] + main.fenster.KarteHeigth) { // Handkarten 1

                                Spielen.Spiel1.Spieler1.HandKarten.get(i).isSelected = true;
                                main.fenster.MarkierungKarte.setLocation(Spielen.Spiel1.Spieler1.HandKarten.get(i).xPos - 6, Spielen.Spiel1.Spieler1.HandKarten.get(i).yPos - 6);
                                main.fenster.MarkierungKarte.setVisible(true);

                            }
                        }
                        if (Spielen.Spiel1.Spieler1.xPositionSpielerStapel <= x && x <= Spielen.Spiel1.Spieler1.xPositionSpielerStapel + main.fenster.KarteWidth && Spielen.Spiel1.Spieler1.yPositionSpielerStapel <= y && y <= Spielen.Spiel1.Spieler1.yPositionSpielerStapel + main.fenster.KarteHeigth) { // Spielerstapel

                            Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = true;
                            main.fenster.MarkierungKarte.setLocation(Spielen.Spiel1.Spieler1.SpielerStapel.get(0).xPos - 6, Spielen.Spiel1.Spieler1.SpielerStapel.get(0).yPos - 6);
                            main.fenster.MarkierungKarte.setVisible(true);

                        }


                        for (int j = 0; j < 4; j++) {

                            try {

                                if (Spielen.Spiel1.Spieler1.xPositionHilfsStapel[j] <= x && x <= Spielen.Spiel1.Spieler1.xPositionHilfsStapel[j] + main.fenster.KarteWidth && Spielen.Spiel1.Spieler1.yPositionHilfsStapel[j] <= y && y <= Spielen.Spiel1.Spieler1.yPositionHilfsStapel[j] + main.fenster.KarteHeigth) { //Hilfsstapel

                                    Spielen.Spiel1.Spieler1.HilfsStapel[j].get(Spielen.Spiel1.Spieler1.HilfsStapel[j].size() - 1).isSelected = true;
                                    main.fenster.MarkierungKarte.setLocation(Spielen.Spiel1.Spieler1.HilfsStapel[j].get(0).xPos - 6, Spielen.Spiel1.Spieler1.HilfsStapel[j].get(0).yPos - 6);
                                    main.fenster.MarkierungKarte.setVisible(true);

                                }

                            } catch (IndexOutOfBoundsException ioobe) {

                            }
                        }
                    } else if (!NoCardSelected()) { // Karte legen / ablegen

                        int IndexOfCard = getIndexOfSelectedCard();

                        for (int i = 0; i < 4; i++) {  // GUI-Ablage auf Ablagestapel

                            if (Spielen.Spiel1.xPositionAblegeStapel[i] <= x && x <= Spielen.Spiel1.xPositionAblegeStapel[i] + main.fenster.KarteWidth && y <= Spielen.Spiel1.yPositionAblegeStapel[i] + main.fenster.KarteHeigth && Spielen.Spiel1.yPositionAblegeStapel[i] <= y) {

                                Spielen.Spiel1.Spieler1.KarteLegen(IndexOfCard, i);

                                main.fenster.MarkierungKarte.setLocation(0, 0);
                                main.fenster.MarkierungKarte.setVisible(false);

                                for (int j = 0; j < 5; j++) {
                                    Spielen.Spiel1.Spieler1.HandKarten.get(j).isSelected = false;
                                }

                                Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = false;

                                for (int k = 0; k < 4; k++) {
                                    try {
                                        Spielen.Spiel1.Spieler1.HilfsStapel[k].get(Spielen.Spiel1.Spieler1.HilfsStapel[k].size() - 1).isSelected = false;
                                    } catch (Exception E) {

                                    }
                                }
                            }
                        }

                        try {

                            for (int i = 0; i < 4; i++) { // GUI-Ablage auf Hilfsstapel

                                if (Spielen.Spiel1.Spieler1.xPositionHilfsStapel[i] <= x && x <= Spielen.Spiel1.Spieler1.xPositionHilfsStapel[i] + main.fenster.KarteWidth && Spielen.Spiel1.Spieler1.yPositionHilfsStapel[i] <= y && y <= Spielen.Spiel1.Spieler1.yPositionHilfsStapel[i] + main.fenster.KarteHeigth) { // // GUI-Ablage auf Hilfsstapel 1

                                    main.fenster.MarkierungKarte.setLocation(0, 0);
                                    main.fenster.MarkierungKarte.setVisible(false);

                                    for (int j = 0; j < 5; j++) {
                                        Spielen.Spiel1.Spieler1.HandKarten.get(j).isSelected = false;
                                    }

                                    for (int k = 0; k < 4; k++) {
                                        try {
                                            Spielen.Spiel1.Spieler1.HilfsStapel[k].get(Spielen.Spiel1.Spieler1.HilfsStapel[k].size() - 1).isSelected = false;
                                        } catch (Exception E) {

                                        }
                                    }

                                    Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = false;
                                    Spielen.Spiel1.Spieler1.KarteAblegen(IndexOfCard, i + 1);
                                }
                            }
                        } catch (Exception E) {

                        }
                    }
                } else if(Spielen.Spiel1.Spieler1.DarfZiehen && Spielen.Spiel1.Spieler1.IstAmZug) {

                    if (Spielen.Spiel1.xPositionZiehstapel <= x && x <= Spielen.Spiel1.xPositionZiehstapel +  main.fenster.KarteWidth && Spielen.Spiel1.yPositionZiehStapel <= y && y <= Spielen.Spiel1.yPositionZiehStapel + main.fenster.KarteHeigth) { // Ziehstapel
                        Spielen.Spiel1.Spieler1.ziehen();
                    }

                }
            }
        });
    }

    public boolean NoCardSelected() {

        boolean CardsAreNotSelected = true;

        for(int i = 0; i < 5; i++) {

                if(Spielen.Spiel1.Spieler1.HandKarten.get(i).isSelected) {
                    CardsAreNotSelected = false;
                }
        }

        if(Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected) {
            CardsAreNotSelected = false;
        }

        for(int i = 0; i < 4; i++) {
            try {
                if (Spielen.Spiel1.Spieler1.HilfsStapel[i].get(Spielen.Spiel1.Spieler1.HilfsStapel[i].size() - 1).isSelected) {
                    CardsAreNotSelected = false;
                }
            } catch (Exception e) {
                continue;
            }
        }

        return CardsAreNotSelected;
    }



    public int getIndexOfSelectedCard() {

        int Index = 14;

        for(int i = 0; i < 5; i++) {

            if (Spielen.Spiel1.Spieler1.HandKarten.get(i).isSelected) {
                Index = i;
                return Index;
            }
        }

        if(Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected) {
            Index = 5;
            return Index;
        }

        for(int i = 0; i < 4; i++) {

            try {
                if (Spielen.Spiel1.Spieler1.HilfsStapel[i].get(Spielen.Spiel1.Spieler1.HilfsStapel[i].size() - 1).isSelected) {
                    Index = 6 + i;
                    return Index;
                }
            } catch (Exception e) {
                continue;
            }
        }

        return Index;
    }
}
