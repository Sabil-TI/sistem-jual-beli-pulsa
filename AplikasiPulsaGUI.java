import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AplikasiPulsaGUI {
    public static void main(String[] args) {
        // 1. Membuat Bingkai Jendela (Frame)
        JFrame frame = new JFrame("Aplikasi Jual Pulsa");
        frame.setSize(400, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // 2. Komponen Input Nomor HP
        JLabel labelHP = new JLabel("Masukkan Nomor HP:");
        JTextField textHP = new JTextField(20);

        // 3. Komponen Pilihan Pulsa (Dropdown)
        JLabel labelNominal = new JLabel("Pilih Nominal:");
        String[] daftarPulsa = {"Pulsa 5.000 (Rp 7.000)", "Pulsa 10.000 (Rp 12.000)", "Pulsa 20.000 (Rp 22.000)"};
        JComboBox<String> comboPulsa = new JComboBox<>(daftarPulsa);

        // 4. Komponen Input Pembayaran
        JLabel labelBayar = new JLabel("Uang Bayar (Rp):");
        JTextField textBayar = new JTextField(20);

        // 5. Tombol Transaksi
        JButton tombolProses = new JButton("PROSES TRANSAKSI");
        tombolProses.setBackground(Color.GREEN);

        // 6. Area Struk (Hasil)
        JTextArea areaStruk = new JTextArea(10, 30);
        areaStruk.setEditable(false);

        // 7. Logika Tombol saat Diklik
        tombolProses.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nomor = textHP.getText();
                    int index = comboPulsa.getSelectedIndex();
                    int uang = Integer.parseInt(textBayar.getText());
                    
                    int harga = 0;
                    if (index == 0) harga = 7000;
                    else if (index == 1) harga = 12000;
                    else if (index == 2) harga = 22000;

                    if (uang < harga) {
                        JOptionPane.showMessageDialog(frame, "Uang Kurang!");
                    } else {
                        int kembalian = uang - harga;
                        String hasil = "=== STRUK BERHASIL ===\n" +
                                       "Nomor: " + nomor + "\n" +
                                       "Harga: Rp " + harga + "\n" +
                                       "Bayar: Rp " + uang + "\n" +
                                       "Kembalian: Rp " + kembalian + "\n" +
                                       "=====================";
                        areaStruk.setText(hasil);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Masukkan angka yang benar!");
                }
            }
        });

        // 8. Masukkan semua ke dalam Frame
        frame.add(labelHP);
        frame.add(textHP);
        frame.add(labelNominal);
        frame.add(comboPulsa);
        frame.add(labelBayar);
        frame.add(textBayar);
        frame.add(tombolProses);
        frame.add(new JScrollPane(areaStruk));

        // 9. Munculkan Jendela
        frame.setVisible(true);
    }
}
