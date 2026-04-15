import javax.swing.*;
import java.awt.*;

public class AuswahlMenu extends JPanel {

    int KartenSatz = 0;
    int AnzahlGegner = 0;
    int AnzahlKartenSpielerStapel = 1;

    public ImageIcon S11, S1S, S1R, S21, S2S, S2R, S31, S3S, S3R;
    public JLabel LS11, LS1S, LS1R, LS21, LS2S, LS2R, LS31, LS3S, LS3R;

    public Font RBFont;
    public JRadioButton RB1, RB2, RB3;
    public ButtonGroup BG;
    public JTextField Kartenauswahl, Gegnerauswahl, SpielerStapelAuswahl;
    public JComboBox<String> GegnerZahl;
    public String[] choice = {"1 Gegner" , "2 Gegner", "3 Gegner"};
    public JSlider AnzahlSlider;
    public JButton bestaetigen;

    public AuswahlMenu(){

        setLayout(null);
        setBounds(0,0, 1600, 900);

        initialisiereLabels();

        bestaetigen = new JButton("Bestätige Auswahl");
        bestaetigen.setBounds(700, 750, 200, 75);
        bestaetigen.setFont(new Font("SanSerif", Font.PLAIN, 20));
        bestaetigen.setFocusable(false);

        Kartenauswahl = new JTextField("Auswahl des Desings");
        Kartenauswahl.setBackground(null);
        Kartenauswahl.setBorder(null);
        Kartenauswahl.setBounds(550, 20, 500, 80);
        Kartenauswahl.setEnabled(true);
        Kartenauswahl.setFont(new Font("SanSerif", Font.PLAIN, 50));
        Kartenauswahl.setEditable(false);
        Kartenauswahl.setHighlighter(null);

        Gegnerauswahl = new JTextField("Auswahl der Gegnerzahl");
        Gegnerauswahl.setBackground(null);
        Gegnerauswahl.setBorder(null);
        Gegnerauswahl.setBounds(525, 375, 550, 80);
        Gegnerauswahl.setEnabled(true);
        Gegnerauswahl.setFont(new Font("SanSerif", Font.PLAIN, 50));
        Gegnerauswahl.setEditable(false);
        Gegnerauswahl.setHighlighter(null);

        SpielerStapelAuswahl = new JTextField("Auswahl der Kartenzahl");
        SpielerStapelAuswahl.setBackground(null);
        SpielerStapelAuswahl.setBorder(null);
        SpielerStapelAuswahl.setBounds(527, 550, 546, 80);
        SpielerStapelAuswahl.setEnabled(true);
        SpielerStapelAuswahl.setFont(new Font("SanSerif", Font.PLAIN, 50));
        SpielerStapelAuswahl.setEditable(false);
        SpielerStapelAuswahl.setHighlighter(null);

        GegnerZahl =new JComboBox<String>(choice);
        GegnerZahl.setBounds(700, 475, 200, 50);
        GegnerZahl.setFont(RBFont);
        GegnerZahl.setBorder(null);
        GegnerZahl.setBackground(null);
        Gegnerauswahl.setFocusable(false);

        AnzahlSlider = new JSlider();
        AnzahlSlider.setBounds(525, 630, 550, 80);
        AnzahlSlider.setMinimum(10);
        AnzahlSlider.setMaximum(30);
        AnzahlSlider.setMajorTickSpacing(5);
        AnzahlSlider.setMinorTickSpacing(1);
        AnzahlSlider.createStandardLabels(1);
        AnzahlSlider.setPaintTicks(true);
        AnzahlSlider.setPaintLabels(true);
        AnzahlSlider.setValue(20);

        RBFont = new Font("SanSerif", Font.PLAIN, 36);

        RB1 = new JRadioButton("1");
        RB1.setOpaque(false);
        RB1.setBorder(null);
        RB1.setFont(RBFont);
        RB1.setBounds(450, 100, 100, 100);
        RB1.setBackground(null);
        RB1.setFocusable(false);

        RB2 = new JRadioButton("2");
        RB2.setOpaque(false);
        RB2.setBorder(null);
        RB2.setFont(RBFont);
        RB2.setBounds(750, 100, 100, 100);
        RB2.setBackground(null);
        RB2.setFocusable(false);

        RB3 = new JRadioButton("3");
        RB3.setOpaque(false);
        RB3.setBorder(null);
        RB3.setFont(RBFont);
        RB3.setBounds(1050, 100, 100, 100);
        RB3.setBackground(null);
        RB3.setFocusable(false);

        BG = new ButtonGroup();
        BG.add(RB1);
        BG.add(RB2);
        BG.add(RB3);

        this.add(RB1);
        this.add(RB2);
        this.add(RB3);
        this.add(Kartenauswahl);
        this.add(Gegnerauswahl);
        this.add(GegnerZahl);
        this.add(SpielerStapelAuswahl);
        this.add(AnzahlSlider);
        this.add(bestaetigen);

        LS11.setBounds(353, 170, 89, 133);
        LS11.setVisible(true);
        this.add(LS11);
        LS1S.setBounds(420, 170, 89, 133);
        LS1S.setVisible(true);
        this.add(LS1S);
        LS1R.setBounds(487, 170, 89, 133);
        LS1R.setVisible(true);
        this.add(LS1R);

        LS21.setBounds(653, 170, 89, 133);
        LS21.setVisible(true);
        this.add(LS21);
        LS2S.setBounds(720, 170, 89, 133);
        LS2S.setVisible(true);
        this.add(LS2S);
        LS2R.setBounds(787, 170, 89, 133);
        LS2R.setVisible(true);
        this.add(LS2R);

        LS31.setBounds(953, 170, 89, 133);
        LS31.setVisible(true);
        this.add(LS31);
        LS3S.setBounds(1020, 170, 89, 133);
        LS3S.setVisible(true);
        this.add(LS3S);
        LS3R.setBounds(1087, 170, 89, 133);
        LS3R.setVisible(true);
        this.add(LS3R);


    }
    public void Auslesen(){

        //RadioButton

        if(RB1.isSelected()){
            KartenSatz = 1;
        }
        else if(RB2.isSelected()){
            KartenSatz = 2;
        }
        else if(RB3.isSelected()){
            KartenSatz = 3;
        }
        else if(!RB1.isSelected() && !RB2.isSelected() && !RB3.isSelected()){
            KartenSatz = 2;
        }

        //JComboBox

        String Gegner = (String)GegnerZahl.getSelectedItem();

        if(Gegner.equals("1 Gegner")){
            AnzahlGegner = 1;
        }
        else if(Gegner.equals("2 Gegner")){
            AnzahlGegner = 2;
        }
        else if(Gegner.equals("3 Gegner")){
            AnzahlGegner = 3;
        }

        //JSlider

        AnzahlKartenSpielerStapel = AnzahlSlider.getValue();

    }
    void initialisiereLabels()
    {

        S11 = new ImageIcon("img/Satz1/Karte_1.png");
        S1S = new ImageIcon("img/Satz1/Karte_SkipBo.png");
        S1R = new ImageIcon("img/Satz1/Karte_Rückseite.png");
        S21 = new ImageIcon("img/Satz2/Karte_1.png");
        S2S = new ImageIcon("img/Satz2/Karte_SkipBo.png");
        S2R = new ImageIcon("img/Satz2/Karte_Rückseite.png");
        S31 = new ImageIcon("img/Satz3/Karte_1.png");
        S3S = new ImageIcon("img/Satz3/Karte_SkipBo.png");
        S3R = new ImageIcon("img/Satz3/Karte_Rückseite.png");

        S11.setImage(S11.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S1S.setImage(S1S.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S1R.setImage(S1R.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S21.setImage(S21.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S2S.setImage(S2S.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S2R.setImage(S2R.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S31.setImage(S31.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S3S.setImage(S3S.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));
        S3R.setImage(S3R.getImage().getScaledInstance(67, 100, Image.SCALE_DEFAULT));

        LS11 = new JLabel();
        LS1S = new JLabel();
        LS1R = new JLabel();
        LS21 = new JLabel();
        LS2S = new JLabel();
        LS2R = new JLabel();
        LS31 = new JLabel();
        LS3S = new JLabel();
        LS3R = new JLabel();


        LS11.setIcon(S11);
        LS1S.setIcon(S1S);
        LS1R.setIcon(S1R);
        LS21.setIcon(S21);
        LS2S.setIcon(S2S);
        LS2R.setIcon(S2R);
        LS31.setIcon(S31);
        LS3S.setIcon(S3S);
        LS3R.setIcon(S3R);

    }
}
