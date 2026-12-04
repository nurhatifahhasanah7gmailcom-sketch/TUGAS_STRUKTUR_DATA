import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class LingoSpace extends JFrame {

    // WARNA APLIKASI
    private final Color PURPLE = new Color(235, 228, 255);
    private final Color BG = new Color(249, 246, 255);
    private final Color DARK = new Color(55, 43, 78);
    private final Color ACCENT = new Color(145, 105, 190);

    // HASHMAP KAMUS
    private HashMap<String, String> englishToIndonesian =
            new HashMap<>();

    private HashMap<String, String> indonesianToEnglish =
            new HashMap<>();

    // CARD LAYOUT
    private CardLayout cardLayout = new CardLayout();
    private JPanel pages = new JPanel(cardLayout);

    // KOMPONEN GUI
    private JComboBox<String> sourceBox;
    private JComboBox<String> targetBox;

    private JTextArea inputArea;
    private JTextArea outputArea;

    private JLabel statusLabel;

    // PENYIMPANAN
    private final Path folder = Paths.get(
            System.getProperty("user.home"), ".lingospace"
    );

    private final Path historyFile = folder.resolve("riwayat.txt");
    private final Path favoriteFile = folder.resolve("favorit.txt");

    public LingoSpace() {

        setTitle("LingoSpace - Kamus Mini");
        setSize(1100, 750);
        setMinimumSize(new Dimension(850, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadDictionary();

        try {
            Files.createDirectories(folder);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this, "Folder penyimpanan gagal dibuat."
            );
        }

        buildInterface();

        setVisible(true);
    }

    // =====================================
    // 1. DATA KAMUS MENGGUNAKAN HASHMAP
    // =====================================

    private void loadDictionary() {

        englishToIndonesian.put("hello", "halo");
        englishToIndonesian.put("goodbye", "selamat tinggal");
        englishToIndonesian.put("good morning", "selamat pagi");
        englishToIndonesian.put("good afternoon", "selamat siang");
        englishToIndonesian.put("good evening", "selamat sore");
        englishToIndonesian.put("good night", "selamat malam");
        englishToIndonesian.put("thank you", "terima kasih");
        englishToIndonesian.put("sorry", "maaf");
        englishToIndonesian.put("please", "tolong");
        englishToIndonesian.put("welcome", "selamat datang");

        englishToIndonesian.put("beautiful", "cantik");
        englishToIndonesian.put("handsome", "tampan");
        englishToIndonesian.put("happy", "bahagia");
        englishToIndonesian.put("sad", "sedih");
        englishToIndonesian.put("angry", "marah");
        englishToIndonesian.put("afraid", "takut");
        englishToIndonesian.put("brave", "berani");
        englishToIndonesian.put("smart", "pintar");
        englishToIndonesian.put("lazy", "malas");
        englishToIndonesian.put("kind", "baik hati");

        englishToIndonesian.put("book", "buku");
        englishToIndonesian.put("pen", "pulpen");
        englishToIndonesian.put("pencil", "pensil");
        englishToIndonesian.put("table", "meja");
        englishToIndonesian.put("chair", "kursi");
        englishToIndonesian.put("door", "pintu");
        englishToIndonesian.put("window", "jendela");
        englishToIndonesian.put("bag", "tas");
        englishToIndonesian.put("school", "sekolah");
        englishToIndonesian.put("university", "universitas");

        englishToIndonesian.put("house", "rumah");
        englishToIndonesian.put("room", "kamar");
        englishToIndonesian.put("kitchen", "dapur");
        englishToIndonesian.put("bathroom", "kamar mandi");
        englishToIndonesian.put("bed", "tempat tidur");
        englishToIndonesian.put("roof", "atap");
        englishToIndonesian.put("wall", "dinding");
        englishToIndonesian.put("floor", "lantai");
        englishToIndonesian.put("garden", "taman");
        englishToIndonesian.put("key", "kunci");

        englishToIndonesian.put("water", "air");
        englishToIndonesian.put("food", "makanan");
        englishToIndonesian.put("rice", "nasi");
        englishToIndonesian.put("bread", "roti");
        englishToIndonesian.put("milk", "susu");
        englishToIndonesian.put("coffee", "kopi");
        englishToIndonesian.put("tea", "teh");
        englishToIndonesian.put("sugar", "gula");
        englishToIndonesian.put("salt", "garam");
        englishToIndonesian.put("fruit", "buah");

        englishToIndonesian.put("apple", "apel");
        englishToIndonesian.put("banana", "pisang");
        englishToIndonesian.put("orange", "jeruk");
        englishToIndonesian.put("mango", "mangga");
        englishToIndonesian.put("chicken", "ayam");
        englishToIndonesian.put("fish", "ikan");
        englishToIndonesian.put("meat", "daging");
        englishToIndonesian.put("egg", "telur");
        englishToIndonesian.put("vegetable", "sayuran");
        englishToIndonesian.put("breakfast", "sarapan");

        englishToIndonesian.put("mother", "ibu");
        englishToIndonesian.put("father", "ayah");
        englishToIndonesian.put("sister", "saudara perempuan");
        englishToIndonesian.put("brother", "saudara laki-laki");
        englishToIndonesian.put("family", "keluarga");
        englishToIndonesian.put("friend", "teman");
        englishToIndonesian.put("teacher", "guru");
        englishToIndonesian.put("student", "mahasiswa");
        englishToIndonesian.put("doctor", "dokter");
        englishToIndonesian.put("neighbor", "tetangga");

        englishToIndonesian.put("love", "cinta");
        englishToIndonesian.put("life", "kehidupan");
        englishToIndonesian.put("dream", "mimpi");
        englishToIndonesian.put("hope", "harapan");
        englishToIndonesian.put("success", "kesuksesan");
        englishToIndonesian.put("knowledge", "pengetahuan");
        englishToIndonesian.put("experience", "pengalaman");
        englishToIndonesian.put("time", "waktu");
        englishToIndonesian.put("money", "uang");
        englishToIndonesian.put("work", "pekerjaan");

        englishToIndonesian.put("run", "berlari");
        englishToIndonesian.put("walk", "berjalan");
        englishToIndonesian.put("eat", "makan");
        englishToIndonesian.put("drink", "minum");
        englishToIndonesian.put("sleep", "tidur");
        englishToIndonesian.put("read", "membaca");
        englishToIndonesian.put("write", "menulis");
        englishToIndonesian.put("speak", "berbicara");
        englishToIndonesian.put("listen", "mendengarkan");
        englishToIndonesian.put("study", "belajar");

        englishToIndonesian.put("play", "bermain");
        englishToIndonesian.put("sing", "bernyanyi");
        englishToIndonesian.put("dance", "menari");
        englishToIndonesian.put("cook", "memasak");
        englishToIndonesian.put("clean", "membersihkan");
        englishToIndonesian.put("buy", "membeli");
        englishToIndonesian.put("sell", "menjual");
        englishToIndonesian.put("open", "membuka");
        englishToIndonesian.put("close", "menutup");
        englishToIndonesian.put("help", "membantu");

        englishToIndonesian.put("big", "besar");
        englishToIndonesian.put("small", "kecil");
        englishToIndonesian.put("long", "panjang");
        englishToIndonesian.put("short", "pendek");
        englishToIndonesian.put("hot", "panas");
        englishToIndonesian.put("cold", "dingin");
        englishToIndonesian.put("fast", "cepat");
        englishToIndonesian.put("slow", "lambat");
        englishToIndonesian.put("new", "baru");
        englishToIndonesian.put("old", "tua");

        englishToIndonesian.put("morning", "pagi");
        englishToIndonesian.put("afternoon", "siang");
        englishToIndonesian.put("evening", "sore");
        englishToIndonesian.put("today", "hari ini");
        englishToIndonesian.put("tomorrow", "besok");
        englishToIndonesian.put("yesterday", "kemarin");
        englishToIndonesian.put("week", "minggu");
        englishToIndonesian.put("month", "bulan");
        englishToIndonesian.put("year", "tahun");
        englishToIndonesian.put("day", "hari");

        // MEMBUAT HASHMAP INDONESIA KE INGGRIS
        for (Map.Entry<String, String> entry :
                englishToIndonesian.entrySet()) {

            indonesianToEnglish.put(
                    entry.getValue(),
                    entry.getKey()
            );
        }
    }

    // =====================================
    // 2. TAMPILAN UTAMA APLIKASI
    // =====================================

    private void buildInterface() {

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
        addMenu(sidebar, "Daftar Kosakata", "DAFTAR");
        addMenu(sidebar, "Riwayat", "RIWAYAT");
        addMenu(sidebar, "Favorit", "FAVORIT");
        addMenu(sidebar, "Panduan", "PANDUAN");

        add(sidebar, BorderLayout.WEST);

        pages.setBackground(BG);

        pages.add(homePage(), "BERANDA");
        pages.add(translatePage(), "TERJEMAHKAN");
        pages.add(wordListPage(), "DAFTAR");
        pages.add(filePage("Riwayat Terjemahan", historyFile), "RIWAYAT");
        pages.add(filePage("Favorit", favoriteFile), "FAVORIT");
        pages.add(guidePage(), "PANDUAN");

        add(pages, BorderLayout.CENTER);

        cardLayout.show(pages, "BERANDA");
    }

    // =====================================
    // 3. MENU SAMPING
    // =====================================

    private void addMenu(
            JPanel panel,
            String name,
            String page
    ) {

        JButton button = new JButton(name);

        button.setMaximumSize(new Dimension(160, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(Color.WHITE);
        button.setForeground(DARK);
        button.setFocusPainted(false);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));

        button.addActionListener(e -> {
            cardLayout.show(pages, page);
        });

        panel.add(button);
        panel.add(Box.createVerticalStrut(12));
    }

    // =====================================
    // 4. HEADER HALAMAN
    // =====================================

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

    // =====================================
    // 5. HALAMAN BERANDA
    // =====================================

    private JPanel homePage() {

        JPanel page = makePage(
                "Selamat Datang di LingoSpace",
                "Kamus Mini Inggris - Indonesia."
        );

        JPanel center = new JPanel();

        center.setBackground(BG);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel welcome = new JLabel(
                "Temukan Arti Kata dengan Mudah!"
        );

        welcome.setFont(new Font("SansSerif", Font.BOLD, 23));
        welcome.setForeground(ACCENT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel info = new JLabel(
                "Tersedia " + englishToIndonesian.size()
                        + " kosakata Inggris dan Indonesia."
        );

        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton start = new JButton("Mulai Mencari Kata");

        start.setAlignmentX(Component.CENTER_ALIGNMENT);

        start.addActionListener(e ->
                cardLayout.show(pages, "TERJEMAHKAN")
        );

        center.add(Box.createVerticalGlue());
        center.add(welcome);
        center.add(Box.createVerticalStrut(20));
        center.add(info);
        center.add(Box.createVerticalStrut(25));
        center.add(start);
        center.add(Box.createVerticalGlue());

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    // =====================================
    // 6. HALAMAN TERJEMAHKAN
    // =====================================

    private JPanel translatePage() {

        JPanel page = makePage(
                "Penerjemah Inggris - Indonesia",
                "Cari arti kata menggunakan kamus."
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
                new String[]{"Inggris", "Indonesia"}
        );

        targetBox = new JComboBox<>(
                new String[]{"Indonesia", "Inggris"}
        );

        sourceBox.setSelectedItem("Inggris");
        targetBox.setSelectedItem("Indonesia");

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

            statusLabel.setText("Teks sudah dihapus.");
        });

        JButton favorite = new JButton("♡ Simpan Favorit");

        favorite.addActionListener(e -> saveFavorite());

        JButton copy = new JButton("Salin Hasil");

        copy.addActionListener(e -> {

            if (!outputArea.getText().isEmpty()) {

                Toolkit.getDefaultToolkit()
                        .getSystemClipboard()
                        .setContents(
                                new StringSelection(
                                        outputArea.getText()
                                ),
                                null
                        );

                statusLabel.setText("Hasil berhasil disalin.");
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

        statusLabel = new JLabel(
                "Siap mencari kata."
        );

        statusLabel.setForeground(ACCENT);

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
        center.add(statusLabel);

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

    // =====================================
    // 7. PROSES PENCARIAN HASHMAP
    // =====================================

    private void translateText() {

        String word = inputArea.getText()
                .trim()
                .toLowerCase();

        if (word.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan kata terlebih dahulu!"
            );

            return;
        }

        String source = (String) sourceBox.getSelectedItem();
        String target = (String) targetBox.getSelectedItem();

        if (source.equals(target)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Bahasa asal dan tujuan tidak boleh sama."
            );

            return;
        }

        try {

            String result;

            if (source.equals("Inggris")) {

                result = englishToIndonesian.get(word);

            } else {

                result = indonesianToEnglish.get(word);
            }

            // EXCEPTION JIKA KATA TIDAK DITEMUKAN
            if (result == null) {

                throw new Exception(
                        "Kata tidak ada di kamus!"
                );
            }

            outputArea.setText(
                    "Kata ditemukan!\n\n"
                            + word
                            + " = "
                            + result
            );

            statusLabel.setText("Pencarian berhasil.");

            saveHistory(
                    source + " ke " + target
                            + "\nKata: " + word
                            + "\nArti: " + result
                            + "\n-------------------------\n"
            );

        } catch (Exception e) {

            outputArea.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Kata Tidak Ditemukan",
                    JOptionPane.WARNING_MESSAGE
            );

            statusLabel.setText("Kata tidak ditemukan.");
        }
    }

    // =====================================
    // 8. MENYIMPAN RIWAYAT
    // =====================================

    private void saveHistory(String data) {

        saveFile(historyFile, data);
    }

    // =====================================
    // 9. MENYIMPAN FAVORIT
    // =====================================

    private void saveFavorite() {

        if (inputArea.getText().trim().isEmpty()
                || outputArea.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cari kata terlebih dahulu."
            );

            return;
        }

        String data =
                "Bahasa: " + sourceBox.getSelectedItem()
                        + " ke " + targetBox.getSelectedItem()
                        + "\nKata: " + inputArea.getText()
                        + "\nHasil: " + outputArea.getText()
                        + "\n-------------------------\n";

        saveFile(favoriteFile, data);

        JOptionPane.showMessageDialog(
                this,
                "Berhasil disimpan ke Favorit!"
        );
    }

    // PENYIMPANAN FILE
    private void saveFile(Path file, String data) {

        try {

            Files.writeString(
                    file,
                    data,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan data."
            );
        }
    }

    // =====================================
    // 10. HALAMAN RIWAYAT DAN FAVORIT
    // =====================================

    private JPanel filePage(String title, Path file) {

        JPanel page = makePage(
                title,
                "Data yang tersimpan di aplikasi."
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

    private void readFile(Path file, JTextArea area) {

        try {

            if (Files.exists(file)) {

                area.setText(
                        Files.readString(
                                file,
                                StandardCharsets.UTF_8
                        )
                );

            } else {

                area.setText("Belum ada data.");
            }

        } catch (Exception e) {

            area.setText("Gagal membaca data.");
        }
    }

    // =====================================
    // 11. DAFTAR KOSAKATA
    // =====================================

    private JPanel wordListPage() {

        JPanel page = makePage(
                "Daftar Kosakata",
                "Kumpulan kosakata Inggris dan Indonesia."
        );

        JTextArea area = new JTextArea();

        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 15));

        area.setText("DAFTAR KOSAKATA\n\n");

        int number = 1;

        for (Map.Entry<String, String> entry :
                englishToIndonesian.entrySet()) {

            area.append(
                    number + ". "
                            + entry.getKey()
                            + " = "
                            + entry.getValue()
                            + "\n"
            );

            number++;
        }

        page.add(new JScrollPane(area), BorderLayout.CENTER);

        return page;
    }

    // =====================================
    // 12. PANDUAN PENGGUNAAN
    // =====================================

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
                        + "4. Masukkan kata yang ingin dicari.\n"
                        + "5. Tekan tombol Terjemahkan.\n"
                        + "6. Hasil akan muncul pada kotak hasil.\n\n"

                        + "PENJELASAN FITUR\n\n"

                        + "Beranda: menampilkan informasi aplikasi.\n"
                        + "Terjemahkan: mencari arti kata.\n"
                        + "Daftar Kosakata: menampilkan seluruh data kamus.\n"
                        + "Riwayat: menampilkan kata yang pernah dicari.\n"
                        + "Favorit: menyimpan kata pilihan pengguna.\n"
                        + "Panduan: menjelaskan penggunaan aplikasi.\n\n"

                        + "TEKNOLOGI\n\n"

                        + "Java: bahasa pemrograman.\n"
                        + "Java Swing: membuat tampilan GUI.\n"
                        + "HashMap: menyimpan pasangan kata dan arti.\n"
                        + "Exception Handling: menangani kata yang tidak ditemukan.\n\n"

                        + "CARA KERJA HASHMAP\n\n"

                        + "Program menggunakan method put() untuk menyimpan data.\n"
                        + "Program menggunakan get() untuk mencari arti kata.\n"
                        + "Jika get() menghasilkan null, program menampilkan peringatan.\n\n"

                        + "CATATAN\n\n"

                        + "Aplikasi dapat digunakan secara offline.\n"
                        + "Tidak membutuhkan API Key.\n"
                        + "Tidak memiliki limit pencarian harian.\n"
                        + "Kosakata mengikuti data yang tersedia."
        );

        page.add(new JScrollPane(guide), BorderLayout.CENTER);

        return page;
    }

    // =====================================
    // 13. PROGRAM UTAMA
    // =====================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new LingoSpace();

        });
    }
}