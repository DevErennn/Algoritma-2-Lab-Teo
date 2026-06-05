package com.eren.d27nisanodev;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SosOyun extends JFrame implements ActionListener {
    
    private JButton[][] boardButtons = new JButton[3][3];
    private JRadioButton sRadio, oRadio;
    private ButtonGroup radioGroup;

    public SosOyun() {
        // 1. Pencere Ayarları
        setTitle("Basit SOS Oyunu");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 2. Üst Kontrol Paneli (S ve O seçimi)
        JPanel controlPanel = new JPanel();
        sRadio = new JRadioButton("S Seç");
        oRadio = new JRadioButton("O Seç");
        sRadio.setSelected(true); // Varsayılan olarak S seçili başlasın
        
        radioGroup = new ButtonGroup();
        radioGroup.add(sRadio);
        radioGroup.add(oRadio);
        
        controlPanel.add(new JLabel("Harf Seçiniz: "));
        controlPanel.add(sRadio);
        controlPanel.add(oRadio);
        
        add(controlPanel, BorderLayout.NORTH);

        // 3. Oyun Tahtası Paneli (3x3 Grid)
        JPanel boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3));
        
        Font font = new Font("Arial", Font.BOLD, 40);

        // Butonları oluşturup panale ekleme
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boardButtons[i][j] = new JButton("");
                boardButtons[i][j].setFont(font);
                boardButtons[i][j].setFocusPainted(false);
                boardButtons[i][j].addActionListener(this); // Tıklamaları dinle
                boardPanel.add(boardButtons[i][j]);
            }
        }
        
        add(boardPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    // Butonlara tıklandığında çalışacak kod
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton clickedButton = (JButton) e.getSource();
        
        // Sadece boş butonlara tıklanabilsin
        if (clickedButton.getText().equals("")) {
            // Hangi radyo buton seçiliyse o harfi yazdır
            if (sRadio.isSelected()) {
                clickedButton.setText("S");
            } else {
                clickedButton.setText("O");
            }
            // Tıklanan butonu devre dışı bırak ki değiştirilemesin
            clickedButton.setEnabled(false);
            
            // Her hamleden sonra SOS var mı kontrol et
            checkSOS();
        }
    }

    // SOS durumunu kontrol eden algoritma
    private void checkSOS() {
        boolean gameWon = false;

        // Yatay Kontrol
        for (int i = 0; i < 3; i++) {
            if (boardButtons[i][0].getText().equals("S") &&
                boardButtons[i][1].getText().equals("O") &&
                boardButtons[i][2].getText().equals("S")) {
                gameWon = true;
            }
        }

        // Dikey Kontrol
        for (int i = 0; i < 3; i++) {
            if (boardButtons[0][i].getText().equals("S") &&
                boardButtons[1][i].getText().equals("O") &&
                boardButtons[2][i].getText().equals("S")) {
                gameWon = true;
            }
        }

        // Çapraz Kontroller (Sol üstten sağ alta ve Sağ üstten sol alta)
        if (boardButtons[0][0].getText().equals("S") &&
            boardButtons[1][1].getText().equals("O") &&
            boardButtons[2][2].getText().equals("S")) {
            gameWon = true;
        }

        if (boardButtons[0][2].getText().equals("S") &&
            boardButtons[1][1].getText().equals("O") &&
            boardButtons[2][0].getText().equals("S")) {
            gameWon = true;
        }

        // Eğer SOS bulunduysa oyunu bitir
        if (gameWon) {
            JOptionPane.showMessageDialog(this, "Tebrikler! SOS Yaptınız!");
            resetBoard(); // Oyunu sıfırla
        } else if (isBoardFull()) {
            JOptionPane.showMessageDialog(this, "Oyun Berabere! Tahta Doldu.");
            resetBoard();
        }
    }

    // Tahtanın tamamen dolup dolmadığını kontrol eder
    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (boardButtons[i][j].getText().equals("")) {
                    return false; // Hala boş yer var
                }
            }
        }
        return true; // Hiç boş yer kalmamış
    }

    // Oyunu yeni baştan başlatmak için tahtayı temizler
    private void resetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                boardButtons[i][j].setText("");
                boardButtons[i][j].setEnabled(true);
            }
        }
        sRadio.setSelected(true);
    }

    // Programın başlangıç noktası
    public static void main(String[] args) {
        // Arayüz işlemlerini güvenli iş parçacığında çalıştır
        SwingUtilities.invokeLater(() -> new SosOyun());
    }
}