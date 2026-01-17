import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MBankingApp extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private Nasabah userLogin = null;
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    // Komponen Dashboard yang perlu di-update
    private JLabel lblSaldoDashboard;
    private JLabel lblNamaDashboard;

    // Warna Tema Modern
    private final Color COLOR_PRIMARY = new Color(30, 60, 114);   // Biru Gelap
    private final Color COLOR_SECONDARY = new Color(42, 82, 152); // Biru Terang
    private final Color COLOR_ACCENT = new Color(255, 193, 7);    // Kuning Emas
    private final Color COLOR_BG_GRAY = new Color(245, 247, 250); // Abu sangat muda
    private final Color COLOR_GREEN = new Color(40, 167, 69);     // Hijau Sukses

    public MBankingApp() {
        setTitle("MBank: multi Rekening");
        // SETTING UKURAN LANDSCAPE (Lebar > Tinggi)
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // --- MENAMBAHKAN SEMUA HALAMAN ---
        mainPanel.add(createLoginPanel(), "LOGIN");
        mainPanel.add(createRegisterPanel(), "REGISTER");
        mainPanel.add(createDashboardPanel(), "DASHBOARD");

        // Halaman Fitur dengan Layout Sidebar
        mainPanel.add(createFeatureLayout("Transfer Dana", createTransferForm()), "PAGE_TRANSFER");
        mainPanel.add(createFeatureLayout("Isi Ulang Pulsa", createPulsaForm()), "PAGE_PULSA");
        mainPanel.add(createFeatureLayout("Token Listrik", createListrikForm()), "PAGE_LISTRIK");
        mainPanel.add(createFeatureLayout("Top Up Saldo", createTopUpForm()), "PAGE_TOPUP");
        mainPanel.add(createFeatureLayout("Riwayat Transaksi", createMutasiForm()), "PAGE_MUTASI");

        add(mainPanel);
    }

    // ==========================================
    // 1. HALAMAN LOGIN (SPLIT SCREEN)
    // ==========================================
    private JPanel createLoginPanel() {
        JPanel splitPanel = new JPanel(new GridLayout(1, 2)); // Bagi 2 Kolom

        // BAGIAN KIRI (BRANDING)
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(COLOR_PRIMARY);
        JLabel lblBrand = new JLabel("<html><div style='text-align: center;'>Selamat Datang di<br><span style='font-size: 24px'>MyBank System</span></div></html>");
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblBrand.setForeground(Color.WHITE);
        leftPanel.add(lblBrand);

        // BAGIAN KANAN (FORM)
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("LOGIN USER");
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitle.setForeground(COLOR_PRIMARY);

        JTextField txtRek = new JTextField(20);
        JPasswordField txtPin = new JPasswordField(20);
        styleTextField(txtRek);
        styleTextField(txtPin);

        JButton btnLogin = new JButton("MASUK SEKARANG");
        styleButton(btnLogin, COLOR_SECONDARY);

        JButton btnRegis = new JButton("Belum punya akun? Daftar");
        btnRegis.setBorderPainted(false);
        btnRegis.setContentAreaFilled(false);
        btnRegis.setForeground(Color.GRAY);
        btnRegis.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Logic Login
        btnLogin.addActionListener(e -> {
            String rek = txtRek.getText();
            String pin = new String(txtPin.getPassword());
            Nasabah n = BankDatabase.getNasabah(rek);

            if (n != null && n.cekPin(pin)) {
                userLogin = n;
                updateDashboardInfo();
                cardLayout.show(mainPanel, "DASHBOARD");
                txtRek.setText(""); txtPin.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Rekening atau PIN Salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRegis.addActionListener(e -> cardLayout.show(mainPanel, "REGISTER"));

        // Susun Form Kanan
        gbc.gridx=0; gbc.gridy=0; rightPanel.add(lblTitle, gbc);
        gbc.gridy=1; rightPanel.add(new JLabel("Nomor Rekening"), gbc);
        gbc.gridy=2; rightPanel.add(txtRek, gbc);
        gbc.gridy=3; rightPanel.add(new JLabel("PIN Akses"), gbc);
        gbc.gridy=4; rightPanel.add(txtPin, gbc);
        gbc.gridy=5; rightPanel.add(new JLabel(" "), gbc);
        gbc.gridy=6; rightPanel.add(btnLogin, gbc);
        gbc.gridy=7; rightPanel.add(btnRegis, gbc);

        splitPanel.add(leftPanel);
        splitPanel.add(rightPanel);
        return splitPanel;
    }

    // ==========================================
    // 2. HALAMAN REGISTER (SPLIT SCREEN)
    // ==========================================
    private JPanel createRegisterPanel() {
        JPanel splitPanel = new JPanel(new GridLayout(1, 2));

        // KIRI (BRANDING)
        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBackground(COLOR_ACCENT); // Warna beda dikit (Kuning/Emas)
        JLabel lblBrand = new JLabel("<html><div style='text-align: center; color: #333'>Bergabunglah<br>Bersama Kami</div></html>");
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 24));
        leftPanel.add(lblBrand);

        // KANAN (FORM)
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtNama = new JTextField(20);
        JTextField txtRek = new JTextField(20);
        JPasswordField txtPin = new JPasswordField(20);
        styleTextField(txtNama); styleTextField(txtRek); styleTextField(txtPin);

        JButton btnSimpan = new JButton("DAFTAR AKUN");
        styleButton(btnSimpan, COLOR_PRIMARY);

        JButton btnBatal = new JButton("Batal");
        btnBatal.addActionListener(e -> cardLayout.show(mainPanel, "LOGIN"));

        btnSimpan.addActionListener(e -> {
            String nama = txtNama.getText();
            String rek = txtRek.getText();
            String pin = new String(txtPin.getPassword());

            if(nama.isEmpty() || rek.isEmpty() || pin.length() != 6) {
                JOptionPane.showMessageDialog(this, "PIN Harus 6 Digit!");
                return;
            }
            if(BankDatabase.isRekeningExist(rek)) {
                JOptionPane.showMessageDialog(this, "Rekening sudah terdaftar!");
                return;
            }
            BankDatabase.tambahNasabah(new Nasabah(nama, rek, pin));
            JOptionPane.showMessageDialog(this, "Sukses! Silakan Login.");
            cardLayout.show(mainPanel, "LOGIN");
        });

        int y=0;
        gbc.gridx=0; gbc.gridy=y++; rightPanel.add(new JLabel("REGISTRASI BARU"), gbc);
        gbc.gridy=y++; rightPanel.add(new JLabel("Nama Lengkap"), gbc);
        gbc.gridy=y++; rightPanel.add(txtNama, gbc);
        gbc.gridy=y++; rightPanel.add(new JLabel("No Rekening"), gbc);
        gbc.gridy=y++; rightPanel.add(txtRek, gbc);
        gbc.gridy=y++; rightPanel.add(new JLabel("PIN (6 Digit)"), gbc);
        gbc.gridy=y++; rightPanel.add(txtPin, gbc);
        gbc.gridy=y++; rightPanel.add(btnSimpan, gbc);
        gbc.gridy=y++; rightPanel.add(btnBatal, gbc);

        splitPanel.add(leftPanel);
        splitPanel.add(rightPanel);
        return splitPanel;
    }

    // ==========================================
    // 3. DASHBOARD (GRID CARD LAYOUT)
    // ==========================================
    private JPanel createDashboardPanel() {
        JPanel basePanel = new JPanel(new BorderLayout());

        // --- HEADER (ATAS) ---
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARY);
        header.setPreferredSize(new Dimension(1000, 100));
        header.setBorder(new EmptyBorder(0, 40, 0, 40));

        lblNamaDashboard = new JLabel("Halo, User");
        lblNamaDashboard.setForeground(Color.WHITE);
        lblNamaDashboard.setFont(new Font("SansSerif", Font.PLAIN, 18));

        lblSaldoDashboard = new JLabel("Rp 0");
        lblSaldoDashboard.setForeground(COLOR_ACCENT);
        lblSaldoDashboard.setFont(new Font("SansSerif", Font.BOLD, 36));

        JPanel saldoPanel = new JPanel(new GridLayout(2,1));
        saldoPanel.setOpaque(false);
        saldoPanel.add(new JLabel("Saldo Aktif Anda:", SwingConstants.RIGHT) {{ setForeground(Color.LIGHT_GRAY); }});
        saldoPanel.add(lblSaldoDashboard);

        header.add(lblNamaDashboard, BorderLayout.WEST);
        header.add(saldoPanel, BorderLayout.EAST);

        // --- MENU GRID (TENGAH) ---
        JPanel menuPanel = new JPanel(new GridLayout(2, 3, 20, 20)); // 2 Baris, 3 Kolom
        menuPanel.setBackground(COLOR_BG_GRAY);
        menuPanel.setBorder(new EmptyBorder(40, 60, 40, 60));

        // Menambahkan Tombol Card Besar
        menuPanel.add(createBigButton("Transfer", "Kirim uang", "PAGE_TRANSFER", new Color(0, 123, 255)));
        menuPanel.add(createBigButton("Pulsa", "Isi ulang", "PAGE_PULSA", new Color(23, 162, 184)));
        menuPanel.add(createBigButton("PLN", "Token Listrik", "PAGE_LISTRIK", new Color(255, 193, 7)));
        menuPanel.add(createBigButton("Mutasi", "Cek Riwayat", "PAGE_MUTASI", new Color(108, 117, 125)));

        // Tombol Top Up
        menuPanel.add(createBigButton("Top Up", "Isi Saldo", "PAGE_TOPUP", COLOR_GREEN));

        JButton btnLogout = createBigButton("Keluar", "Akhiri Sesi", null, new Color(220, 53, 69));
        btnLogout.addActionListener(e -> {
            userLogin = null;
            cardLayout.show(mainPanel, "LOGIN");
        });
        menuPanel.add(btnLogout);

        basePanel.add(header, BorderLayout.NORTH);
        basePanel.add(menuPanel, BorderLayout.CENTER);
        return basePanel;
    }

    // ==========================================
    // 4. TEMPLATE HALAMAN FITUR (SIDEBAR + CONTENT)
    // ==========================================
    private JPanel createFeatureLayout(String title, JPanel contentForm) {
        JPanel wrapper = new JPanel(new BorderLayout());

        // --- SIDEBAR (KIRI) ---
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(COLOR_SECONDARY);
        sidebar.setPreferredSize(new Dimension(220, 600));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitle = new JLabel("MyBank");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // --- TOMBOL KEMBALI YANG DIPERBAIKI ---
        JButton btnBack = new JButton("<< Dashboard");

        // Reset Style Bawaan
        btnBack.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnBack.setForeground(Color.WHITE);
        btnBack.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnBack.setMaximumSize(new Dimension(180, 40));

        btnBack.setContentAreaFilled(false); // Transparan (Hapus background putih)
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efek Hover Manual: Text Kuning saat disentuh
        btnBack.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnBack.setForeground(COLOR_ACCENT);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnBack.setForeground(Color.WHITE);
            }
        });

        btnBack.addActionListener(e -> cardLayout.show(mainPanel, "DASHBOARD"));

        JLabel lblPage = new JLabel(title);
        lblPage.setForeground(COLOR_ACCENT);
        lblPage.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblPage.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Spacer
        sidebar.add(lblTitle);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(lblPage);
        sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
        sidebar.add(new JSeparator());
        sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
        sidebar.add(btnBack);

        // --- CONTENT (KANAN/TENGAH) ---
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(COLOR_BG_GRAY);

        // Bungkus form content biar rapi di tengah
        JPanel cardBox = new JPanel();
        cardBox.setLayout(new BoxLayout(cardBox, BoxLayout.Y_AXIS));
        cardBox.setBackground(Color.WHITE);
        cardBox.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200,200,200), 1),
                new EmptyBorder(30, 40, 30, 40)
        ));

        contentForm.setOpaque(false); // Biar background ikut cardBox
        cardBox.add(contentForm);

        centerPanel.add(cardBox);

        wrapper.add(sidebar, BorderLayout.WEST);
        wrapper.add(centerPanel, BorderLayout.CENTER);

        return wrapper;
    }

    // --- FORM TOP UP ---
    private JPanel createTopUpForm() {
        JPanel p = new JPanel(new GridLayout(7, 1, 10, 10));

        String[] metodes = {
                "Transfer Bank (BCA/Mandiri/BRI)",
                "Minimarket (Indomaret/Alfamart)",
                "E-Wallet (DANA/OVO/GoPay)",
                "Virtual Account"
        };
        JComboBox<String> cmbMetode = new JComboBox<>(metodes);

        String[] nominals = {"50000", "100000", "200000", "500000", "1000000"};
        JComboBox<String> cmbNominal = new JComboBox<>(nominals);
        cmbNominal.setEditable(true);

        JButton btnProses = new JButton("KONFIRMASI TOP UP");
        styleButton(btnProses, COLOR_GREEN);

        p.add(new JLabel("Pilih Metode Pembayaran"));
        p.add(cmbMetode);
        p.add(new JLabel("Nominal Top Up (Rp)"));
        p.add(cmbNominal);
        p.add(new JLabel("<html><small>*Biaya admin Rp 1.000 akan dipotong otomatis</small></html>"));
        p.add(new JLabel(" ")); // Spacer
        p.add(btnProses);

        btnProses.addActionListener(e -> {
            String metode = (String) cmbMetode.getSelectedItem();
            String strNominal = (String) cmbNominal.getSelectedItem();

            try {
                double nominal = Double.parseDouble(strNominal);
                if (nominal < 10000) {
                    JOptionPane.showMessageDialog(this, "Minimal Top Up Rp 10.000");
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Top Up Rp " + currencyFormat.format(nominal) + "\nVia: " + metode + "\n\nLanjutkan?",
                        "Konfirmasi", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    userLogin.kredit(nominal);
                    updateDashboardInfo();
                    JOptionPane.showMessageDialog(this, "Top Up Berhasil!\nSilakan cek saldo Anda.");
                    cardLayout.show(mainPanel, "DASHBOARD");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Nominal harus berupa angka!");
            }
        });
        return p;
    }

    // --- FORM TRANSFER ---
    private JPanel createTransferForm() {
        JPanel p = new JPanel(new GridLayout(6, 1, 10, 10));
        JTextField txtTujuan = new JTextField();
        JTextField txtNominal = new JTextField();
        styleTextField(txtTujuan); styleTextField(txtNominal);

        JButton btnKirim = new JButton("KIRIM SEKARANG");
        styleButton(btnKirim, COLOR_PRIMARY);

        p.add(new JLabel("Rekening Tujuan"));
        p.add(txtTujuan);
        p.add(new JLabel("Nominal (Rp)"));
        p.add(txtNominal);
        p.add(new JLabel(" "));
        p.add(btnKirim);

        btnKirim.addActionListener(e -> {
            String tujuan = txtTujuan.getText();
            String strNom = txtNominal.getText();
            if(tujuan.isEmpty() || strNom.isEmpty()) return;

            Nasabah penerima = BankDatabase.getNasabah(tujuan);
            String namaPenerima = (penerima != null) ? penerima.getNama() : "Bank Lain";

            if (penerima == null && !tujuan.equals("111")) {
                int c = JOptionPane.showConfirmDialog(this, "Rekening tidak ditemukan. Transfer ke Bank Lain?");
                if(c != JOptionPane.YES_OPTION) return;
            }

            try {
                double nominal = Double.parseDouble(strNom);
                Transaksi trx = new TrxTransfer(nominal, tujuan, namaPenerima);
                if(prosesTransaksi(trx)) {
                    if(penerima != null) penerima.kredit(nominal);
                    txtTujuan.setText(""); txtNominal.setText("");
                    cardLayout.show(mainPanel, "DASHBOARD");
                }
            } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Input Error"); }
        });
        return p;
    }

    // --- FORM PULSA ---
    private JPanel createPulsaForm() {
        JPanel p = new JPanel(new GridLayout(6, 1, 10, 10));
        JTextField txtHp = new JTextField();
        String[] opts = {"10000", "25000", "50000", "100000"};
        JComboBox<String> cmb = new JComboBox<>(opts);
        styleTextField(txtHp);

        JButton btn = new JButton("BELI PULSA");
        styleButton(btn, COLOR_PRIMARY);

        p.add(new JLabel("Nomor Handphone"));
        p.add(txtHp);
        p.add(new JLabel("Pilih Nominal"));
        p.add(cmb);
        p.add(new JLabel(" "));
        p.add(btn);

        btn.addActionListener(e -> {
            double nom = Double.parseDouble((String) cmb.getSelectedItem());
            Transaksi trx = new TrxPulsa(nom, txtHp.getText(), "Provider");
            if(prosesTransaksi(trx)) {
                txtHp.setText("");
                cardLayout.show(mainPanel, "DASHBOARD");
            }
        });
        return p;
    }

    // --- FORM LISTRIK ---
    private JPanel createListrikForm() {
        JPanel p = new JPanel(new GridLayout(6, 1, 10, 10));
        JTextField txtID = new JTextField();
        String[] opts = {"20000", "50000", "100000", "500000"};
        JComboBox<String> cmb = new JComboBox<>(opts);
        styleTextField(txtID);

        JButton btn = new JButton("BELI TOKEN");
        styleButton(btn, COLOR_ACCENT);
        btn.setForeground(Color.BLACK);

        p.add(new JLabel("ID Pelanggan / Meteran"));
        p.add(txtID);
        p.add(new JLabel("Nominal Token"));
        p.add(cmb);
        p.add(new JLabel(" "));
        p.add(btn);

        btn.addActionListener(e -> {
            double nom = Double.parseDouble((String) cmb.getSelectedItem());
            Transaksi trx = new TrxListrik(nom, txtID.getText());
            if(prosesTransaksi(trx)) {
                txtID.setText("");
                cardLayout.show(mainPanel, "DASHBOARD");
            }
        });
        return p;
    }

    // --- FORM MUTASI ---
    private JPanel createMutasiForm() {
        JPanel p = new JPanel(new BorderLayout());
        JTextArea area = new JTextArea(15, 40);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton btnRefresh = new JButton("Muat Ulang Data");
        styleButton(btnRefresh, Color.GRAY);

        btnRefresh.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            if(userLogin != null) {
                List<Transaksi> history = userLogin.getRiwayatTransaksi();
                for(Transaksi t : history) {
                    sb.append(t.cetakStruk()).append("\n------------------\n");
                }
            }
            area.setText(sb.toString());
        });

        p.add(new JScrollPane(area), BorderLayout.CENTER);
        p.add(btnRefresh, BorderLayout.SOUTH);
        return p;
    }

    // ==========================================
    // UTILITIES / STYLING
    // ==========================================
    private void styleTextField(JTextField txt) {
        txt.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txt.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200,200,200)),
                new EmptyBorder(5, 5, 5, 5)));
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JButton createBigButton(String title, String subtitle, String targetCard, Color color) {
        JButton btn = new JButton("<html><center><span style='font-size:16px'>"+title+"</span><br><span style='font-size:10px'>"+subtitle+"</span></center></html>");
        btn.setBackground(Color.WHITE);
        btn.setForeground(color);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBorder(BorderFactory.createLineBorder(color, 2));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (targetCard != null) {
            btn.addActionListener(e -> cardLayout.show(mainPanel, targetCard));
        }
        return btn;
    }

    private void updateDashboardInfo() {
        if(userLogin != null) {
            lblNamaDashboard.setText("Halo, " + userLogin.getNama());
            lblSaldoDashboard.setText(currencyFormat.format(userLogin.getSaldo()));
        }
    }

    private boolean prosesTransaksi(Transaksi trx) {
        JPasswordField pf = new JPasswordField();
        int ok = JOptionPane.showConfirmDialog(this, pf, "Masukkan PIN Konfirmasi", JOptionPane.OK_CANCEL_OPTION);
        if (ok == JOptionPane.OK_OPTION) {
            if (userLogin.cekPin(new String(pf.getPassword()))) {
                if (userLogin.debit(trx.getNominal())) {
                    userLogin.tambahRiwayat(trx);
                    updateDashboardInfo();
                    JOptionPane.showMessageDialog(this, trx.cetakStruk(), "Berhasil", JOptionPane.INFORMATION_MESSAGE);
                    return true;
                } else {
                    JOptionPane.showMessageDialog(this, "Saldo Tidak Cukup");
                }
            } else {
                JOptionPane.showMessageDialog(this, "PIN Salah");
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MBankingApp().setVisible(true));
    }
}