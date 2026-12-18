package cpusimulasyon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class Arayuz extends JFrame {

    ArrayList<Islem> islemler = new ArrayList<>();

    JTextField ad = new JTextField(5);
    JTextField varis = new JTextField(5);
    JTextField sure = new JTextField(5);
    JTextField quantum = new JTextField("2", 5);

    JComboBox<String> algoritma = new JComboBox<>(
        new String[]{"FCFS", "SJF", "Round Robin"}
    );

    DefaultTableModel model = new DefaultTableModel(
        new String[]{
            "İşlem", "Varış", "Çalışma",
            "Bekleme", "Bitiş", "Dönüş"
        }, 0
    ) {
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    JTable tablo = new JTable(model);

    JLabel sonuc = new JLabel("Henüz simülasyon yapılmadı.");

    public Arayuz() {

        setTitle("CPU Zamanlama Simülasyonu");
        setSize(950, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel ustPanel = new JPanel();

        JButton ekle = new JButton("İşlem Ekle");
        JButton calistir = new JButton("Simülasyonu Başlat");
        JButton temizle = new JButton("Temizle");

        ustPanel.add(new JLabel("İşlem Adı:"));
        ustPanel.add(ad);

        ustPanel.add(new JLabel("Varış:"));
        ustPanel.add(varis);

        ustPanel.add(new JLabel("Çalışma:"));
        ustPanel.add(sure);

        ustPanel.add(ekle);

        JPanel altPanel = new JPanel();

        altPanel.add(new JLabel("Algoritma:"));
        altPanel.add(algoritma);

        altPanel.add(new JLabel("Quantum:"));
        altPanel.add(quantum);

        altPanel.add(calistir);
        altPanel.add(temizle);

        JPanel kontrolPanel = new JPanel(
            new GridLayout(2, 1)
        );

        kontrolPanel.add(ustPanel);
        kontrolPanel.add(altPanel);

        add(kontrolPanel, BorderLayout.NORTH);
        add(new JScrollPane(tablo), BorderLayout.CENTER);
        add(sonuc, BorderLayout.SOUTH);

        tablo.setRowHeight(30);

        ekle.addActionListener(e -> islemEkle());
        calistir.addActionListener(e -> simulasyonBaslat());

        temizle.addActionListener(e -> {
            islemler.clear();
            model.setRowCount(0);
            sonuc.setText("Tüm işlemler temizlendi.");
        });
    }

    public void islemEkle() {

        try {

            String isim = ad.getText().trim();
            int v = Integer.parseInt(varis.getText());
            int s = Integer.parseInt(sure.getText());

            if (isim.isEmpty() || v < 0 || s <= 0) {
                throw new IllegalArgumentException();
            }

            islemler.add(new Islem(isim, v, s));

            Zamanlayıcı.sifirla(islemler);
            model.setRowCount(0);

            for (Islem i : islemler) {
                model.addRow(new Object[]{
                    i.ad, i.varisZamani,
                    i.calismaSuresi, "-", "-", "-"
                });
            }

            sonuc.setText("İşlem eklendi.");

            ad.setText("");
            varis.setText("");
            sure.setText("");

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this, "Lütfen geçerli bilgiler giriniz."
            );
        }
    }

    public void simulasyonBaslat() {

        if (islemler.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Önce işlem ekleyiniz."
            );

            return;
        }

        String secim = (String) algoritma.getSelectedItem();

        try {

            if (secim.equals("FCFS")) {

                Zamanlayıcı.fcfs(islemler);

            } else if (secim.equals("SJF")) {

                Zamanlayıcı.sjf(islemler);

            } else {

                int q = Integer.parseInt(quantum.getText());
                Zamanlayıcı.roundRobin(islemler, q);
            }

            model.setRowCount(0);

            double toplamBekleme = 0;
            double toplamDonus = 0;

            for (Islem i : islemler) {

                model.addRow(new Object[]{
                    i.ad,
                    i.varisZamani,
                    i.calismaSuresi,
                    i.beklemeSuresi,
                    i.bitisZamani,
                    i.donusSuresi
                });

                toplamBekleme += i.beklemeSuresi;
                toplamDonus += i.donusSuresi;
            }

            sonuc.setText(String.format(
                "Algoritma: %s | Ortalama Bekleme: %.2f"
                + " | Ortalama Dönüş: %.2f",
                secim,
                toplamBekleme / islemler.size(),
                toplamDonus / islemler.size()
            ));

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this, "Quantum pozitif bir sayı olmalıdır."
            );
        }
    }
}
  


    
