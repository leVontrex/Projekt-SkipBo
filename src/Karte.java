import java.awt.*;
import javax.swing.*;

public class Karte extends JLabel{

    public int value;
    public int width = 89;
    public int height = 133;
    public int xPos, yPos;

    public boolean abgelget = false;
    public boolean isSelected = false;

        //KartenDecks

    ImageIcon Karte1Icon;
    ImageIcon Karte2Icon;
    ImageIcon Karte3Icon;
    ImageIcon Karte4Icon;
    ImageIcon Karte5Icon;
    ImageIcon Karte6Icon;
    ImageIcon Karte7Icon;
    ImageIcon Karte8Icon;
    ImageIcon Karte9Icon;
    ImageIcon Karte10Icon;
    ImageIcon Karte11Icon;
    ImageIcon Karte12Icon;
    ImageIcon KarteSkipboIcon;
    ImageIcon KarteRückseiteIcon;

    public Karte(int wert, int KartenSatz){

        switch (KartenSatz) {

            case 1:
            Karte1Icon = new ImageIcon("img/Satz1/Karte_1.png");
            Karte2Icon = new ImageIcon("img/Satz1/Karte_2.png");
            Karte3Icon = new ImageIcon("img/Satz1/Karte_3.png");
            Karte4Icon = new ImageIcon("img/Satz1/Karte_4.png");
            Karte5Icon = new ImageIcon("img/Satz1/Karte_5.png");
            Karte6Icon = new ImageIcon("img/Satz1/Karte_6.png");
            Karte7Icon = new ImageIcon("img/Satz1/Karte_7.png");
            Karte8Icon = new ImageIcon("img/Satz1/Karte_8.png");
            Karte9Icon = new ImageIcon("img/Satz1/Karte_9.png");
            Karte10Icon = new ImageIcon("img/Satz1/Karte_10.png");
            Karte11Icon = new ImageIcon("img/Satz1/Karte_11.png");
            Karte12Icon = new ImageIcon("img/Satz1/Karte_12.png");
            KarteSkipboIcon = new ImageIcon("img/Satz1/Karte_SkipBo.png");
            KarteRückseiteIcon = new ImageIcon("img/Satz1/Karte_Rückseite.png");
            break;

            case 2:
                Karte1Icon = new ImageIcon("img/Satz2/Karte_1.png");
                Karte2Icon = new ImageIcon("img/Satz2/Karte_2.png");
                Karte3Icon = new ImageIcon("img/Satz2/Karte_3.png");
                Karte4Icon = new ImageIcon("img/Satz2/Karte_4.png");
                Karte5Icon = new ImageIcon("img/Satz2/Karte_5.png");
                Karte6Icon = new ImageIcon("img/Satz2/Karte_6.png");
                Karte7Icon = new ImageIcon("img/Satz2/Karte_7.png");
                Karte8Icon = new ImageIcon("img/Satz2/Karte_8.png");
                Karte9Icon = new ImageIcon("img/Satz2/Karte_9.png");
                Karte10Icon = new ImageIcon("img/Satz2/Karte_10.png");
                Karte11Icon = new ImageIcon("img/Satz2/Karte_11.png");
                Karte12Icon = new ImageIcon("img/Satz2/Karte_12.png");
                KarteSkipboIcon = new ImageIcon("img/Satz2/Karte_SkipBo.png");
                KarteRückseiteIcon = new ImageIcon("img/Satz2/Karte_Rückseite.png");
            break;

            case 3:
                Karte1Icon = new ImageIcon("img/Satz3/Karte_1.png");
                Karte2Icon = new ImageIcon("img/Satz3/Karte_2.png");
                Karte3Icon = new ImageIcon("img/Satz3/Karte_3.png");
                Karte4Icon = new ImageIcon("img/Satz3/Karte_4.png");
                Karte5Icon = new ImageIcon("img/Satz3/Karte_5.png");
                Karte6Icon = new ImageIcon("img/Satz3/Karte_6.png");
                Karte7Icon = new ImageIcon("img/Satz3/Karte_7.png");
                Karte8Icon = new ImageIcon("img/Satz3/Karte_8.png");
                Karte9Icon = new ImageIcon("img/Satz3/Karte_9.png");
                Karte10Icon = new ImageIcon("img/Satz3/Karte_10.png");
                Karte11Icon = new ImageIcon("img/Satz3/Karte_11.png");
                Karte12Icon = new ImageIcon("img/Satz3/Karte_12.png");
                KarteSkipboIcon = new ImageIcon("img/Satz3/Karte_SkipBo.png");
                KarteRückseiteIcon = new ImageIcon("img/Satz3/Karte_Rückseite.png");
            break;

            case 4:
                Karte1Icon = new ImageIcon("img/Satz4/karte1.jpg");
                Karte2Icon = new ImageIcon("img/Satz4/karte2.jpg");
                Karte3Icon = new ImageIcon("img/Satz4/karte3.jpg");
                Karte4Icon = new ImageIcon("img/Satz4/karte4.jpg");
                Karte5Icon = new ImageIcon("img/Satz4/karte5.jpg");
                Karte6Icon = new ImageIcon("img/Satz4/karte6.jpg");
                Karte7Icon = new ImageIcon("img/Satz4/karte7.jpg");
                Karte8Icon = new ImageIcon("img/Satz4/karte8.jpg");
                Karte9Icon = new ImageIcon("img/Satz4/karte9.jpg");
                Karte10Icon = new ImageIcon("img/Satz4/karte10.jpg");
                Karte11Icon = new ImageIcon("img/Satz4/karte11.jpg");
                Karte12Icon = new ImageIcon("img/Satz4/karte12.jpg");
                KarteSkipboIcon = new ImageIcon("img/Satz4/karteSB.jpg");
                KarteRückseiteIcon = new ImageIcon("img/Satz4/karteRückseite.jpg");
            break;
        }

        Karte1Icon.setImage(Karte1Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte2Icon.setImage(Karte2Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte3Icon.setImage(Karte3Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte4Icon.setImage(Karte4Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte5Icon.setImage(Karte5Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte6Icon.setImage(Karte6Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte7Icon.setImage(Karte7Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte8Icon.setImage(Karte8Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte9Icon.setImage(Karte9Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte10Icon.setImage(Karte10Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte11Icon.setImage(Karte11Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        Karte12Icon.setImage(Karte12Icon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        KarteSkipboIcon.setImage(KarteSkipboIcon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));
        KarteRückseiteIcon.setImage(KarteRückseiteIcon.getImage().getScaledInstance(width, height, Image.SCALE_DEFAULT));

        value = wert;

    }

    public void KarteLaden(int x, int y) {

        //Karte Laden
        xPos = x;
        yPos = y;

        switch (value) {

            case 0:
                setIcon(KarteSkipboIcon);
            break;
            case 1:
                setIcon(Karte1Icon);
            break;
            case 2:
                setIcon(Karte2Icon);
            break;
            case 3:
                setIcon(Karte3Icon);
            break;
            case 4:
                setIcon(Karte4Icon);
            break;
            case 5:
                setIcon(Karte5Icon);
            break;
            case 6:
                setIcon(Karte6Icon);
            break;
            case 7:
                setIcon(Karte7Icon);
            break;
            case 8:
                setIcon(Karte8Icon);
            break;
            case 9:
                setIcon(Karte9Icon);
            break;
            case 10:
                setIcon(Karte10Icon);
            break;
            case 11:
                setIcon(Karte11Icon);
            break;
            case 12:
                setIcon(Karte12Icon);
            break;
            case 13:
                setIcon(KarteRückseiteIcon);
            break;
        }

        setBounds(xPos, yPos, width, height);
        setVisible(true);
        main.fenster.SpielPanel.add(this);
        main.fenster.SpielPanel.repaint();

    }
}

