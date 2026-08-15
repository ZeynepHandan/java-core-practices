import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class CizimUygulamasi extends JFrame {

    private CizimPanel cizimP;
    private JPanel dugmeP;
    private JButton kaydetDugme;
    private ArrayList<ArrayList<Point>> segmentlerListesi;

    public CizimUygulamasi() {
        super("Çizim Uygulaması");

        segmentlerListesi = new ArrayList<>();

        cizimP = new CizimPanel();
        cizimP.setBackground(Color.WHITE);
        cizimP.addMouseListener(new BenimFareListener());
        cizimP.addMouseMotionListener(new BenimFareMotionListener());

        dugmeP = new JPanel();
        kaydetDugme = new JButton("Kaydet");
        kaydetDugme.addActionListener(new KaydetDugmeListener());
        dugmeP.add(kaydetDugme);

        setLayout(new BorderLayout());
        add(cizimP, BorderLayout.CENTER);
        add(dugmeP, BorderLayout.SOUTH);

        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Pencereyi ekranın ortasında açar
        setVisible(true);
    }

    public static void main(String[] args) {
        new CizimUygulamasi();
    }

    class BenimFareMotionListener implements MouseMotionListener {

        @Override
        public void mouseDragged(MouseEvent e) {
            if (!segmentlerListesi.isEmpty()) {
                segmentlerListesi.get(segmentlerListesi.size() - 1).add(new Point(e.getX(), e.getY()));
                cizimP.repaint();
            }
        }

        @Override
        public void mouseMoved(MouseEvent e) {
        }
    }

    class BenimFareListener implements MouseListener {

        @Override
        public void mousePressed(MouseEvent e) {
            segmentlerListesi.add(new ArrayList<Point>());
        }

        @Override
        public void mouseClicked(MouseEvent e) {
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
    }

    class CizimPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.BLACK); // Standart java.awt.Color.BLACK kullanımı

            for (int i = 0; i < segmentlerListesi.size(); i++) {
                for (int j = 0; j < segmentlerListesi.get(i).size() - 1; j++) {
                    Point p1 = segmentlerListesi.get(i).get(j);
                    Point p2 = segmentlerListesi.get(i).get(j + 1);
                    g.drawLine(p1.x, p1.y, p2.x, p2.y);
                }
            }
        }
    }

    class KaydetDugmeListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser j = new JFileChooser();
            j.showSaveDialog(CizimUygulamasi.this);
        }
    }
}