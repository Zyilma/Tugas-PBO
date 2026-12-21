package src.GUI;

import javax.swing.*;
import javax.swing.plaf.basic.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;

import src.dao.BacaanDAO;
import src.dao.DBUtil;
import src.Model.Bacaan;

public class KatalogBacaan extends JFrame {

    // Tema Soft Indigo & Periwinkle
    private static final Color WARNA_UTAMA  = new Color(99, 102, 241);   // #6366F1
    private static final Color WARNA_AKSI   = new Color(79, 70, 229);    // #4F46E5
    private static final Color WARNA_LATAR  = new Color(248, 250, 252);  // #F8FAFC
    private static final Color WARNA_GARIS  = new Color(226, 232, 240);
    private static final Color WARNA_TEKS   = new Color(30, 41, 59);
    private static final Color WARNA_PUDAR  = new Color(100, 116, 139);

    private static final String[] DAFTAR_STATUS = {"Sedang Dibaca", "Selesai", "Wishlist"};
    private static final String[] DAFTAR_KATEGORI = {"Buku", "Komik", "Film"};

    private ArrayList<Bacaan> daftar = new ArrayList<>();
    private String filterStatus = "Semua";
    private Bacaan bacaanTerpilih;
    private PanelBulat kartuTerpilih;

    private JPanel panelKartu;
    private JTextField txtCari, txtJudul;
    private JComboBox<String> cmbKategori, cmbStatus;
    private JSpinner spnRating, spnProgres;
    private JToggleButton btnSemua, btnDibaca, btnSelesai, btnWishlist;
    private JButton btnTambah, btnEditStatus;

    public KatalogBacaan() {
        setTitle("MyShelf");
        // ukuran disesuaikan agar tidak melebihi layar
        Rectangle layar = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        setSize(Math.min(1150, layar.width), Math.min(820, layar.height));
        setMinimumSize(new Dimension(Math.min(900, layar.width), Math.min(660, layar.height)));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        isiDataAwal();
        inisialisasiKomponen();
        susunTampilan();
        pasangEvent();
        tampilkanKartu();
    }

    private void isiDataAwal() {
        try {
            DBUtil.siapkan();
            daftar.addAll(BacaanDAO.ambilSemua());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal terhubung ke database!\n"
                  + "Pastikan MySQL di XAMPP sudah Start dan driver MySQL (jar) ada di classpath.\n\n"
                  + e.getMessage(),
                    "Error Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void inisialisasiKomponen() {
        txtJudul = new JTextField();
        aturField(txtJudul);

        cmbKategori = buatCombo(DAFTAR_KATEGORI);
        cmbStatus = buatCombo(DAFTAR_STATUS);

        spnRating = buatSpinner(new SpinnerNumberModel(4.0, 0.0, 5.0, 0.1));
        JSpinner.NumberEditor editorRating = new JSpinner.NumberEditor(spnRating, "0.0");
        spnRating.setEditor(editorRating);
        aturEditor(spnRating);
        spnProgres = buatSpinner(new SpinnerNumberModel(10, 0, 100, 5));
        aturEditor(spnProgres);

        txtCari = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = halus(g);
                g2.setColor(WARNA_PUDAR);
                g2.setStroke(new BasicStroke(1.6f));
                int y = getHeight() / 2 - 7;
                g2.drawOval(12, y, 11, 11);
                g2.drawLine(21, y + 10, 26, y + 15);
                g2.dispose();
            }
        };
        aturField(txtCari);
        txtCari.setBorder(new BorderBulat(WARNA_GARIS, new Insets(6, 36, 6, 10)));

        btnSemua    = buatFilter("Semua", true);
        btnDibaca   = buatFilter("Sedang Dibaca", false);
        btnSelesai  = buatFilter("Selesai", false);
        btnWishlist = buatFilter("Wishlist", false);
        ButtonGroup grupFilter = new ButtonGroup();
        grupFilter.add(btnSemua);
        grupFilter.add(btnDibaca);
        grupFilter.add(btnSelesai);
        grupFilter.add(btnWishlist);

        btnTambah     = buatTombol("+ Tambah",    WARNA_AKSI);
        btnEditStatus = buatTombol("Edit Status", WARNA_UTAMA);
    }

    private static Font font(int gaya, int ukuran) {
        return new Font("Arial", gaya, ukuran);
    }

    private static Graphics2D halus(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        return g2;
    }

    private JLabel buatLabel(String teks, int gaya, int ukuran, Color warna) {
        JLabel label = new JLabel(teks);
        label.setFont(font(gaya, ukuran));
        label.setForeground(warna);
        return label;
    }

    private void aturField(JTextField field) {
        field.setFont(font(Font.PLAIN, 15));
        field.setForeground(WARNA_TEKS);
        field.setOpaque(false);
        field.setBorder(new BorderBulat(WARNA_GARIS, new Insets(6, 10, 6, 10)));
        field.setPreferredSize(new Dimension(100, 36));
    }

    private JComboBox<String> buatCombo(String[] isi) {
        JComboBox<String> combo = new JComboBox<>(isi);
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                return new TombolPanah(SwingConstants.SOUTH);
            }
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle r, boolean fokus) {
                g.setColor(Color.WHITE);
                g.fillRect(r.x, r.y, r.width, r.height);
            }
        });
        combo.setFont(font(Font.PLAIN, 15));
        combo.setBackground(Color.WHITE);
        combo.setForeground(WARNA_TEKS);
        combo.setBorder(new BorderBulat(WARNA_GARIS, new Insets(3, 6, 3, 4)));
        combo.setPreferredSize(new Dimension(100, 36));
        return combo;
    }

    private JSpinner buatSpinner(SpinnerNumberModel model) {
        JSpinner spinner = new JSpinner(model);
        spinner.setUI(new BasicSpinnerUI() {
            @Override
            protected Component createNextButton() {
                JButton b = new TombolPanah(SwingConstants.NORTH);
                installNextButtonListeners(b);
                return b;
            }
            @Override
            protected Component createPreviousButton() {
                JButton b = new TombolPanah(SwingConstants.SOUTH);
                installPreviousButtonListeners(b);
                return b;
            }
        });
        spinner.setBackground(Color.WHITE);
        spinner.setBorder(new BorderBulat(WARNA_GARIS, new Insets(3, 6, 3, 6)));
        spinner.setPreferredSize(new Dimension(100, 36));
        return spinner;
    }

    private void aturEditor(JSpinner spinner) {
        JTextField field = ((JSpinner.DefaultEditor) spinner.getEditor()).getTextField();
        field.setFont(font(Font.PLAIN, 15));
        field.setForeground(WARNA_TEKS);
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 6));
    }

    private JButton buatTombol(String teks, Color warna) {
        JButton tombol = new JButton(teks) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = halus(g);
                g2.setColor(getModel().isPressed() ? getBackground().darker() : getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        tombol.setBackground(warna);
        tombol.setForeground(Color.WHITE);
        tombol.setFont(font(Font.BOLD, 15));
        polos(tombol);
        tombol.setPreferredSize(new Dimension(130, 38));
        return tombol;
    }

    private void polos(AbstractButton tombol) {
        tombol.setFocusPainted(false);
        tombol.setContentAreaFilled(false);
        tombol.setBorderPainted(false);
        tombol.setOpaque(false);
        tombol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private JToggleButton buatFilter(String teks, boolean dipilih) {
        JToggleButton tombol = new JToggleButton(teks, dipilih) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = halus(g);
                g2.setColor(isSelected() ? WARNA_UTAMA : Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.setColor(isSelected() ? WARNA_UTAMA : WARNA_GARIS);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.dispose();
                setForeground(isSelected() ? Color.WHITE : WARNA_TEKS);
                super.paintComponent(g);
            }
        };
        tombol.setFont(font(Font.BOLD, 14));
        polos(tombol);
        tombol.setPreferredSize(new Dimension(100, 38));
        return tombol;
    }

    //method untuk mengatur tampilan
    private void susunTampilan() {
        JPanel akar = new JPanel(new BorderLayout());
        akar.setBackground(WARNA_LATAR);
        setContentPane(akar);

        JPanel isi = new JPanel(new BorderLayout(18, 0));
        isi.setOpaque(false);
        isi.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));
        isi.add(buatPanelForm(), BorderLayout.WEST);
        isi.add(buatPanelDaftar(), BorderLayout.CENTER);
        akar.add(isi, BorderLayout.CENTER);
    }

    private JPanel buatPanelForm() {
        PanelBulat kartu = new PanelBulat(new GridBagLayout());
        kartu.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        c.insets = new Insets(0, 0, 18, 0);
        kartu.add(buatLabel("Tambah Bacaan", Font.BOLD, 23, WARNA_TEKS), c);

        String[] nama = {"Judul", "Kategori", "Status", "Rating (0 - 5)", "Progres (%)"};
        JComponent[] input = {txtJudul, cmbKategori, cmbStatus, spnRating, spnProgres};
        for (int i = 0; i < nama.length; i++) {
            c.insets = new Insets(0, 0, 7, 0);
            kartu.add(buatLabel(nama[i], Font.BOLD, 15, WARNA_TEKS), c);
            c.insets = new Insets(0, 0, 14, 0);
            kartu.add(input[i], c);
        }

        JPanel aksi = new JPanel(new GridLayout(1, 2, 10, 0));
        aksi.setOpaque(false);
        aksi.add(btnTambah);
        aksi.add(btnEditStatus);
        c.insets = new Insets(2, 0, 12, 0);
        kartu.add(aksi, c);

        kartu.add(buatLabel("<html>Klik kartu di kanan untuk memilihnya,<br>ubah status, rating, atau progres,<br>"
                + "lalu tekan Edit Status.<br>Progres hanya untuk Sedang Dibaca.</html>",
                Font.PLAIN, 13, WARNA_PUDAR), c);

        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setOpaque(false);
        pembungkus.setPreferredSize(new Dimension(322, 0));
        pembungkus.add(kartu, BorderLayout.NORTH);
        return pembungkus;
    }

    private JPanel buatPanelDaftar() {
        PanelBulat panel = new PanelBulat(new BorderLayout(0, 14));
        panel.setBorder(BorderFactory.createEmptyBorder(18, 18, 12, 18));

        JPanel cari = new JPanel(new BorderLayout(12, 0));
        cari.setOpaque(false);
        cari.add(buatLabel("Cari judul:", Font.BOLD, 15, WARNA_TEKS), BorderLayout.WEST);
        cari.add(txtCari, BorderLayout.CENTER);

        JPanel filter = new JPanel(new GridLayout(1, 4, 12, 0));
        filter.setOpaque(false);
        filter.add(btnSemua);
        filter.add(btnDibaca);
        filter.add(btnSelesai);
        filter.add(btnWishlist);

        JPanel atas = new JPanel(new GridLayout(3, 1, 0, 10));
        atas.setOpaque(false);
        atas.add(buatLabel("Daftar Bacaan", Font.BOLD, 23, WARNA_TEKS));
        atas.add(cari);
        atas.add(filter);

        panelKartu = new PanelDaftarKartu();
        JScrollPane scroll = new JScrollPane(panelKartu,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(14, 0));
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = new Color(199, 210, 254);
                trackColor = WARNA_LATAR;
            }
            @Override
            protected JButton createDecreaseButton(int o) { return new TombolPanah(NORTH); }
            @Override
            protected JButton createIncreaseButton(int o) { return new TombolPanah(SOUTH); }
            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
                Graphics2D g2 = halus(g);
                g2.setColor(thumbColor);
                g2.fillRoundRect(r.x + 2, r.y, r.width - 4, r.height, 10, 10);
                g2.dispose();
            }
        });

        panel.add(atas, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // Method untuk frame kartu
    private PanelBulat buatKartu(Bacaan b) {
        PanelBulat kartu = new PanelBulat(new BorderLayout(20, 0));
        kartu.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        kartu.setBorder(BorderFactory.createEmptyBorder(18, 22, 16, 18));
        if (b == bacaanTerpilih) {
            kartu.setTerpilih(true);
            kartuTerpilih = kartu;
        }

        JPanel kiri = new JPanel(new GridBagLayout());
        kiri.setOpaque(false);
        kiri.setPreferredSize(new Dimension(70, 0));
        kiri.add(new LabelKategori(b.getKategori()));

        JPanel tengah = new JPanel(new BorderLayout(0, 14));
        tengah.setOpaque(false);
        JLabel judul = buatLabel(b.getJudul(), Font.BOLD, 19, WARNA_TEKS);
        judul.setMinimumSize(new Dimension(0, 0));
        tengah.add(judul, BorderLayout.NORTH);
        tengah.add(new BarProgres(b.getProgres()), BorderLayout.CENTER);

        JPanel kanan = new JPanel(new GridLayout(2, 1, 0, 8));
        kanan.setOpaque(false);
        kanan.setPreferredSize(new Dimension(115, 0));
        JLabel status = buatLabel(b.getStatus(), Font.BOLD, 14, WARNA_TEKS);
        JLabel rating = buatLabel("\u2605 " + String.format(Locale.US, "%.1f", b.getRating()),
                Font.BOLD, 14, new Color(217, 155, 20));
        status.setHorizontalAlignment(SwingConstants.RIGHT);
        rating.setHorizontalAlignment(SwingConstants.RIGHT);
        kanan.add(status);
        kanan.add(rating);

        kartu.add(kiri, BorderLayout.WEST);
        kartu.add(tengah, BorderLayout.CENTER);
        kartu.add(kanan, BorderLayout.EAST);
        kartu.addMouseListener(new KlikKartu(b, kartu));
        return kartu;
    }

    // Method untuk menampilkan kartu yang dipilih
    private void tampilkanKartu() {
        panelKartu.removeAll();
        kartuTerpilih = null;
        String kata = txtCari.getText().trim().toLowerCase();

        for (Bacaan b : daftar) {
            boolean cocokStatus = filterStatus.equals("Semua") || b.getStatus().equals(filterStatus);
            boolean cocokKata = b.getJudul().toLowerCase().contains(kata);
            if (cocokStatus && cocokKata) {
                panelKartu.add(buatKartu(b));
                panelKartu.add(Box.createVerticalStrut(10));
            }
        }

        if (kartuTerpilih == null) {
            bacaanTerpilih = null;
        }

        panelKartu.revalidate();
        panelKartu.repaint();
    }

    private int hitungProgres(String status, int nilaiSpinner) {
        switch (status) {
            case "Selesai":  return 100;
            case "Wishlist": return 0;
            default:         return Math.max(1, Math.min(99, nilaiSpinner)); 
        }
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private double ambilRating() {
        return Math.round(((Number) spnRating.getValue()).doubleValue() * 10) / 10.0;
    }

    // menambah bacaan dari form di sebelah kiri
    private void tambahBacaan() {
        String judul = txtJudul.getText().trim();
        if (judul.isEmpty()) {
            peringatan("Judul tidak boleh kosong!");
            return;
        }

        String kategori = (String) cmbKategori.getSelectedItem();
        String status = (String) cmbStatus.getSelectedItem();
        int progres = hitungProgres(status, (Integer) spnProgres.getValue());

        try {
            Bacaan baru = new Bacaan(judul, kategori, status, ambilRating(), progres);
            BacaanDAO.tambah(baru);
            daftar.add(baru);
        } catch (SQLException ex) {
            peringatan("Gagal menyimpan ke database:\n" + ex.getMessage());
            return;
        }
        txtJudul.setText("");
        tampilkanKartu();

        JOptionPane.showMessageDialog(this,
                "\"" + judul + "\" berhasil ditambahkan ke katalog!",
                "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    // memperbarui kartu terpilih memakai isian form
    private void editStatus() {
        if (bacaanTerpilih == null) {
            peringatan("Pilih salah satu kartu dengan mengkliknya!");
            return;
        }

        String statusBaru = (String) cmbStatus.getSelectedItem();
        int progresBaru = hitungProgres(statusBaru, (Integer) spnProgres.getValue());
        double ratingBaru = ambilRating();

        try {
            BacaanDAO.ubah(bacaanTerpilih.getId(), statusBaru, ratingBaru, progresBaru);
        } catch (SQLException ex) {
            peringatan("Gagal memperbarui database:\n" + ex.getMessage());
            return;
        }
        bacaanTerpilih.setStatus(statusBaru);
        bacaanTerpilih.setProgres(progresBaru);
        bacaanTerpilih.setRating(ratingBaru);
        String judul = bacaanTerpilih.getJudul();
        tampilkanKartu();

        JOptionPane.showMessageDialog(this,
                "Data \"" + judul + "\" berhasil diperbarui.",
                "Berhasil", JOptionPane.INFORMATION_MESSAGE);
    }

    private void pasangEvent() {
        AksiFilter aksiFilter = new AksiFilter();
        btnSemua.addActionListener(aksiFilter);
        btnDibaca.addActionListener(aksiFilter);
        btnSelesai.addActionListener(aksiFilter);
        btnWishlist.addActionListener(aksiFilter);

        btnTambah.addActionListener(new AksiTambah());
        btnEditStatus.addActionListener(new AksiEditStatus());

        cmbStatus.addActionListener(e ->
                spnProgres.setEnabled("Sedang Dibaca".equals(cmbStatus.getSelectedItem())));

        txtCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                tampilkanKartu();
            }
        });
    }

    private class AksiFilter implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            filterStatus = e.getActionCommand();
            tampilkanKartu();
        }
    }

    private class AksiTambah implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            tambahBacaan();
        }
    }

    private class AksiEditStatus implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            editStatus();
        }
    }

    private class KlikKartu extends MouseAdapter {
        private Bacaan data;
        private PanelBulat kartu;

        public KlikKartu(Bacaan data, PanelBulat kartu) {
            this.data = data;
            this.kartu = kartu;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            if (kartuTerpilih != null) {
                kartuTerpilih.setTerpilih(false);
            }
            kartuTerpilih = kartu;
            bacaanTerpilih = data;
            kartu.setTerpilih(true);

            cmbStatus.setSelectedItem(data.getStatus());
            spnRating.setValue(data.getRating());
            spnProgres.setValue(data.getProgres());

            if (e.getClickCount() == 2) {
                JOptionPane.showMessageDialog(KatalogBacaan.this,
                        "Judul    : " + data.getJudul() + "\n"
                      + "Kategori : " + data.getKategori() + "\n"
                      + "Status   : " + data.getStatus() + "\n"
                      + "Rating   : " + data.getRating() + "\n"
                      + "Progres  : " + data.getProgres() + "%",
                        "Detail", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    // ===== Komponen tampilan =====
    private static class PanelBulat extends JPanel {
        private boolean terpilih;

        PanelBulat(LayoutManager layout) {
            super(layout);
            setOpaque(false);
        }

        void setTerpilih(boolean nilai) {
            terpilih = nilai;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = halus(g);
            int w = getWidth(), h = getHeight();
            g2.setColor(new Color(15, 23, 42, 12)); 
            g2.fillRoundRect(1, 3, w - 2, h - 3, 18, 18);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, w - 1, h - 3, 18, 18);
            g2.setColor(terpilih ? WARNA_UTAMA : WARNA_GARIS);
            g2.setStroke(new BasicStroke(terpilih ? 2f : 1f));
            g2.drawRoundRect(1, 1, w - 3, h - 5, 18, 18);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // daftar kartu satu kolom yang lebarnya mengikuti area scroll
    private static class PanelDaftarKartu extends JPanel implements Scrollable {
        PanelDaftarKartu() {
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 8));
        }
        public Dimension getPreferredScrollableViewportSize() { return getPreferredSize(); }
        public int getScrollableUnitIncrement(Rectangle r, int o, int d) { return 16; }
        public int getScrollableBlockIncrement(Rectangle r, int o, int d) { return r.height; }
        public boolean getScrollableTracksViewportWidth() { return true; }
        public boolean getScrollableTracksViewportHeight() { return false; }
    }

    private static class BorderBulat extends javax.swing.border.AbstractBorder {
        private final Color warna;
        private final Insets jarak;

        BorderBulat(Color warna, Insets jarak) {
            this.warna = warna;
            this.jarak = jarak;
        }
        @Override
        public Insets getBorderInsets(Component c) {
            return (Insets) jarak.clone();
        }
        @Override
        public Insets getBorderInsets(Component c, Insets i) {
            i.set(jarak.top, jarak.left, jarak.bottom, jarak.right);
            return i;
        }
        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = halus(g);
            g2.setColor(warna);
            g2.drawRoundRect(x, y, w - 1, h - 1, 12, 12);
            g2.dispose();
        }
    }

    private static class TombolPanah extends JButton {
        private final int arah;

        TombolPanah(int arah) {
            this.arah = arah;
            setBorder(null);
            setContentAreaFilled(false);
            setFocusable(false);
            setPreferredSize(new Dimension(20, 14));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = halus(g);
            g2.setColor(WARNA_PUDAR);
            g2.setStroke(new BasicStroke(1.6f));
            int x = getWidth() / 2, y = getHeight() / 2;
            int d = arah == SwingConstants.NORTH ? -2 : 2;
            g2.drawLine(x - 4, y - d, x, y + d);
            g2.drawLine(x, y + d, x + 4, y - d);
            g2.dispose();
        }
    }

    private static class LabelKategori extends JLabel {
        LabelKategori(String kategori) {
            super(kategori, CENTER);
            setFont(new Font("Arial", Font.BOLD, 14));
            switch (kategori) {
                case "Komik": warna(new Color(219, 234, 254), new Color(29, 100, 180)); break;
                case "Film":  warna(new Color(243, 232, 255), new Color(147, 51, 190)); break;
                default:      warna(new Color(254, 240, 199), new Color(166, 98, 10));
            }
            setPreferredSize(new Dimension(64, 28));
        }
        private void warna(Color latar, Color teks) {
            setBackground(latar);
            setForeground(teks);
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = halus(g);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class BarProgres extends JComponent {
        private final int nilai;

        BarProgres(int nilai) {
            this.nilai = Math.max(0, Math.min(100, nilai));
            setPreferredSize(new Dimension(100, 17));
        }
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = halus(g);
            int h = 17;
            g2.setColor(WARNA_GARIS);
            g2.fillRoundRect(0, 0, getWidth(), h, h, h);
            g2.setColor(WARNA_UTAMA);
            g2.fillRoundRect(0, 0, getWidth() * nilai / 100, h, h, h);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        UIManager.put("Button.focus", new javax.swing.plaf.ColorUIResource(new Color(0, 0, 0, 0)));
        UIManager.put("ToggleButton.focus", new javax.swing.plaf.ColorUIResource(new Color(0, 0, 0, 0)));

        SwingUtilities.invokeLater(() -> new KatalogBacaan().setVisible(true));
    }
}