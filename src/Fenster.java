import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.*;
import java.awt.*;

public class Fenster extends JFrame{

    public AuswahlMenu AM;

    public JLabel SpielPanel;
    public JTextField[] GroesseAblegeStapel = new JTextField[4];
    public JTextField[] GroesseSpielerStapel;
    public JTextField[] HandKartenGegner;
    public JTextField MarkierungKarte = new JTextField();
    public JPanel MotionPanel = new JPanel();

    public int KarteWidth = 89;
    public int KarteHeigth = 133;

    boolean SpielStarten = false;

    public Fenster() {

        AM = new AuswahlMenu();
        add(AM);

        // Möglichkeit Fenster zu verschieben, allerdings sehr wackelig


      /*  MotionPanel.setBounds(0, 0, 1600, 50);
        MotionPanel.setOpaque(false);
        this.add(MotionPanel);



        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                initialClick = e.getPoint();
                getComponentAt(initialClick);
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {

                // get location of Window
                int thisX = MotionPanel.getLocation().x;
                int thisY = MotionPanel.getLocation().y;

                // Determine how much the mouse moved since the initial click
                int xMoved = e.getX() - initialClick.x;
                int yMoved = e.getY() - initialClick.y;

                // Move window to this position
                int X = thisX + xMoved;
                int Y = thisY + yMoved;
                setLocation(X, Y);
            }


        }); */



        //Fenster JFrame

        setTitle("Skip-Bo");
        setUndecorated(true);
        setSize(1600, 900); // Größe Fenster
        setResizable(false);
        setEnabled(true);
        setVisible(true);

    }

    public void SpielPanelLaden() {

        AM.setVisible(false);
        AM.setEnabled(false);

        switch (AM.AnzahlGegner){
            case 1:
                SpielPanel = new JLabel(new ImageIcon("img/Spielfelder/Spielfeld1.jpg"));
            break;

            case 2:
                SpielPanel = new JLabel(new ImageIcon("img/Spielfelder/Spielfeld2.jpg"));
            break;

            case 3:
                SpielPanel = new JLabel(new ImageIcon("img/Spielfelder/Spielfeld3.jpg"));
            break;
        }

        SpielPanel.setBounds(0, 0, 1600, 900);
        SpielPanel.setVisible(true);
        add(SpielPanel);
        SpielStarten = true;
    }

    public void SpielPanelInitalisieren(){

        //Markierung Karten

        MarkierungKarte.setVisible(false);
        MarkierungKarte.setOpaque(false);
        MarkierungKarte.setBorder(new LineBorder(Color.YELLOW, 6));
        MarkierungKarte.setBounds(50, 100,KarteWidth + 12, KarteHeigth + 12);
        MarkierungKarte.setEditable(false);
        MarkierungKarte.addMouseListener(new MouseListener() {

        @Override
        public void mouseClicked(MouseEvent e) {
            MarkierungKarte.setLocation(0, 0 );
            MarkierungKarte.setVisible(false);

            for(int i = 0; i < 5; i++){
                Spielen.Spiel1.Spieler1.HandKarten.get(i).isSelected = false;
            }
            for(int i = 0; i < 4; i++){

                try {
                    Spielen.Spiel1.Spieler1.HilfsStapel[i].get(Spielen.Spiel1.Spieler1.HilfsStapel[i].size() - 1).isSelected = false;
                }catch (Exception E){

                }
            }
            Spielen.Spiel1.Spieler1.SpielerStapel.get(0).isSelected = false;
        }

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {

        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }
        @Override
        public void mouseExited(MouseEvent e) {

        }
    });

    SpielPanel.add(MarkierungKarte);
    SpielPanel.setLayout(null);
    SpielPanel.setBounds(0, 0, 1600, 900);


    GroesseSpielerStapel = new JTextField[Spielen.Spiel1.GegnerArray.length + 1];
    HandKartenGegner = new JTextField[Spielen.Spiel1.GegnerArray.length];

    //JTextFields Groesse AblegeStapel

    for(int i = 0; i < 4; i++){

        GroesseAblegeStapel[i] = new JTextField(Integer.toString(Spielen.Spiel1.AblegeStapel[i].size()));
        Font font = GroesseAblegeStapel[i].getFont();

        GroesseAblegeStapel[i].setFont(new Font(font.getFontName(), font.getStyle(), 30));
        GroesseAblegeStapel[i].setBounds(Spielen.Spiel1.xPositionAblegeStapel[i] + KarteWidth/2 - 15, Spielen.Spiel1.yPositionAblegeStapel[i] - 35, 35, 35);
        GroesseAblegeStapel[i].setBorder(null);
        GroesseAblegeStapel[i].setEditable(false);
        GroesseAblegeStapel[i].setVisible(true);
        GroesseAblegeStapel[i].setOpaque(false);
        GroesseAblegeStapel[i].setHighlighter(null);
        GroesseAblegeStapel[i].setHorizontalAlignment(JTextField.CENTER);
        SpielPanel.add(GroesseAblegeStapel[i]);
    }
        // JTextFields Groesse SpielerStapel

        for(int i = 0; i < Spielen.Spiel1.GegnerArray.length + 1; i++){

            if(i == 0) {

                GroesseSpielerStapel[i] = new JTextField(Integer.toString(Spielen.Spiel1.KartenAnzahlSpielerStapel));
                GroesseSpielerStapel[i].setBounds(Spielen.Spiel1.Spieler1.xPositionSpielerStapel + KarteWidth/2 - 15, Spielen.Spiel1.Spieler1.yPositionSpielerStapel - 35, 35, 35);

            }
            else{

                GroesseSpielerStapel[i] = new JTextField(Integer.toString(Spielen.Spiel1.KartenAnzahlSpielerStapel));
                GroesseSpielerStapel[i].setBounds(Spielen.Spiel1.GegnerArray[i-1].xPositionSpielerStapel + KarteWidth/2 - 15, Spielen.Spiel1.GegnerArray[i-1].yPositionSpielerStapel -35, 35, 35);
            }

            Font font = GroesseSpielerStapel[i].getFont();

            GroesseSpielerStapel[i].setFont(new Font(font.getFontName(), font.getStyle(), 30));
            GroesseSpielerStapel[i].setBorder(null);
            GroesseSpielerStapel[i].setEditable(false);
            GroesseSpielerStapel[i].setVisible(true);
            GroesseSpielerStapel[i].setOpaque(false);
            GroesseSpielerStapel[i].setHighlighter(null);
            GroesseSpielerStapel[i].setHorizontalAlignment(JTextField.CENTER);

            SpielPanel.add(GroesseSpielerStapel[i]);
        }

        // JTextFields HandKarten Gegner
        for(int i = 0; i < HandKartenGegner.length; i++){

            HandKartenGegner[i] = new JTextField(Integer.toString(5));
            Font font = HandKartenGegner[i].getFont();

            HandKartenGegner[i].setFont(new Font(font.getFontName(), font.getStyle(), 30));
            HandKartenGegner[i].setBounds(Spielen.Spiel1.GegnerArray[i].xPositionHilfsStapel[2] + KarteWidth - 25, Spielen.Spiel1.GegnerArray[i].yPositionHilfsStapel[2] - 40, 35, 35);
            HandKartenGegner[i].setBorder(null);
            HandKartenGegner[i].setEditable(false);
            HandKartenGegner[i].setVisible(true);
            HandKartenGegner[i].setOpaque(false);
            HandKartenGegner[i].setHighlighter(null);
            HandKartenGegner[i].setHorizontalAlignment(JTextField.CENTER);

            SpielPanel.add(HandKartenGegner[i]);
        }
    }
}

