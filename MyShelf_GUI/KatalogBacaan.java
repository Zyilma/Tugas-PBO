import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Bacaan {
    private String judul;
    private String kategori;
    private String status;
    private double rating;
    private int progres;

    public Bacaan(String judul, String kategori, String status, double rating, int progres) {
        this.judul = judul;
        this.kategori = kategori;
        this.status = status;
        this.rating = rating;
        this.progres = progres;
    }

    public String getJudul()    { return judul; }
    public String getKategori() { return kategori; }
    public String getStatus()   { return status; }
    public double getRating()   { return rating; }
    public int getProgres()     { return progres; }

    public void setStatus(String status) { this.status = status; }
    public void setProgres(int progres)  { this.progres = progres; }
    public void setRating(double rating) { this.rating = rating; }
}

public class KatalogBacaan extends JFrame {

    private static final Color WARNA_UTAMA = new Color(227, 182, 100); 
    private static final Color WARNA_TAMBAH = new Color(39, 174, 96);   // hijau: tombol + Tambah, progress bar
    private static final Color WARNA_EDIT = new Color(41, 128, 185);    // biru: tombol Edit Status, filter
    private static final String[] DAFTAR_STATUS = {"Sedang Dibaca", "Selesai", "Wishlist"};
    private static final String[] DAFTAR_KATEGORI = {"Buku", "Komik", "Film"};

    private ArrayList<Bacaan> daftar = new ArrayList<>();
    private String filterStatus = "Semua";
    private Bacaan bacaanTerpilih;

    private JTextField txtJudul = new JTextField();
    private JComboBox<String> cmbKategori = new JComboBox<>(DAFTAR_KATEGORI);
    private JComboBox<String> cmbStatus = new JComboBox<>(DAFTAR_STATUS);
    private JSpinner spnRating = new JSpinner(new SpinnerNumberModel(4.0, 0.0, 5.0, 0.1));
    private JSpinner spnProgres = new JSpinner(new SpinnerNumberModel(10, 0, 100, 5));

    private JTextField txtCari = new JTextField();
    private JPanel panelKartu = new JPanel(new GridLayout(0, 1, 0, 10));

    public KatalogBacaan() {
        setTitle("MyShelf");
        setSize(900, 640);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getRootPane().setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        isiDataAwal();
        spnRating.setEditor(new JSpinner.NumberEditor(spnRating, "0.0"));

        JPanel kiri = buatPanelKiri();
        JPanel kanan = buatPanelKanan();

        kiri.setPreferredSize(new Dimension(0, 0));
        kanan.setPreferredSize(new Dimension(0, 0));

        JPanel utama = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weighty = 1;

        c.gridx = 0;
        c.weightx = 0.3;
        c.insets = new Insets(0, 0, 0, 15);
        utama.add(kiri, c);

        c.gridx = 1;
        c.weightx = 0.7;
        c.insets = new Insets(0, 0, 0, 0);
        utama.add(kanan, c);

        add(utama);
        tampilkanKartu();
    }

    private void isiDataAwal() {
        daftar.add(new Bacaan("Laskar Pelangi", "Buku", "Selesai", 4.8, 100));
        daftar.add(new Bacaan("Atomic Habits", "Buku", "Sedang Dibaca", 4.7, 60));
        daftar.add(new Bacaan("One Piece Vol. 100", "Komik", "Sedang Dibaca", 4.9, 40));
        daftar.add(new Bacaan("Your Name", "Film", "Selesai", 4.6, 100));
        daftar.add(new Bacaan("Dilan 1990", "Buku", "Wishlist", 4.2, 0));
        daftar.add(new Bacaan("Demon Slayer Vol. 1", "Komik", "Wishlist", 4.5, 0));
    }

    private JPanel buatPanelKiri() {
        JLabel lblJudul = new JLabel("Tambah Bacaan");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.add(new JLabel("Judul"));          form.add(txtJudul);
        form.add(new JLabel("Kategori"));       form.add(cmbKategori);
        form.add(new JLabel("Status"));         form.add(cmbStatus);
        form.add(new JLabel("Rating (0 - 5)")); form.add(spnRating);
        form.add(new JLabel("Progres (%)"));    form.add(spnProgres);

        JButton btnTambah = buatTombol("+ Tambah", WARNA_TAMBAH);
        JButton btnEditStatus = buatTombol("Edit Status", WARNA_EDIT);
        btnTambah.addActionListener(e -> tambahBacaan());
        btnEditStatus.addActionListener(e -> editStatus());

        JPanel panelTombol = new JPanel(new GridLayout(1, 2, 8, 0));
        panelTombol.add(btnTambah);
        panelTombol.add(btnEditStatus);

        JLabel lblCatatan = new JLabel("<html>Klik kartu di kanan untuk memilihnya,<br>"
                + "ubah status, rating, atau progres,<br>"
                + "lalu tekan Edit Status.<br>"
                + "Progres hanya untuk Sedang Dibaca.</html>");
        lblCatatan.setFont(new Font("Arial", Font.PLAIN, 11));
        lblCatatan.setForeground(Color.GRAY);

        JPanel bawah = new JPanel(new BorderLayout(0, 10));
        bawah.add(panelTombol, BorderLayout.NORTH);
        bawah.add(lblCatatan, BorderLayout.CENTER);

        JPanel kartuKiri = new JPanel(new BorderLayout(0, 12));
        kartuKiri.setBorder(borderBiasa());
        kartuKiri.add(lblJudul, BorderLayout.NORTH);
        kartuKiri.add(form, BorderLayout.CENTER);
        kartuKiri.add(bawah, BorderLayout.SOUTH);

        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.add(kartuKiri, BorderLayout.NORTH);
        return pembungkus;
    }

    private JPanel buatPanelKanan() {
        JLabel lblDaftar = new JLabel("Daftar Bacaan");
        lblDaftar.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel panelCari = new JPanel(new BorderLayout(8, 0));
        panelCari.add(new JLabel("Cari judul:"), BorderLayout.WEST);
        panelCari.add(txtCari, BorderLayout.CENTER);
        txtCari.addCaretListener(e -> tampilkanKartu());

        JPanel panelFilter = new JPanel(new GridLayout(1, 4, 8, 0));
        ButtonGroup grupFilter = new ButtonGroup();
        for (String nama : new String[]{"Semua", "Sedang Dibaca", "Selesai", "Wishlist"}) {
            JToggleButton tombol = buatFilter(nama);
            grupFilter.add(tombol);
            panelFilter.add(tombol);
        }

        JPanel atas = new JPanel(new GridLayout(3, 1, 0, 8));
        atas.add(lblDaftar);
        atas.add(panelCari);
        atas.add(panelFilter);

        JPanel pembungkusKartu = new JPanel(new BorderLayout());
        pembungkusKartu.add(panelKartu, BorderLayout.NORTH);
        JScrollPane scrollKartu = new JScrollPane(pembungkusKartu);
        scrollKartu.setBorder(null);

        JPanel kanan = new JPanel(new BorderLayout(0, 12));
        kanan.setBorder(borderBiasa());
        kanan.add(atas, BorderLayout.NORTH);
        kanan.add(scrollKartu, BorderLayout.CENTER);
        return kanan;
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton tombol = new JButton(teks);
        tombol.setBackground(warna);
        tombol.setForeground(Color.WHITE);
        tombol.setFont(new Font("Arial", Font.BOLD, 14));
        tombol.setFocusPainted(false);
        tombol.setOpaque(true);
        tombol.setBorderPainted(false);
        return tombol;
    }

    private JToggleButton buatFilter(String teks) {
        JToggleButton tombol = new JToggleButton(teks, teks.equals("Semua"));
        tombol.setFont(new Font("Arial", Font.BOLD, 12));
        tombol.setFocusPainted(false);
        tombol.setContentAreaFilled(false);
        tombol.setOpaque(true);
        tombol.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(6, 4, 6, 4)));

        tombol.addItemListener(e -> aturWarnaFilter(tombol));
        tombol.addActionListener(e -> {
            filterStatus = teks;
            tampilkanKartu();
        });
        aturWarnaFilter(tombol);
        return tombol;
    }

    private void aturWarnaFilter(JToggleButton tombol) {
        if (tombol.isSelected()) {
            tombol.setBackground(WARNA_EDIT);
            tombol.setForeground(Color.WHITE);
        } else {
            tombol.setBackground(Color.WHITE);
            tombol.setForeground(new Color(60, 60, 60));
        }
    }

    private Border borderBiasa() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }

    private Border borderTerpilih() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(WARNA_UTAMA, 2),
                BorderFactory.createEmptyBorder(11, 11, 11, 11));
    }

    private JPanel buatKartu(Bacaan b) {
        JPanel kartu = new JPanel(new BorderLayout(12, 0));
        kartu.setBackground(Color.WHITE);
        kartu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        kartu.setBorder(b == bacaanTerpilih ? borderTerpilih() : borderBiasa());

        JLabel lblTag = new JLabel(" " + b.getKategori() + " ");
        lblTag.setOpaque(true);
        lblTag.setBackground(warnaKategori(b.getKategori()));
        lblTag.setForeground(Color.WHITE);
        lblTag.setFont(new Font("Arial", Font.BOLD, 12));
        JPanel panelTag = new JPanel(new GridBagLayout());
        panelTag.setOpaque(false);
        panelTag.setPreferredSize(new Dimension(60, 0));  
        panelTag.add(lblTag);

        JLabel lblNama = new JLabel(b.getJudul());
        lblNama.setFont(new Font("Arial", Font.BOLD, 15));
        JProgressBar barProgres = new JProgressBar(0, 100);
        barProgres.setValue(b.getProgres());
        barProgres.setForeground(WARNA_TAMBAH);
        JPanel panelTengah = new JPanel(new BorderLayout(0, 6));
        panelTengah.setOpaque(false);
        panelTengah.add(lblNama, BorderLayout.NORTH);
        panelTengah.add(barProgres, BorderLayout.SOUTH);

        JLabel lblStatus = new JLabel(b.getStatus(), SwingConstants.RIGHT);
        JLabel lblRating = new JLabel("\u2605 " + b.getRating(), SwingConstants.RIGHT);
        lblRating.setForeground(new Color(230, 160, 0));
        JPanel panelKanan = new JPanel(new GridLayout(2, 1));
        panelKanan.setOpaque(false);
        panelKanan.add(lblStatus);
        panelKanan.add(lblRating);

        kartu.add(panelTag, BorderLayout.WEST);
        kartu.add(panelTengah, BorderLayout.CENTER);
        kartu.add(panelKanan, BorderLayout.EAST);

        kartu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                pilihKartu(b);
            }
        });
        return kartu;
    }

    private Color warnaKategori(String kategori) {
        switch (kategori) {
            case "Komik": return new Color(100, 151, 227);
            case "Film":  return new Color(174, 115, 222);
            default:      return WARNA_UTAMA;
        }
    }

    private void tampilkanKartu() {
        panelKartu.removeAll();
        String kata = txtCari.getText().trim().toLowerCase();
        boolean terpilihTampil = false;

        for (Bacaan b : daftar) {
            boolean cocokStatus = filterStatus.equals("Semua") || b.getStatus().equals(filterStatus);
            boolean cocokKata = b.getJudul().toLowerCase().contains(kata);
            if (cocokStatus && cocokKata) {
                panelKartu.add(buatKartu(b));
                if (b == bacaanTerpilih) {
                    terpilihTampil = true;
                }
            }
        }
        if (!terpilihTampil) {
            bacaanTerpilih = null;
        }

        panelKartu.revalidate();
        panelKartu.repaint();
    }

    private void pilihKartu(Bacaan b) {
        bacaanTerpilih = b;
        cmbStatus.setSelectedItem(b.getStatus());
        spnRating.setValue(b.getRating());
        spnProgres.setValue(Math.max(1, Math.min(99, b.getProgres())));
        tampilkanKartu();
    }

    private double ambilRating() {
        return Math.round(((Double) spnRating.getValue()) * 10) / 10.0;
    }

    private int hitungProgres(String status, int nilaiSpinner) {
        switch (status) {
            case "Selesai":  return 100;
            case "Wishlist": return 0;
            default:         return Math.max(1, Math.min(99, nilaiSpinner));  // Sedang Dibaca: 1-99
        }
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void tambahBacaan() {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            peringatan("Judul tidak boleh kosong!");
            return;
        }

        String kategori = (String) cmbKategori.getSelectedItem();
        String status = (String) cmbStatus.getSelectedItem();
        int progres = hitungProgres(status, (Integer) spnProgres.getValue());

        daftar.add(new Bacaan(judul, kategori, status, ambilRating(), progres));
        txtJudul.setText("");
        tampilkanKartu();
    }

    private void editStatus() {
        if (bacaanTerpilih == null) {
            peringatan("Pilih salah satu kartu dengan mengkliknya!");
            return;
        }

        String status = (String) cmbStatus.getSelectedItem();
        bacaanTerpilih.setStatus(status);
        bacaanTerpilih.setProgres(hitungProgres(status, (Integer) spnProgres.getValue()));
        bacaanTerpilih.setRating(ambilRating());
        tampilkanKartu();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KatalogBacaan().setVisible(true));
    }
}