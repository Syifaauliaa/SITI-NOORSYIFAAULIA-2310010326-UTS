package view;

import java.io.*;
import java.util.*;
import javax.swing.*;


public class ResepGUI extends javax.swing.JFrame {

private DefaultListModel<String> modelList = new DefaultListModel<>();
private java.util.List<Resep> daftarResep = new ArrayList<>();

class Resep {
    String judul, kategori, bahan, langkah;
    Resep(String j, String k, String b, String l) {
        judul = j; kategori = k; bahan = b; langkah = l;
    }
}


    
    public ResepGUI() {
        initComponents();
        jList1.setModel(modelList);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblAplikasi = new javax.swing.JLabel();
        scrollList = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        lblDaftar = new javax.swing.JLabel();
        lblPencarian = new javax.swing.JLabel();
        txtPencarian = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        lblKategori = new javax.swing.JLabel();
        lblBahan = new javax.swing.JLabel();
        lblLangkah = new javax.swing.JLabel();
        txtJudul = new javax.swing.JTextField();
        comboKategori = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtBahan = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtLangkah = new javax.swing.JTextArea();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersihkan = new javax.swing.JButton();
        btnImport = new javax.swing.JButton();
        btnExportTXT = new javax.swing.JButton();
        btnExportJSON = new javax.swing.JButton();
        btnExportPDF = new javax.swing.JButton();
        lblForm = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));

        lblAplikasi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblAplikasi.setText("APLIKASI RESEP MASAKAN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(195, 195, 195)
                .addComponent(lblAplikasi)
                .addContainerGap(249, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAplikasi)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        scrollList.setViewportView(jList1);

        lblDaftar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDaftar.setText("Daftar Resep:");

        lblPencarian.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPencarian.setText("Pencarian:");

        txtPencarian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPencarianActionPerformed(evt);
            }
        });

        btnCari.setBackground(new java.awt.Color(0, 153, 153));
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblJudul.setText("Judul:");

        lblKategori.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblKategori.setText("Kategori:");

        lblBahan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBahan.setText("Bahan:");

        lblLangkah.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLangkah.setText("Langkah:");

        comboKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Makanan 🍛", "Minuman 🥤", "Kue 🎂", "Dessert 🍨", "Cemilan 🍟", "Sup 🍲", "Sarapan 🍳", "Lainnya ⭐", " " }));

        txtBahan.setColumns(20);
        txtBahan.setRows(5);
        jScrollPane1.setViewportView(txtBahan);

        txtLangkah.setColumns(20);
        txtLangkah.setRows(5);
        jScrollPane2.setViewportView(txtLangkah);

        btnTambah.setBackground(new java.awt.Color(0, 153, 153));
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUbah.setBackground(new java.awt.Color(0, 153, 153));
        btnUbah.setForeground(new java.awt.Color(255, 255, 255));
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setBackground(new java.awt.Color(0, 153, 153));
        btnHapus.setForeground(new java.awt.Color(255, 255, 255));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersihkan.setBackground(new java.awt.Color(0, 153, 153));
        btnBersihkan.setForeground(new java.awt.Color(255, 255, 255));
        btnBersihkan.setText("Bersihkan");
        btnBersihkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihkanActionPerformed(evt);
            }
        });

        btnImport.setBackground(new java.awt.Color(0, 153, 153));
        btnImport.setForeground(new java.awt.Color(255, 255, 255));
        btnImport.setText("Import TXT");
        btnImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportActionPerformed(evt);
            }
        });

        btnExportTXT.setBackground(new java.awt.Color(0, 153, 153));
        btnExportTXT.setForeground(new java.awt.Color(255, 255, 255));
        btnExportTXT.setText("Export TXT");
        btnExportTXT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportTXTActionPerformed(evt);
            }
        });

        btnExportJSON.setBackground(new java.awt.Color(0, 153, 153));
        btnExportJSON.setForeground(new java.awt.Color(255, 255, 255));
        btnExportJSON.setText("Export JSON");
        btnExportJSON.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportJSONActionPerformed(evt);
            }
        });

        btnExportPDF.setBackground(new java.awt.Color(0, 153, 153));
        btnExportPDF.setForeground(new java.awt.Color(255, 255, 255));
        btnExportPDF.setText("Export PDF");
        btnExportPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportPDFActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGap(66, 66, 66)
                            .addComponent(jScrollPane1))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(lblJudul)
                            .addGap(34, 34, 34)
                            .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblKategori)
                                .addComponent(lblBahan))
                            .addGap(18, 18, 18)
                            .addComponent(comboKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(lblLangkah)
                            .addGap(18, 18, 18)
                            .addComponent(jScrollPane2)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnTambah)
                                .addGap(18, 18, 18)
                                .addComponent(btnUbah))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnImport)
                                .addGap(18, 18, 18)
                                .addComponent(btnExportTXT)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnHapus)
                                .addGap(18, 18, 18)
                                .addComponent(btnBersihkan))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnExportJSON)
                                .addGap(18, 18, 18)
                                .addComponent(btnExportPDF)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(txtJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKategori)
                    .addComponent(comboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(lblBahan))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(lblLangkah))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersihkan))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnImport)
                    .addComponent(btnExportTXT)
                    .addComponent(btnExportJSON)
                    .addComponent(btnExportPDF))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblForm.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblForm.setText("Form Resep");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDaftar)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblPencarian)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtPencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(scrollList, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblForm)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDaftar)
                    .addComponent(lblForm))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPencarian)
                            .addComponent(txtPencarian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari))
                        .addGap(12, 12, 12)
                        .addComponent(scrollList, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtPencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPencarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPencarianActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
    String cari = txtPencarian.getText().trim().toLowerCase();

    if (cari.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Masukkan kata kunci pencarian!");
        return;
    }

    for (int i = 0; i < modelList.size(); i++) {
        if (modelList.get(i).toLowerCase().contains(cari)) {
            jList1.setSelectedIndex(i);
            jList1.ensureIndexIsVisible(i);
            return;
        }
    }

    JOptionPane.showMessageDialog(this, "Resep tidak ditemukan!");
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
    int index = jList1.getSelectedIndex();

    if (index == -1) {
        JOptionPane.showMessageDialog(this, "Pilih resep yang akan diubah!");
        return;
    }

    String judul = txtJudul.getText().trim();
    String kategori = comboKategori.getSelectedItem().toString();
    String bahan = txtBahan.getText().trim();
    String langkah = txtLangkah.getText().trim();

    modelList.set(index, judul);
    daftarResep.set(index, new Resep(judul, kategori, bahan, langkah));

    JOptionPane.showMessageDialog(this, "Resep berhasil diperbarui!");

    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
    int index = jList1.getSelectedIndex();

    if (index == -1) {
        JOptionPane.showMessageDialog(this, "Pilih resep yang akan dihapus!");
        return;
    }

    modelList.remove(index);
    daftarResep.remove(index);

    JOptionPane.showMessageDialog(this, "Resep berhasil dihapus!");

    bersihkanform();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnImportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImportActionPerformed
    JFileChooser fc = new JFileChooser();
    if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
        try (BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()))) {

            modelList.clear();
            daftarResep.clear();

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length == 4) {
                    modelList.addElement(data[0]);
                    daftarResep.add(new Resep(data[0], data[1], data[2], data[3]));
                }
            }

            JOptionPane.showMessageDialog(this, "Import berhasil!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal import: " + ex.getMessage());
        }
    }
    }//GEN-LAST:event_btnImportActionPerformed

    private void btnExportTXTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportTXTActionPerformed
    JFileChooser fc = new JFileChooser();
    
    if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
        try (PrintWriter pw = new PrintWriter(fc.getSelectedFile())) {

          for (Resep r : daftarResep) {
                pw.println(r.judul + "|" + r.kategori + "|" + r.bahan + "|" + r.langkah);
            }

            JOptionPane.showMessageDialog(this, "Export TXT berhasil!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal export: " + ex.getMessage());
        }
    }
    }//GEN-LAST:event_btnExportTXTActionPerformed

    private void btnExportPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportPDFActionPerformed
    try {
        JTextArea area = new JTextArea();

        for (Resep r : daftarResep) {
            area.append("Judul: " + r.judul + "\n");
            area.append("Kategori: " + r.kategori + "\n");
            area.append("Bahan:\n" + r.bahan + "\n");
            area.append("Langkah:\n" + r.langkah + "\n");
            area.append("\n=============================\n\n");
        }

        area.print(); // langsung buka dialog Print → bisa pilih "Microsoft Print to PDF"

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Gagal export PDF: " + ex.getMessage());
    }
    }//GEN-LAST:event_btnExportPDFActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
    String judul = txtJudul.getText().trim();
    String kategori = comboKategori.getSelectedItem().toString();
    String bahan = txtBahan.getText().trim();
    String langkah = txtLangkah.getText().trim();

    if (judul.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Judul harus diisi!");
        return;
    }

    modelList.addElement(judul);
    daftarResep.add(new Resep(judul, kategori, bahan, langkah));

    JOptionPane.showMessageDialog(this, "Resep berhasil ditambahkan!");
    bersihkanform();        
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnBersihkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihkanActionPerformed
       bersihkanform();
}
    private void bersihkanform(){
    txtJudul.setText("");
    comboKategori.setSelectedIndex(0);
    txtBahan.setText("");
    txtLangkah.setText("");
    jList1.clearSelection();
    }//GEN-LAST:event_btnBersihkanActionPerformed

    private void btnExportJSONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportJSONActionPerformed
    JFileChooser fc = new JFileChooser();
    
    if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
        try (PrintWriter pw = new PrintWriter(fc.getSelectedFile())) {

            pw.println("[");
            for (int i = 0; i < daftarResep.size(); i++) {
                Resep r = daftarResep.get(i);
                
                pw.println("  {");
                pw.println("    \"judul\": \"" + r.judul + "\",");
                pw.println("    \"kategori\": \"" + r.kategori + "\",");
                pw.println("    \"bahan\": \"" + r.bahan.replace("\n", "\\n") + "\",");
                pw.println("    \"langkah\": \"" + r.langkah.replace("\n", "\\n") + "\"");
                pw.println("  }" + (i < daftarResep.size() - 1 ? "," : ""));
            }
            pw.println("]");

            JOptionPane.showMessageDialog(this, "Export JSON berhasil!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal export JSON: " + ex.getMessage());
        }
    }
    }//GEN-LAST:event_btnExportJSONActionPerformed

    public static void main(String args[]) {

    /* Set the Nimbus look and feel */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        @Override
        public void run() {
            new ResepGUI().setVisible(true);
        }
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersihkan;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnExportJSON;
    private javax.swing.JButton btnExportPDF;
    private javax.swing.JButton btnExportTXT;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnImport;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> comboKategori;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAplikasi;
    private javax.swing.JLabel lblBahan;
    private javax.swing.JLabel lblDaftar;
    private javax.swing.JLabel lblForm;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblLangkah;
    private javax.swing.JLabel lblPencarian;
    private javax.swing.JScrollPane scrollList;
    private javax.swing.JTextArea txtBahan;
    private javax.swing.JTextField txtJudul;
    private javax.swing.JTextArea txtLangkah;
    private javax.swing.JTextField txtPencarian;
    // End of variables declaration//GEN-END:variables
}
