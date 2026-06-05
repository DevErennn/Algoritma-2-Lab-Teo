
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.File;


public class Arayuz extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Arayuz.class.getName());

    
    public Arayuz() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtOgrenciNo = new javax.swing.JTextField();
        txtAdSoyad = new javax.swing.JTextField();
        txtDersAdi = new javax.swing.JTextField();
        btnEkle = new javax.swing.JButton();
        btnSil = new javax.swing.JButton();
        btnAra = new javax.swing.JButton();
        btnDersEkle = new javax.swing.JButton();
        btnDersListele = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKonsol = new javax.swing.JTextArea();
        btnOgrenciListele = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Ogrenci no:");

        jLabel2.setText("Ad soyad:");

        jLabel3.setText("Ders Adi:");

        btnEkle.setText("Öğrenci Ekle");
        btnEkle.addActionListener(this::btnEkleActionPerformed);

        btnSil.setText("Öğrenci Sil");
        btnSil.addActionListener(this::btnSilActionPerformed);

        btnAra.setText("Öğrenci Ara");
        btnAra.addActionListener(this::btnAraActionPerformed);

        btnDersEkle.setText("Ders Ekle");
        btnDersEkle.addActionListener(this::btnDersEkleActionPerformed);

        btnDersListele.setText("Dersleri Listele");
        btnDersListele.addActionListener(this::btnDersListeleActionPerformed);

        txtKonsol.setColumns(20);
        txtKonsol.setRows(5);
        jScrollPane1.setViewportView(txtKonsol);

        btnOgrenciListele.setText("Ogrencileri Listele");
        btnOgrenciListele.addActionListener(this::btnOgrenciListeleActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnEkle)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(12, 12, 12)
                                .addComponent(btnAra))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnDersEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnDersListele)
                                .addGap(12, 12, 12)
                                .addComponent(btnOgrenciListele, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(91, 91, 91))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtOgrenciNo, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(117, 117, 117)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(107, 107, 107)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(93, 93, 93)
                                .addComponent(txtAdSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtDersAdi, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(96, 96, 96))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOgrenciNo, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAdSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDersAdi, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEkle)
                            .addComponent(btnSil)
                            .addComponent(btnAra))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnDersEkle)
                            .addComponent(btnDersListele)
                            .addComponent(btnOgrenciListele))
                        .addGap(192, 192, 192))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEkleActionPerformed
        try {
            java.io.RandomAccessFile raf = new java.io.RandomAccessFile("ogrenciler.dat", "rw");
            raf.seek(raf.length()); // raf sonu
    
    // n alt satira gecme
            String satir = txtOgrenciNo.getText() + "-" + txtAdSoyad.getText() + "\n";
            raf.writeBytes(satir); 
    
            raf.close();
            txtKonsol.setText("Öğrenci eklendi.");
        } catch (IOException e) {
            txtKonsol.setText("Hata oluştu.");
        }
    }//GEN-LAST:event_btnEkleActionPerformed

    private void btnDersEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDersEkleActionPerformed
        
        if (txtOgrenciNo.getText().isEmpty() || txtDersAdi.getText().isEmpty()) {
            txtKonsol.setText("Hata: Lütfen Öğrenci No ve Ders Adı kısımlarını doldurun!");
            return; 
        }
        
        try {
            RandomAccessFile raf = new RandomAccessFile("dersler.dat", "rw");
            raf.seek(raf.length());
    
    // - yle yazma
         
            
            String satir = txtOgrenciNo.getText() + "-" + txtDersAdi.getText() + "\n";
            raf.writeBytes(satir); 
    
            raf.close();
            txtKonsol.setText("Ders başarıyla eklendi.");
        } catch (Exception e) {
            txtKonsol.setText("Ders eklenirken hata oluştu.");
        }
    }//GEN-LAST:event_btnDersEkleActionPerformed

    private void btnAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAraActionPerformed
        
        try {
            RandomAccessFile raf = new RandomAccessFile("ogrenciler.dat", "r"); // r yaptım sadece okusun w gerek yok
            String arananNo = txtOgrenciNo.getText();
            String okunanSatir;
            boolean bulundu = false;

    // satir bitene kadar
            while ((okunanSatir = raf.readLine()) != null) {
                String[] parcalar = okunanSatir.split("-"); // Tireden ikiye böl
        
                if (parcalar[0].equals(arananNo)) { 
                    txtKonsol.setText("Öğrenci Bulundu: " + parcalar[1]);
                    bulundu = true;
                    break; 
                }
            }
    
            if (!bulundu) {
                txtKonsol.setText("Böyle bir öğrenci bulunamadı.");
            }
            raf.close();
        } catch (Exception e) {
            txtKonsol.setText("Arama sırasında hata oluştu.");
        }
    }//GEN-LAST:event_btnAraActionPerformed

    private void btnDersListeleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDersListeleActionPerformed
        try {
            RandomAccessFile raf = new RandomAccessFile("dersler.dat", "r");
            String arananNo = txtOgrenciNo.getText();
            String okunanSatir;
    
            txtKonsol.setText("--- ÖĞRENCİNİN DERSLERİ ---\n"); 

            while ((okunanSatir = raf.readLine()) != null) {
                String[] parcalar = okunanSatir.split("-");
        
                if (parcalar[0].equals(arananNo)) { 
                    txtKonsol.append(parcalar[1] + "\n"); // alt alta ekle
                }
            }
            raf.close();
        } catch (Exception e) {
            txtKonsol.setText("Dersler listelenirken hata oluştu.");
        }
    }//GEN-LAST:event_btnDersListeleActionPerformed

    private void btnSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSilActionPerformed
        try {
            File eskiDosya = new File("ogrenciler.dat");
            File yeniDosya = new File("gecici.dat");
    
            RandomAccessFile okuyucu = new RandomAccessFile(eskiDosya, "r");
            RandomAccessFile yazici = new RandomAccessFile(yeniDosya, "rw");
    
            String silinecekNo = txtOgrenciNo.getText();
            String okunanSatir;
            boolean bulundu = false;

            while ((okunanSatir = okuyucu.readLine()) != null) {
                String[] parcalar = okunanSatir.split("-");
        
        
                if (!parcalar[0].equals(silinecekNo)) {
                    yazici.writeBytes(okunanSatir + "\n");
                } else {
                    bulundu = true; 
                }
            }
    
            okuyucu.close();
            yazici.close();
    
    //eski yeni dosya
            eskiDosya.delete();
            yeniDosya.renameTo(eskiDosya);
    
            if(bulundu) {
                txtKonsol.setText("Öğrenci başarıyla silindi.");
            } else {
                txtKonsol.setText("Silinecek öğrenci bulunamadı.");
            }
    
        } catch (Exception e) {
            txtKonsol.setText("Silme işlemi sırasında hata oluştu.");
        }
    }//GEN-LAST:event_btnSilActionPerformed

    private void btnOgrenciListeleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOgrenciListeleActionPerformed
        try {
    java.io.RandomAccessFile raf = new java.io.RandomAccessFile("ogrenciler.dat", "rw");
    String okunanSatir;
    boolean kayitVarMi = false; 
    
    String listeMetni = "--- TÜM ÖĞRENCİLER ---\n";

    while ((okunanSatir = raf.readLine()) != null) {
        
        // Boş satırları atlama
        if (okunanSatir.trim().isEmpty()) {
            continue; // bu satiri gec
        }

        String[] parcalar = okunanSatir.split("-");
        
        
        if (parcalar.length == 2) { 
            listeMetni = listeMetni + "No: " + parcalar[0] + "  |  Adı: " + parcalar[1] + "\n";
            kayitVarMi = true; 
        }
    }
    
    if (!kayitVarMi) {
        listeMetni = listeMetni + "Sistemde henüz kayıtlı öğrenci bulunmuyor.\n";
    }
    
    txtKonsol.setText(listeMetni);
    raf.close();
    
} catch (Exception e) {
    txtKonsol.setText("Hata detayı: " + e.toString());
}
    }//GEN-LAST:event_btnOgrenciListeleActionPerformed

    
    public static void main(String args[]) {
       
        
        java.awt.EventQueue.invokeLater(() -> new Arayuz().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAra;
    private javax.swing.JButton btnDersEkle;
    private javax.swing.JButton btnDersListele;
    private javax.swing.JButton btnEkle;
    private javax.swing.JButton btnOgrenciListele;
    private javax.swing.JButton btnSil;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAdSoyad;
    private javax.swing.JTextField txtDersAdi;
    private javax.swing.JTextArea txtKonsol;
    private javax.swing.JTextField txtOgrenciNo;
    // End of variables declaration//GEN-END:variables
}
