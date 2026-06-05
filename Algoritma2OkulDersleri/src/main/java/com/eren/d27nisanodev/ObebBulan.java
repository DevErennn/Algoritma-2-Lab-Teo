package com.eren.d27nisanodev;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ObebBulan extends JFrame {

    private JTextField txtSayi1;
    private JTextField txtSayi2;
    private JButton btnHesapla;

    public ObebBulan() {
        // Form ayarları
        setTitle("OBEB Hesaplayıcı");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Bileşenlerin oluşturulması
        txtSayi1 = new JTextField(10);
        txtSayi2 = new JTextField(10);
        btnHesapla = new JButton("OBEB Bul");

        // Form üzerine ekleme
        add(new JLabel("1. Sayı:"));
        add(txtSayi1);
        add(new JLabel("2. Sayı:"));
        add(txtSayi2);
        add(btnHesapla);

        // Buton tıklama olayı
        btnHesapla.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int s1 = Integer.parseInt(txtSayi1.getText());
                    int s2 = Integer.parseInt(txtSayi2.getText());
                    
                    int sonuc = obebBul(s1, s2);
                    
                    // Sonucu form başlığına yazdır
                    setTitle("Sonuç: " + sonuc);
                    
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Lütfen geçerli tam sayılar girin!");
                }
            }
        });
    }

    // Öklid Algoritması ile OBEB hesaplama
    private int obebBul(int a, int b) {
        while (b != 0) {
            int gecici = b;
            b = a % b;
            a = gecici;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) {
        // Uygulamayı başlat
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ObebBulan().setVisible(true);
            }
        });
    }
}
