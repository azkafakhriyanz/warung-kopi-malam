package warungkopimalam;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class KopiUIHelper {
    public static final Color BG_UTAMA   = new Color(248, 251, 255);
    public static final Color AKSEN_BIRU = new Color(37, 99, 235);
    public static final Color BIRU_MUDA  = new Color(235, 244, 255);
    public static final Color TEKS_UTAMA = new Color(30, 41, 59);
    public static final Color GARIS      = new Color(215, 225, 238);

    public static void setupTema() {
        UIManager.put("OptionPane.background", Color.WHITE);
        UIManager.put("Panel.background", Color.WHITE);
        UIManager.put("OptionPane.messageForeground", TEKS_UTAMA);
        UIManager.put("OptionPane.messageFont", new Font("SansSerif", Font.PLAIN, 13));
        UIManager.put("Button.background", BIRU_MUDA);
        UIManager.put("Button.foreground", TEKS_UTAMA);
    }

    public static JPanel buatKartu(String judul) {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        TitledBorder tb = BorderFactory.createTitledBorder(new LineBorder(GARIS, 1, true), " " + judul + " ");
        tb.setTitleFont(new Font("SansSerif", Font.BOLD, 12));
        tb.setTitleColor(AKSEN_BIRU);
        p.setBorder(new CompoundBorder(tb, new EmptyBorder(10, 12, 12, 12)));
        return p;
    }

    public static JButton buatTombol(String teks, boolean utama) {
        JButton b = new JButton(teks);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (utama) {
            b.setBackground(AKSEN_BIRU);
            b.setForeground(Color.WHITE);
            b.setBorder(new EmptyBorder(10, 14, 10, 14));
        } else {
            b.setBackground(BIRU_MUDA);
            b.setForeground(TEKS_UTAMA);
            b.setBorder(new CompoundBorder(new LineBorder(new Color(195, 215, 245), 1, true), new EmptyBorder(8, 12, 8, 12)));
        }
        return b;
    }

    public static void info(String judul, String isi) {
        JOptionPane.showMessageDialog(null, isi, judul, JOptionPane.PLAIN_MESSAGE);
    }
}