
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LingoSpace extends JFrame {

    // WARNA APLIKASI
    private final Color PURPLE = new Color(235, 228, 255);
    private final Color BG = new Color(249, 246, 255);
    private final Color DARK = new Color(55, 43, 78);
    private final Color ACCENT = new Color(145, 105, 190);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel pages = new JPanel(cardLayout);

    // DAFTAR BAHASA
    private final Map<String, String> languages = new LinkedHashMap<>();

    private JComboBox<String> sourceBox;
    private JComboBox<String> targetBox;

    private JTextArea inputArea;
    private JTextArea outputArea;

    private JLabel status;

    // PENYIMPANAN DATA
    private final Path folder = Paths.get(
            System.getProperty("user.home"), ".lingospace"
    );

    private final Path historyFile = folder.resolve("riwayat.txt");
    private final Path favoriteFile = folder.resolve("favorit.txt");

    // KONEKSI INTERNET
    private final HttpClient client = HttpClient.newHttpClient();

    public LingoSpace() {
        setTitle("LingoSpace - Penerjemah Multibahasa");
        setSize(1100, 750);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadLanguages();

        try {
            Files.createDirectories(folder);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this, "Gagal membuat folder penyimpanan."
            );
        }

        buildUI();
        setVisible(true);
    }

    // DAFTAR BAHASA YANG DIDUKUNG
    private void loadLanguages() {
        languages.put("Indonesia", "id");
        languages.put("Inggris", "en");
        languages.put("Jepang", "ja");
        languages.put("Korea", "ko");
        languages.put("Mandarin", "zh-CN");
        languages.put("Arab", "ar");
        languages.put("Prancis", "fr");
        languages.put("Jerman", "de");
        languages.put("Spanyol", "es");
        languages.put("Rusia", "ru");
        languages.put("Italia", "it");
        languages.put("Thailand", "th");
        languages.put("Vietnam", "vi");
        languages.put("Portugis", "pt");
        languages.put("Hindi", "hi");
        languages.put("Turki", "tr");
        languages.put("Belanda", "nl");
        languages.put("Melayu", "ms");
        languages.put("Filipina", "tl");
        languages.put("Ukraina", "uk");
        languages.put("Polandia", "pl");
        languages.put("Swedia", "sv");
        languages.put("Denmark", "da");
        languages.put("Finlandia", "fi");
        languages.put("Yunani", "el");
        languages.put("Ibrani", "he");
        languages.put("Ceko", "cs");
        languages.put("Hungaria", "hu");
        languages.put("Norwegia", "no");
        languages.put("Rumania", "ro");
        languages.put("Bulgaria", "bg");
        languages.put("Bengali", "bn");
        languages.put("Urdu", "ur");
        languages.put("Persia", "fa");
        languages.put("Tamil", "ta");
        languages.put("Swahili", "sw");
        languages.put("Afrikaans", "af");
    }

    // MEMBUAT TAMPILAN UTAMA
    private void buildUI() {
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(PURPLE);
        sidebar.setPreferredSize(new Dimension(180, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 15, 20, 15));

        JLabel logo = new JLabel("LingoSpace");
        logo.setFont(new Font("SansSerif", Font.BOLD, 23));
        logo.setForeground(DARK);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(40));

        addMenu(sidebar, "Beranda", "BERANDA");
        addMenu(sidebar, "Terjemahkan", "TERJEMAHKAN");
        addMenu(sidebar, "Riwayat", "RIWAYAT");
        addMenu(sidebar, "Favorit", "FAVORIT");
        addMenu(sidebar, "Panduan", "PANDUAN");

        add(sidebar, BorderLayout.WEST);

        pages.setBackground(BG);

        pages.add(homePage(), "BERANDA");
        pages.add(translatePage(), "TERJEMAHKAN");
        pages.add(filePage("Riwayat Terjemahan", historyFile), "RIWAYAT");
        pages.add(filePage("Favorit", favoriteFile), "FAVORIT");
        pages.add(guidePage(), "PANDUAN");

        add(pages, BorderLayout.CENTER);

        cardLayout.show(pages, "BERANDA");
    }

    // MENU SAMPING
    private void addMenu(JPanel panel, String name, String page) {
        JButton button = new JButton(name);

        button.setMaximumSize(new Dimension(160, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setForeground(DARK);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));

        button.addActionListener(e -> {
            if (page.equals("RIWAYAT")) {
                refreshFile(historyFile);
            }

            if (page.equals("FAVORIT")) {
                refreshFile(favoriteFile);
            }

            cardLayout.show(pages, page);
        });

        panel.add(button);
        panel.add(Box.createVerticalStrut(12));
    }

    // MEMBUAT HEADER HALAMAN
    private JPanel makePage(String title, String subtitle) {
        JPanel page = new JPanel(new BorderLayout(15, 15));

        page.setBackground(BG);
        page.setBorder(new EmptyBorder(35, 35, 30, 35));

        JPanel heading = new JPanel();
        heading.setBackground(BG);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        titleLabel.setForeground(DARK);

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subLabel.setForeground(Color.GRAY);

        heading.add(titleLabel);
        heading.add(Box.createVerticalStrut(8));
        heading.add(subLabel);

        page.add(heading, BorderLayout.NORTH);

        return page;
    }

    // HALAMAN BERANDA
    private JPanel homePage() {
        JPanel page = makePage(
                "Selamat Datang di LingoSpace",
                "Aplikasi penerjemah multibahasa."
        );

        JPanel center = new JPanel();
        center.setBackground(BG);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel(
                "Terjemahkan Bahasa dengan Mudah!"
        );

        welcome.setFont(new Font("SansSerif", Font.BOLD, 23));
        welcome.setForeground(ACCENT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
                "<html><center>Pilih bahasa asal dan tujuan.<br>" +
                        "Terjemahkan teks dan simpan hasilnya.</center></html>"
        );

        description.setFont(new Font("SansSerif", Font.PLAIN, 16));
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = new JButton("Mulai Terjemahkan");
        start.setAlignmentX(Component.CENTER_ALIGNMENT);

        start.addActionListener(e ->
                cardLayout.show(pages, "TERJEMAHKAN")
        );

        center.add(Box.createVerticalGlue());
        center.add(welcome);
        center.add(Box.createVerticalStrut(20));
        center.add(description);
        center.add(Box.createVerticalStrut(25));
        center.add(start);
        center.add(Box.createVerticalGlue());

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    // HALAMAN PENERJEMAH
    private JPanel translatePage() {
        JPanel page = makePage(
                "Penerjemah Multibahasa",
                "Pilih bahasa asal dan bahasa tujuan."
        );

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setBorder(new EmptyBorder(20, 20, 20, 20));
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JPanel choices = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        choices.setBackground(Color.WHITE);

        sourceBox = new JComboBox<>(
                languages.keySet().toArray(new String[0])
        );

        targetBox = new JComboBox<>(
                languages.keySet().toArray(new String[0])
        );

        sourceBox.setSelectedItem("Indonesia");
        targetBox.setSelectedItem("Inggris");

        JButton swap = new JButton("⇄ Tukar");

        swap.addActionListener(e -> {
            Object source = sourceBox.getSelectedItem();
            Object target = targetBox.getSelectedItem();

            sourceBox.setSelectedItem(target);
            targetBox.setSelectedItem(source);
        });

        choices.add(labeled("Bahasa asal", sourceBox));
        choices.add(swap);
        choices.add(labeled("Bahasa tujuan", targetBox));

        inputArea = new JTextArea(6, 30);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        inputArea.setFont(new Font("SansSerif", Font.PLAIN, 16));

        outputArea = new JTextArea(6, 30);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JButton translate = new JButton("Terjemahkan");
        translate.setBackground(ACCENT);
        translate.setForeground(Color.WHITE);

        translate.addActionListener(e -> translateText());

        JButton clear = new JButton("Hapus");

        clear.addActionListener(e -> {
            inputArea.setText("");
            outputArea.setText("");
            status.setText("Teks sudah dihapus.");
        });

        JButton favorite = new JButton("♡ Simpan Favorit");
        favorite.addActionListener(e -> saveFavorite());

        JButton copy = new JButton("Salin Hasil");

        copy.addActionListener(e -> {
            if (!outputArea.getText().isEmpty()) {
                Toolkit.getDefaultToolkit()
                        .getSystemClipboard()
                        .setContents(
                                new java.awt.datatransfer.StringSelection(
                                        outputArea.getText()
                                ), null
                        );

                status.setText("Hasil berhasil disalin.");
            }
        });

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );

        buttons.setBackground(Color.WHITE);

        buttons.add(translate);
        buttons.add(clear);
        buttons.add(favorite);
        buttons.add(copy);

        status = new JLabel(
                "Siap menerjemahkan. Membutuhkan internet."
        );

        status.setForeground(ACCENT);

        center.add(choices);
        center.add(Box.createVerticalStrut(20));

        center.add(new JLabel("Teks yang ingin diterjemahkan"));
        center.add(Box.createVerticalStrut(8));
        center.add(new JScrollPane(inputArea));

        center.add(Box.createVerticalStrut(12));
        center.add(buttons);

        center.add(Box.createVerticalStrut(15));
        center.add(new JLabel("HASIL TERJEMAHAN"));
        center.add(Box.createVerticalStrut(8));
        center.add(new JScrollPane(outputArea));

        center.add(Box.createVerticalStrut(12));
        center.add(status);

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    // LABEL BAHASA
    private JPanel labeled(String title, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout(5, 8));

        panel.setBackground(Color.WHITE);

        panel.add(new JLabel(title), BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);

        return panel;
    }

    // PROSES PENERJEMAHAN
    private void translateText() {
        String text = inputArea.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Masukkan teks terlebih dahulu."
            );
            return;
        }

        String source = (String) sourceBox.getSelectedItem();
        String target = (String) targetBox.getSelectedItem();

        if (source.equals(target)) {
            JOptionPane.showMessageDialog(
                    this, "Pilih dua bahasa yang berbeda."
            );
            return;
        }

        if (text.getBytes(StandardCharsets.UTF_8).length > 450) {
            JOptionPane.showMessageDialog(
                    this,
                    "Teks terlalu panjang untuk satu permintaan gratis. " +
                            "Silakan masukkan teks yang lebih pendek."
            );
            return;
        }

        String sourceCode = languages.get(source);
        String targetCode = languages.get(target);

        status.setText("Sedang menerjemahkan...");
        outputArea.setText("");

        new SwingWorker<String, Void>() {

            @Override
            protected String doInBackground() throws Exception {
                String url =
                        "https://api.mymemory.translated.net/get?q="
                                + URLEncoder.encode(
                                text, StandardCharsets.UTF_8
                        )
                                + "&langpair="
                                + URLEncoder.encode(
                                sourceCode + "|" + targetCode,
                                StandardCharsets.UTF_8
                        );

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .header("Accept", "application/json")
                        .GET()
                        .build();

                HttpResponse<String> response = client.send(
                        request,
                        HttpResponse.BodyHandlers.ofString(
                                StandardCharsets.UTF_8
                        )
                );

                if (response.statusCode() != 200) {
                    throw new Exception(
                            "Server penerjemah tidak merespons."
                    );
                }

                String json = response.body();

                Matcher responseStatus = Pattern.compile(
                        "\"responseStatus\"\\s*:\\s*(\\d+)"
                ).matcher(json);

                if (responseStatus.find()
                        && !responseStatus.group(1).equals("200")) {
                    throw new Exception(
                            "Layanan penerjemah menolak permintaan. " +
                                    "Coba lagi nanti."
                    );
                }

                Matcher matcher = Pattern.compile(
                        "\"translatedText\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\""
                ).matcher(json);

                if (!matcher.find()) {
                    throw new Exception(
                            "Hasil terjemahan tidak ditemukan."
                    );
                }

                return decodeJsonString(matcher.group(1));
            }

            @Override
            protected void done() {
                try {
                    String result = get();

                    outputArea.setText(result);
                    status.setText("Terjemahan berhasil.");

                    saveText(
                            historyFile,
                            "Bahasa: " + source + " ke " + target
                                    + "\nTeks: " + text
                                    + "\nHasil: " + result
                                    + "\n--------------------\n"
                    );

                } catch (Exception ex) {
                    status.setText("Terjemahan gagal.");

                    JOptionPane.showMessageDialog(
                            LingoSpace.this,
                            "Gagal menerjemahkan.\n"
                                    + ex.getMessage(),
                            "Informasi",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }

        }.execute();
    }

    // MEMBACA KARAKTER UNICODE DARI JSON
    private String decodeJsonString(String value) {
        StringBuilder result = new StringBuilder();

        int i = 0;

        while (i < value.length()) {
            char c = value.charAt(i);

            if (c == '\\' && i + 1 < value.length()) {
                char next = value.charAt(i + 1);

                if (next == 'u' && i + 5 < value.length()) {
                    try {
                        String hex = value.substring(i + 2, i + 6);

                        int unicode = Integer.parseInt(hex, 16);

                        result.append((char) unicode);

                        i += 6;
                        continue;

                    } catch (NumberFormatException ignored) {
                    }
                }

                switch (next) {
                    case 'n':
                        result.append('\n');
                        i += 2;
                        continue;

                    case 'r':
                        result.append('\r');
                        i += 2;
                        continue;

                    case 't':
                        result.append('\t');
                        i += 2;
                        continue;

                    case 'b':
                        result.append('\b');
                        i += 2;
                        continue;

                    case 'f':
                        result.append('\f');
                        i += 2;
                        continue;

                    case '"':
                    case '\\':
                    case '/':
                        result.append(next);
                        i += 2;
                        continue;

                    default:
                        break;
                }
            }

            result.append(c);
            i++;
        }

        return result.toString();
    }

    // MENYIMPAN DATA KE FILE
    private void saveText(Path file, String text) {
        try {
            Files.writeString(
                    file,
                    text,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this, "Gagal menyimpan data."
            );
        }
    }

    // MENYIMPAN FAVORIT
    private void saveFavorite() {
        if (inputArea.getText().trim().isEmpty()
                || outputArea.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Terjemahkan teks terlebih dahulu."
            );

            return;
        }

        String data =
                "Bahasa: " + sourceBox.getSelectedItem()
                        + " ke " + targetBox.getSelectedItem()
                        + "\nTeks: " + inputArea.getText()
                        + "\nHasil: " + outputArea.getText()
                        + "\n--------------------\n";

        saveText(favoriteFile, data);

        JOptionPane.showMessageDialog(
                this,
                "Berhasil disimpan ke Favorit!"
        );
    }

    // HALAMAN RIWAYAT DAN FAVORIT
    private JPanel filePage(String title, Path file) {
        JPanel page = makePage(
                title,
                "Data tersimpan di aplikasi."
        );

        JTextArea area = new JTextArea();

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JButton refresh = new JButton("Muat Ulang");

        refresh.addActionListener(e ->
                readFile(file, area)
        );

        JPanel bottom = new JPanel();
        bottom.setBackground(BG);
        bottom.add(refresh);

        page.add(new JScrollPane(area), BorderLayout.CENTER);
        page.add(bottom, BorderLayout.SOUTH);

        readFile(file, area);

        return page;
    }

    // MEMBACA RIWAYAT DAN FAVORIT
    private void readFile(Path file, JTextArea area) {
        try {
            if (Files.exists(file)) {
                area.setText(
                        Files.readString(
                                file, StandardCharsets.UTF_8
                        )
                );
            } else {
                area.setText("Belum ada data.");
            }

        } catch (Exception e) {
            area.setText("Gagal membaca data.");
        }
    }

    // MEMPERBARUI HALAMAN DATA
    private void refreshFile(Path file) {
        // Data dibaca ulang ketika halaman dibuka.
    }

    // HALAMAN PANDUAN
    private JPanel guidePage() {
        JPanel page = makePage(
                "Panduan Penggunaan",
                "Petunjuk menggunakan LingoSpace."
        );

        JTextArea guide = new JTextArea();

        guide.setEditable(false);
        guide.setLineWrap(true);
        guide.setWrapStyleWord(true);
        guide.setFont(new Font("SansSerif", Font.PLAIN, 15));

        guide.setText(
                "PANDUAN LINGOSPACE\n\n"
                        + "1. Buka menu Terjemahkan.\n"
                        + "2. Pilih bahasa asal.\n"
                        + "3. Pilih bahasa tujuan.\n"
                        + "4. Masukkan teks yang ingin diterjemahkan.\n"
                        + "5. Tekan tombol Terjemahkan.\n"
                        + "6. Hasil terjemahan muncul pada kotak hasil.\n\n"

                        + "FITUR APLIKASI\n\n"
                        + "Beranda: informasi aplikasi.\n"
                        + "Terjemahkan: menerjemahkan teks.\n"
                        + "Riwayat: menyimpan hasil terjemahan.\n"
                        + "Favorit: menyimpan terjemahan pilihan.\n"
                        + "Panduan: petunjuk penggunaan aplikasi.\n\n"

                        + "FITUR TAMBAHAN\n\n"
                        + "Tukar bahasa: menukar bahasa asal dan tujuan.\n"
                        + "Salin hasil: menyalin hasil terjemahan.\n"
                        + "Hapus: menghapus teks.\n\n"

                        + "TEKNOLOGI\n\n"
                        + "Java Swing dan MyMemory Translation API.\n"
                        + "Tidak memerlukan Google Cloud.\n"
                        + "Tidak memerlukan API Key.\n"
                        + "Membutuhkan koneksi internet.\n\n"

                        + "CATATAN\n\n"
                        + "Bahasa mengikuti dukungan layanan MyMemory.\n"
                        + "Layanan gratis memiliki batas penggunaan.\n"
                        + "Hasil terjemahan dapat berbeda kualitasnya."
        );

        page.add(new JScrollPane(guide), BorderLayout.CENTER);

        return page;
    }

    // PROGRAM UTAMA
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LingoSpace::new);
    }
}
