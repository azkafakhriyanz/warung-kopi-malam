package warungkopimalam;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

class Pelanggan {
    String nama, petunjuk, targetKopi, kodeMember;
    List<String> resep;
    boolean vip;

    Pelanggan(String nama, String petunjuk, String targetKopi, String kodeMember, List<String> resep, boolean vip) {
        this.nama = nama;
        this.petunjuk = petunjuk;
        this.targetKopi = targetKopi;
        this.kodeMember = kodeMember;
        this.resep = resep;
        this.vip = vip;
    }
}

public class WarungKopiGame extends JFrame {
    private int skor, reputasi, dilayani, sisaHint, sabarPelanggan;
    private final int TARGET = 5;
    private boolean memberSudahDicek = false;

    //struktur data
    private final LinkedList<Pelanggan> antrian = new LinkedList<>(); // Queue + VIP Priority
    private final Stack<String> gelas = new Stack<>();                // Stack LIFO
    private final MenuSingleList menuList = new MenuSingleList();     // Single Linked List
    private final UlasanDoubleList ulasanList = new UlasanDoubleList(); // Double Linked List
    private final MemberHashTable memberHash = new MemberHashTable(); // Hash Table
    private final ResepBST resepBST = new ResepBST();                 // Binary Search Tree
    private final KopiTreeGraph petaSupplier = new KopiTreeGraph();   // Graph + Rekursi
    private final List<Integer> leaderboard = new ArrayList<>();
    private LokasiAntar lokasiWarung;

    private BahanKopi[] rakBahan;
    private final Map<String, JButton> tombolBahanMap = new HashMap<>();
    private JButton btnHintResep;
    private JLabel lblStatus, lblNamaPelanggan, lblSisaAntrian, lblUlasan;
    private JTextArea txtPetunjuk, txtGelas;

    public WarungKopiGame() {
        KopiUIHelper.setupTema();
        setupDataStatis();
        bangunUI();
        mulaiShiftBaru(true);
    }

    private void setupDataStatis() {
        resepBST.tambah(60, "Kopi Susu Gula Aren", "Espresso -> Susu -> Gula Aren");
        resepBST.tambah(30, "Es Susu Manis", "Susu -> Gula Aren -> Es Batu");
        resepBST.tambah(90, "Americano Dingin", "Espresso -> Es Batu");
        resepBST.tambah(75, "Es Kopi Susu", "Espresso -> Susu -> Es Batu");
        resepBST.tambah(45, "Es Cokelat Susu", "Cokelat -> Susu -> Es Batu");

        menuList.tambah("Americano Dingin", 15000);
        menuList.tambah("Es Kopi Susu", 18000);
        menuList.tambah("Kopi Susu Gula Aren", 20000);
        menuList.tambah("Es Susu Manis", 14000);
        menuList.tambah("Es Cokelat Susu", 17000);

        memberHash.daftar("MHS01", "Pelanggan Kampus", 50);
        memberHash.daftar("KRY02", "Pekerja Lembur", 65);
        memberHash.daftar("KRE03", "Kreator Malam", 80);

        LokasiAntar w = new LokasiAntar("Warung Kopi Malam", 0);
        LokasiAntar k = new LokasiAntar("Roastery Kopi (+3 Espresso & Cokelat)", 40);
        LokasiAntar m = new LokasiAntar("Agen Susu & Es (+3 Susu & Es Batu)", 35);
        LokasiAntar s = new LokasiAntar("Gudang Aren (+3 Semua Bahan)", 70);
        petaSupplier.tambahLokasi(w); petaSupplier.tambahLokasi(k);
        petaSupplier.tambahLokasi(m); petaSupplier.tambahLokasi(s);
        petaSupplier.tambahJalur(w, k, 2);
        petaSupplier.tambahJalur(w, m, 1);
        petaSupplier.tambahJalur(k, s, 3);
        lokasiWarung = w;
    }

    private void isiAntrianUnik() {
        antrian.clear();
        List<String> nama = new ArrayList<>(Arrays.asList("Raka", "Dina", "Bima", "Sari", "Fajar", "Nadia"));
        List<String> peran = new ArrayList<>(Arrays.asList("Mahasiswa TI", "Desainer", "Anak Kos", "Editor", "Gamer", "Programmer"));
        Collections.shuffle(nama);
        Collections.shuffle(peran);

        List<Pelanggan> list = new ArrayList<>();
        list.add(new Pelanggan(nama.get(0) + " (" + peran.get(0) + ")",
            "\"Lagi ngebut laporan praktikum nih, pengen kopi hitam yang pahit nendang tapi dingin nyegerin.\"",
            "Americano Dingin", "MHS01", List.of("Espresso", "Es Batu"), false));
        list.add(new Pelanggan(nama.get(1) + " (" + peran.get(1) + ")",
            "\"Pengen kopi susu yang manis legit dari gula aren, nggak usah pakai es ya.\"",
            "Kopi Susu Gula Aren", "KRY02", List.of("Espresso", "Susu", "Gula Aren"), false));
        list.add(new Pelanggan(nama.get(2) + " (" + peran.get(2) + ")",
            "\"Lagi ngurangin kafein dulu, pengen susu manis dingin aja biar adem.\"",
            "Es Susu Manis", "KRE03", List.of("Susu", "Gula Aren", "Es Batu"), false));
        list.add(new Pelanggan(nama.get(3) + " (" + peran.get(3) + ")",
            "\"Butuh yang seger dingin, perpaduan klasik kopi dan susu tanpa gula.\"",
            "Es Kopi Susu", "MHS01", List.of("Espresso", "Susu", "Es Batu"), false));
        list.add(new Pelanggan("[VIP] " + nama.get(4) + " (" + peran.get(4) + ")",
            "\"[Antrian Prioritas] Lagi pengen cokelat campur susu dingin yang cepat jadi!\"",
            "Es Cokelat Susu", "KRE03", List.of("Cokelat", "Susu", "Es Batu"), true));

        Collections.shuffle(list);
        for (Pelanggan p : list) {
            if (p.vip) antrian.addFirst(p);
            else antrian.addLast(p);
        }
    }

    private void mulaiShiftBaru(boolean awalBuka) {
        skor = 100;
        reputasi = 100;
        dilayani = 0;
        sisaHint = 2;
        sabarPelanggan = 3;
        memberSudahDicek = false;
        gelas.clear();

        rakBahan = new BahanKopi[]{
            new BahanKopi("Espresso", 30, 2), new BahanKopi("Susu", 120, 2),
            new BahanKopi("Gula Aren", 20, 2), new BahanKopi("Es Batu", 80, 2), new BahanKopi("Cokelat", 40, 2)
        };

        isiAntrianUnik();
        ulasanList.tambah("\"Warung baru buka, siap melayani pelanggan malam!\"");
        updateLayar();

        if (awalBuka) {
            SwingUtilities.invokeLater(() -> KopiUIHelper.info("PANDUAN WARUNG KOPI MALAM",
                "Aturan Singkat:\n" +
                "1. Baca petunjuk selera di panel kiri. Pelanggan VIP otomatis maju ke depan!\n" +
                "2. Tombol 'Hint Resep (BST)' hanya bisa dipakai 2 kali per shift.\n" +
                "3. Setiap pelanggan punya batas sabar 3x percobaan. Jika stok habis, restock di Supplier.\n\n" +
                "Dikembangkan oleh:\n" +
                "- Rifqi Azka Fakhriyan (NIM 263307054)\n" +
                "- Kevin Ardyan Syah (NIM 263307046)"));
        }
    }

    private void bangunUI() {
        setTitle("WARUNG KOPI MALAM - By Rifqi Azka Fakhriyan & Kevin Ardyan Syah");
        setSize(990, 575);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(KopiUIHelper.BG_UTAMA);
        setLayout(new BorderLayout(10, 10));

        //header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, KopiUIHelper.GARIS), new EmptyBorder(10, 16, 10, 16)));

        JPanel panelJudul = new JPanel(new GridLayout(2, 1));
        panelJudul.setBackground(Color.WHITE);
        JLabel judul = new JLabel("WARUNG KOPI MALAM");
        judul.setFont(new Font("SansSerif", Font.BOLD, 18));
        judul.setForeground(KopiUIHelper.AKSEN_BIRU);
        JLabel subCredit = new JLabel("By Rifqi Azka Fakhriyan (263307054) & Kevin Ardyan Syah (263307046)");
        subCredit.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subCredit.setForeground(new Color(100, 116, 139));
        panelJudul.add(judul);
        panelJudul.add(subCredit);

        lblStatus = new JLabel();
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.add(panelJudul, BorderLayout.WEST);
        header.add(lblStatus, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        //grid 3 kolom
        JPanel grid = new JPanel(new GridLayout(1, 3, 12, 0));
        grid.setBackground(KopiUIHelper.BG_UTAMA);
        grid.setBorder(new EmptyBorder(4, 14, 4, 14));

        JPanel pKiri = KopiUIHelper.buatKartu("1. ANTRIAN PELANGGAN (Queue)");
        pKiri.setLayout(new BorderLayout(8, 8));
        lblNamaPelanggan = new JLabel();
        lblNamaPelanggan.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblSisaAntrian = new JLabel();
        lblSisaAntrian.setFont(new Font("SansSerif", Font.PLAIN, 12));

        txtPetunjuk = new JTextArea();
        txtPetunjuk.setEditable(false);
        txtPetunjuk.setLineWrap(true);
        txtPetunjuk.setWrapStyleWord(true);
        txtPetunjuk.setFont(new Font("SansSerif", Font.ITALIC, 13));
        txtPetunjuk.setBackground(KopiUIHelper.BIRU_MUDA);
        txtPetunjuk.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton btnMember = KopiUIHelper.buatTombol("Cek Kartu Member (Hash Table)", false);
        btnMember.addActionListener(e -> aksiCekMember());

        JPanel infoAtas = new JPanel(new BorderLayout(0, 4));
        infoAtas.setBackground(Color.WHITE);
        infoAtas.add(lblNamaPelanggan, BorderLayout.NORTH);
        infoAtas.add(lblSisaAntrian, BorderLayout.SOUTH);

        pKiri.add(infoAtas, BorderLayout.NORTH);
        pKiri.add(txtPetunjuk, BorderLayout.CENTER);
        pKiri.add(btnMember, BorderLayout.SOUTH);

        JPanel pTengah = KopiUIHelper.buatKartu("2. GELAS RACIKAN (Stack LIFO)");
        pTengah.setLayout(new BorderLayout(8, 8));
        txtGelas = new JTextArea();
        txtGelas.setEditable(false);
        txtGelas.setFont(new Font("Monospaced", Font.BOLD, 13));
        txtGelas.setBackground(new Color(250, 252, 255));
        txtGelas.setBorder(new EmptyBorder(8, 8, 8, 8));

        JPanel pBahan = new JPanel(new GridLayout(3, 2, 5, 5));
        pBahan.setBackground(Color.WHITE);
        for (String namaBahan : new String[]{"Espresso", "Susu", "Gula Aren", "Es Batu", "Cokelat"}) {
            JButton btn = KopiUIHelper.buatTombol(namaBahan, false);
            btn.addActionListener(e -> aksiTuangBahan(namaBahan));
            tombolBahanMap.put(namaBahan, btn);
            pBahan.add(btn);
        }
        JButton btnPop = KopiUIHelper.buatTombol("Buang Atas (Pop)", false);
        btnPop.addActionListener(e -> aksiPopBahan());
        pBahan.add(btnPop);

        JButton btnSajikan = KopiUIHelper.buatTombol("Sajikan Pesanan!", true);
        btnSajikan.addActionListener(e -> aksiSajikan());

        JPanel bawahTengah = new JPanel(new BorderLayout(0, 6));
        bawahTengah.setBackground(Color.WHITE);
        bawahTengah.add(pBahan, BorderLayout.CENTER);
        bawahTengah.add(btnSajikan, BorderLayout.SOUTH);

        pTengah.add(new JScrollPane(txtGelas), BorderLayout.CENTER);
        pTengah.add(bawahTengah, BorderLayout.SOUTH);

        JPanel pKanan = KopiUIHelper.buatKartu("3. BANTUAN & OPERASIONAL");
        pKanan.setLayout(new BoxLayout(pKanan, BoxLayout.Y_AXIS));

        btnHintResep = KopiUIHelper.buatTombol("Hint Buku Resep BST (2/2)", false);
        JButton btnMenu = KopiUIHelper.buatTombol("Daftar Harga (Single List)", false);
        JButton btnBahan = KopiUIHelper.buatTombol("Cek Rak Bahan (Sort & Search)", false);
        JButton btnSupplier = KopiUIHelper.buatTombol("Belanja Supplier (Graph)", false);
        JButton btnSkor = KopiUIHelper.buatTombol("Papan Skor (Selection Sort)", false);
        JButton btnUlang = KopiUIHelper.buatTombol("Ulang Permainan (Reset)", false);
        JButton btnKredit = KopiUIHelper.buatTombol("Tentang Pengembang", false);

        Dimension max = new Dimension(Integer.MAX_VALUE, 32);
        for (JButton b : new JButton[]{btnHintResep, btnMenu, btnBahan, btnSupplier, btnSkor, btnUlang, btnKredit}) {
            b.setMaximumSize(max);
        }

        btnHintResep.addActionListener(e -> aksiPakaiHint());
        btnMenu.addActionListener(e -> KopiUIHelper.info("MENU SPESIAL (Single Linked List)", menuList.tampilkan()));
        btnBahan.addActionListener(e -> aksiSortSearchBahan());
        btnSupplier.addActionListener(e -> aksiBelanjaSupplier());
        btnSkor.addActionListener(e -> aksiLihatLeaderboard());
        btnUlang.addActionListener(e -> mulaiShiftBaru(false));
        btnKredit.addActionListener(e -> KopiUIHelper.info("TENTANG PROYEK UAS",
            "WARUNG KOPI MALAM\nProyek UAS Algoritma & Struktur Data\n\n" +
            "Tim Pengembang:\n" +
            "- Rifqi Azka Fakhriyan (NIM 263307054)\n" +
            "- Kevin Ardyan Syah (NIM 263307046)"));

        pKanan.add(btnHintResep); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnMenu); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnBahan); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnSupplier); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnSkor); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnUlang); pKanan.add(Box.createVerticalStrut(5));
        pKanan.add(btnKredit); pKanan.add(Box.createVerticalGlue());

        grid.add(pKiri); grid.add(pTengah); grid.add(pKanan);
        add(grid, BorderLayout.CENTER);

        //footer
        JPanel footer = new JPanel(new BorderLayout(10, 0));
        footer.setBackground(Color.WHITE);
        footer.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(1, 0, 0, 0, KopiUIHelper.GARIS), new EmptyBorder(8, 14, 8, 14)));
        lblUlasan = new JLabel("", SwingConstants.CENTER);
        lblUlasan.setFont(new Font("SansSerif", Font.ITALIC, 12));

        JButton btnPrev = KopiUIHelper.buatTombol("<< Ulasan Sebelumnya", false);
        JButton btnNext = KopiUIHelper.buatTombol("Ulasan Berikutnya >>", false);
        btnPrev.addActionListener(e -> { ulasanList.prev(); updateLayar(); });
        btnNext.addActionListener(e -> { ulasanList.next(); updateLayar(); });

        footer.add(btnPrev, BorderLayout.WEST);
        footer.add(lblUlasan, BorderLayout.CENTER);
        footer.add(btnNext, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    private void aksiPakaiHint() {
        if (sisaHint <= 0) return;
        sisaHint--;
        updateLayar();
        KopiUIHelper.info("HINT BUKU RESEP (BST Inorder) - Sisa Jatah: " + sisaHint + "x",
            resepBST.getInOrder() + "\nTotal Menu (Postorder Rekursif): " + resepBST.hitungResepPostOrder(resepBST.root) + " Resep");
    }

    private void aksiTuangBahan(String namaBahan) {
        if (gelas.size() >= 4) { KopiUIHelper.info("Gelas Penuh", "Maksimal 4 lapisan!"); return; }
        BahanKopi item = KopiData.linearSearch(rakBahan, namaBahan);
        if (item == null || item.stok <= 0) {
            KopiUIHelper.info("STOK HABIS!", "Stok " + namaBahan + " habis! Restock lewat 'Belanja Supplier (Graph)'.");
            return;
        }
        item.stok--;
        gelas.push(namaBahan);
        updateLayar();
    }

    private void aksiPopBahan() {
        if (!gelas.isEmpty()) {
            BahanKopi item = KopiData.linearSearch(rakBahan, gelas.pop());
            if (item != null) item.stok++;
            updateLayar();
        }
    }

    private void updateLayar() {
        lblStatus.setText("Poin: " + skor + "  |  Reputasi: " + reputasi + "%  |  Dilayani: " + dilayani + "/" + TARGET);
        btnHintResep.setText("Hint Buku Resep BST (" + sisaHint + "/2)");
        btnHintResep.setEnabled(sisaHint > 0);

        if (!antrian.isEmpty()) {
            Pelanggan p = antrian.peek();
            lblNamaPelanggan.setText(p.nama);
            lblSisaAntrian.setText("Sabar: " + sabarPelanggan + "/3  |  Antrian belakang: " + (antrian.size() - 1));
            txtPetunjuk.setText(p.petunjuk + "\n\n(Kode Member: " + p.kodeMember + ")");
        }

        for (BahanKopi b : rakBahan) {
            JButton btn = tombolBahanMap.get(b.nama);
            if (btn != null) btn.setText(b.nama + " (" + b.stok + ")");
        }

        StringBuilder sb = new StringBuilder("  [ TAMPILAN GELAS (LIFO) ]\n  |                       |\n");
        for (int i = 3; i >= 0; i--) {
            if (i < gelas.size()) {
                String top = (i == gelas.size() - 1) ? " <- TOP" : "";
                sb.append(String.format("  | %-21s |%s\n", gelas.get(i), top));
            } else {
                sb.append("  |        (kosong)       |\n");
            }
        }
        sb.append("  +-----------------------+");
        txtGelas.setText(sb.toString());
        lblUlasan.setText("Ulasan (Double Linked List): " + ulasanList.baca());
    }

    private void aksiSajikan() {
        if (antrian.isEmpty()) return;
        Pelanggan p = antrian.peek();

        if (gelas.equals(p.resep)) {
            antrian.poll();
            gelas.clear();
            dilayani++;
            int bonusSabar = sabarPelanggan * 50 + (p.vip ? 50 : 0);
            skor += bonusSabar;
            sabarPelanggan = 3;
            memberSudahDicek = false;
            ulasanList.tambah("\"" + p.targetKopi + " pas banget!\" - " + p.nama);
            KopiUIHelper.info("PESANAN TEPAT!", p.nama + " puas dengan " + p.targetKopi + " (+" + bonusSabar + " Poin).");
        } else {
            sabarPelanggan--;
            reputasi -= 20;
            gelas.clear();
            if (sabarPelanggan <= 0) {
                antrian.poll();
                sabarPelanggan = 3;
                memberSudahDicek = false;
                ulasanList.tambah("\"Kelamaan salah terus, saya pergi aja!\" - " + p.nama);
                KopiUIHelper.info("PELANGGAN PERGI!", p.nama + " kehabisan kesabaran (-20% Reputasi).");
            } else {
                KopiUIHelper.info("RACIKAN SALAH!", "Urutan salah! Sisa sabar " + p.nama + ": " + sabarPelanggan + "/3 (-20% Reputasi).");
            }
        }
        updateLayar();

        if (reputasi <= 0 || antrian.isEmpty()) {
            leaderboard.add(skor);
            KopiData.sortSkorDesc(leaderboard);

            String judul = (reputasi <= 0) ? "WARUNG TUTUP (GAME OVER)" : "SHIFT MALAM SELESAI!";
            String msg = "Skor Akhir: " + skor + " Poin | Terlayani: " + dilayani + "/" + TARGET +
                         "\nBy Rifqi Azka Fakhriyan & Kevin Ardyan Syah\n\nIngin main lagi dengan antrian pelanggan baru?";
            int ulang = JOptionPane.showConfirmDialog(this, msg, judul, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (ulang == JOptionPane.YES_OPTION) mulaiShiftBaru(false);
            else System.exit(0);
        }
    }

    private void aksiLihatLeaderboard() {
        if (leaderboard.isEmpty()) {
            KopiUIHelper.info("PAPAN SKOR (Selection Sort)", "Belum ada rekor shift yang selesai.\nSelesaikan 1 shift untuk mencatat skor!");
            return;
        }
        StringBuilder sb = new StringBuilder("REKOR SKOR TERTINGGI (Selection Sort):\n\n");
        for (int i = 0; i < Math.min(5, leaderboard.size()); i++) {
            sb.append((i + 1)).append(". ").append(leaderboard.get(i)).append(" Poin\n");
        }
        KopiUIHelper.info("PAPAN SKOR", sb.toString());
    }

    private void aksiCekMember() {
        if (antrian.isEmpty() || memberSudahDicek) return;
        String in = JOptionPane.showInputDialog(this, "Masukkan Kode Member (Contoh: " + antrian.peek().kodeMember + "):");
        if (in != null && !in.trim().isEmpty()) {
            String res = memberHash.cek(in.trim());
            if (res != null) {
                skor += 50; memberSudahDicek = true; updateLayar();
                KopiUIHelper.info("HASH TABLE MEMBER", res);
            } else {
                KopiUIHelper.info("TIDAK DITEMUKAN", "Kode member tidak terdaftar.");
            }
        }
    }

    private void aksiSortSearchBahan() {
        BahanKopi[] salinan = Arrays.copyOf(rakBahan, rakBahan.length);
        KopiData.sortBahan(salinan);
        StringBuilder sb = new StringBuilder("STOK RAK BAHAN (Bubble Sort Takaran):\n");
        for (BahanKopi b : salinan) sb.append("- ").append(b.nama).append(" : ").append(b.ml).append(" ml (Stok: ").append(b.stok).append(")\n");
        sb.append("\nKetik NAMA bahan (Linear) atau ANGKA ml (Binary):");

        String q = JOptionPane.showInputDialog(this, sb.toString(), "RAK BAHAN", JOptionPane.PLAIN_MESSAGE);
        if (q != null && !q.trim().isEmpty()) {
            try {
                BahanKopi b = KopiData.binarySearch(salinan, Integer.parseInt(q.trim()));
                KopiUIHelper.info("BINARY SEARCH", b != null ? "Ketemu: " + b.nama + " (Stok: " + b.stok + ")" : "Tidak ada.");
            } catch (NumberFormatException e) {
                BahanKopi b = KopiData.linearSearch(salinan, q);
                KopiUIHelper.info("LINEAR SEARCH", b != null ? "Ketemu: " + b.nama + " (Stok: " + b.stok + ")" : "Tidak ada.");
            }
        }
    }

    private void aksiBelanjaSupplier() {
        String peta = petaSupplier.scanWilayahDFS(lokasiWarung, new HashSet<>(), 0);
        String[] opsi = {"Roastery (-40 Poin)", "Agen Susu (-35 Poin)", "Gudang Aren (-70 Poin)", "Batal"};
        int p = JOptionPane.showOptionDialog(this, "RUTE SUPPLIER (Graph DFS Rekursif):\n\n" + peta + "\nPilih tujuan restock:",
            "BELANJA SUPPLIER", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opsi, opsi[0]);

        if (p == 0 && skor >= 40) { skor -= 40; tambahStok("Espresso", 3); tambahStok("Cokelat", 3); updateLayar(); }
        else if (p == 1 && skor >= 35) { skor -= 35; tambahStok("Susu", 3); tambahStok("Es Batu", 3); updateLayar(); }
        else if (p == 2 && skor >= 70) { skor -= 70; for (BahanKopi b : rakBahan) b.stok += 3; updateLayar(); }
        else if (p >= 0 && p <= 2) KopiUIHelper.info("POIN KURANG", "Poin tidak cukup untuk belanja ke supplier tersebut.");
    }

    private void tambahStok(String nama, int jumlah) {
        BahanKopi b = KopiData.linearSearch(rakBahan, nama);
        if (b != null) b.stok += jumlah;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WarungKopiGame().setVisible(true));
    }
}