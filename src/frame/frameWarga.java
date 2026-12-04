/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frame;
import crud.crud;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author nurdi
 */
public class frameWarga extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frameWarga.class.getName());
    private crud Perintah;
    /**
     * Creates new form frameWarga
     */
    public frameWarga() {
        initComponents();
        this.setLocationRelativeTo(null);
        Perintah = new crud();
        tampilData();
    }
    
    
    private void tampilData(){
        try {
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Kode Warga");
            model.addColumn("No KK");
            model.addColumn("NIK");
            model.addColumn("Nama");
            model.addColumn("Tempat Lahir");
            model.addColumn("Tgl Lahir");
            model.addColumn("Jenis Kelamin");
            model.addColumn("Agama");
            model.addColumn("Gol Darah");
            model.addColumn("Pekerjaan");
            model.addColumn("Stat Pernikahan");
            model.addColumn("Alamat");
            model.addColumn("RT/RW");
            model.addColumn("Stat Tempat Tinggal");
            model.addColumn("Pendidikan");
            model.addColumn("Nama Ibu");
            model.addColumn("NIK Ibu");
            model.addColumn("Alamat Ibu");
            model.addColumn("Nama Ayah");
            model.addColumn("NIK Ayah");
            model.addColumn("Alamat Ayah");
            
            Statement tampil =Perintah.koneksidb.createStatement();
            ResultSet barisData = tampil.executeQuery("SELECT*FROM warga");
            while (barisData.next()) {
                Object[] isiBaris ={
                   barisData.getString("Kd_Warga"),
                   barisData.getString("No_KK"),
                   barisData.getString("NIK"),
                   barisData.getString("Nama"),
                   barisData.getString("Tempat_Lahir"),
                   barisData.getString("Tgl_Lahir"),
                   barisData.getString("Jenis_Kelamin"),
                   barisData.getString("Agama"),
                   barisData.getString("Gol_Darah"),
                   barisData.getString("Pekerjaan"),
                   barisData.getString("Stat_Pernikahan"),
                   barisData.getString("Alamat"),
                   barisData.getString("Rt_Rw"),
                   barisData.getString("Stat_Tmpt_Tinggal"),
                   barisData.getString("Pendidikan"),
                   barisData.getString("Nma_Ibu"),
                   barisData.getString("NIK_Ibu"),
                   barisData.getString("Alamat_Ibu"),
                   barisData.getString("Nama_Ayah"),
                   barisData.getString("NIK_Ayah"),
                   barisData.getString("Alamat_Ayah")
               };
               model.addRow(isiBaris);                
            }
            
            tableWarga.setModel(model);
            tableWarga.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private String ambil(int baris, int kolom){
        Object nilai = tableWarga.getValueAt(baris, kolom);
        return (nilai == null) ? "" : nilai.toString();
    }

    private void kosongkan(){
        txtKdWarga.setText(null);
        txtNoKK.setText(null);
        txtNik.setText(null);
        txtNama.setText(null);
        txtTempatLahir.setText(null);
        txtTglLahir.setText(null);
        txtJenisKelamin.setText(null);
        txtAgama.setText(null);
        txtGolDarah.setText(null);
        txtPekerjaan.setText(null);
        txtStatPernikahan.setText(null);
        txtAlamat.setText(null);
        txtRtRw.setText(null);
        txtStatTmptTinggal.setText(null);
        txtPendidikan.setText(null);
        txtNmaIbu.setText(null);
        txtNikIbu.setText(null);
        txtAlamatIbu.setText(null);
        txtNamaAyah.setText(null);
        txtNikAyah.setText(null);
        txtAlamatAyah.setText(null);
    }

    private boolean dataValid(){
        if (txtKdWarga.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(null,"Kode Warga Belum Diisi");
            txtKdWarga.requestFocus();
            return false;
        }
        if (txtNama.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(null,"Nama Belum Diisi");
            txtNama.requestFocus();
            return false;
        }
        if (!Perintah.tanggalValid(txtTglLahir.getText())){
            JOptionPane.showMessageDialog(null,"Format Tgl Lahir harus yyyy-mm-dd, contoh 2024-01-31");
            txtTglLahir.requestFocus();
            return false;
        }
        return true;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtKdWarga = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNoKK = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNik = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtTempatLahir = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtTglLahir = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtJenisKelamin = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtAgama = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtGolDarah = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtPekerjaan = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtStatPernikahan = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtRtRw = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtStatTmptTinggal = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtPendidikan = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtNmaIbu = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        txtNikIbu = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txtAlamatIbu = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtNamaAyah = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtNikAyah = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtAlamatAyah = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableWarga = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Warga");

        jLabel1.setText("Kode Warga");

        txtKdWarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtKdWargaKeyReleased(evt);
            }
        });

        jLabel2.setText("No KK");

        jLabel3.setText("NIK");

        jLabel4.setText("Nama");

        jLabel5.setText("Tempat Lahir");

        jLabel6.setText("Tgl Lahir (yyyy-mm-dd)");

        jLabel7.setText("Jenis Kelamin");

        jLabel8.setText("Agama");

        jLabel9.setText("Gol Darah");

        jLabel10.setText("Pekerjaan");

        jLabel11.setText("Stat Pernikahan");

        jLabel12.setText("Alamat");

        jLabel13.setText("RT/RW");

        jLabel14.setText("Stat Tempat Tinggal");

        jLabel15.setText("Pendidikan");

        jLabel16.setText("Nama Ibu");

        jLabel17.setText("NIK Ibu");

        jLabel18.setText("Alamat Ibu");

        jLabel19.setText("Nama Ayah");

        jLabel20.setText("NIK Ayah");

        jLabel21.setText("Alamat Ayah");

        jButton1.setText("Simpan");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Ubah");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Hapus");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        tableWarga.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Kode Warga", "No KK", "NIK", "Nama", "Tempat Lahir", "Tgl Lahir", "Jenis Kelamin", "Agama", "Gol Darah", "Pekerjaan", "Stat Pernikahan", "Alamat", "RT/RW", "Stat Tempat Tinggal", "Pendidikan", "Nama Ibu", "NIK Ibu", "Alamat Ibu", "Nama Ayah", "NIK Ayah", "Alamat Ayah"
            }
        ));
        tableWarga.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableWargaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableWarga);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel11))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtKdWarga, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNoKK, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTempatLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTglLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAgama, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtGolDarah, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPekerjaan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtStatPernikahan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14)
                            .addComponent(jLabel15)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17)
                            .addComponent(jLabel18)
                            .addComponent(jLabel19)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21))
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtRtRw, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtStatTmptTinggal, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNmaIbu, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNikIbu, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlamatIbu, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaAyah, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNikAyah, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlamatAyah, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtKdWarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNoKK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13)
                    .addComponent(txtRtRw, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14)
                    .addComponent(txtStatTmptTinggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txtPendidikan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTempatLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(txtNmaIbu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtTglLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(txtNikIbu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(txtAlamatIbu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtAgama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19)
                    .addComponent(txtNamaAyah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtGolDarah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20)
                    .addComponent(txtNikAyah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtPekerjaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21)
                    .addComponent(txtAlamatAyah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtStatPernikahan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            if (dataValid()){
                //area simpan data
                
                String kdWarga=txtKdWarga.getText();
                String noKK=txtNoKK.getText();
                String nik=txtNik.getText();
                String nama=txtNama.getText();
                String tempatLahir=txtTempatLahir.getText();
                String tglLahir=txtTglLahir.getText();
                String jenisKelamin=txtJenisKelamin.getText();
                String agama=txtAgama.getText();
                String golDarah=txtGolDarah.getText();
                String pekerjaan=txtPekerjaan.getText();
                String statPernikahan=txtStatPernikahan.getText();
                String alamat=txtAlamat.getText();
                String rtRw=txtRtRw.getText();
                String statTmptTinggal=txtStatTmptTinggal.getText();
                String pendidikan=txtPendidikan.getText();
                String nmaIbu=txtNmaIbu.getText();
                String nikIbu=txtNikIbu.getText();
                String alamatIbu=txtAlamatIbu.getText();
                String namaAyah=txtNamaAyah.getText();
                String nikAyah=txtNikAyah.getText();
                String alamatAyah=txtAlamatAyah.getText();
                Perintah.simpanWarga(kdWarga, noKK, nik, nama, tempatLahir, tglLahir, jenisKelamin, agama, golDarah, pekerjaan, statPernikahan, alamat, rtRw, statTmptTinggal, pendidikan, nmaIbu, nikIbu, alamatIbu, namaAyah, nikAyah, alamatAyah);
                if (Perintah.DUPLIKASIDATA==true){
                    txtNoKK.setText(Perintah.VAR_NO_KK);
                    txtNik.setText(Perintah.VAR_NIK);
                    txtNama.setText(Perintah.VAR_NAMA);
                    txtTempatLahir.setText(Perintah.VAR_TEMPAT_LAHIR);
                    txtTglLahir.setText(Perintah.VAR_TGL_LAHIR);
                    txtJenisKelamin.setText(Perintah.VAR_JENIS_KELAMIN);
                    txtAgama.setText(Perintah.VAR_AGAMA);
                    txtGolDarah.setText(Perintah.VAR_GOL_DARAH);
                    txtPekerjaan.setText(Perintah.VAR_PEKERJAAN);
                    txtStatPernikahan.setText(Perintah.VAR_STAT_PERNIKAHAN);
                    txtAlamat.setText(Perintah.VAR_ALAMAT);
                    txtRtRw.setText(Perintah.VAR_RT_RW);
                    txtStatTmptTinggal.setText(Perintah.VAR_STAT_TMPT_TINGGAL);
                    txtPendidikan.setText(Perintah.VAR_PENDIDIKAN);
                    txtNmaIbu.setText(Perintah.VAR_NMA_IBU);
                    txtNikIbu.setText(Perintah.VAR_NIK_IBU);
                    txtAlamatIbu.setText(Perintah.VAR_ALAMAT_IBU);
                    txtNamaAyah.setText(Perintah.VAR_NAMA_AYAH);
                    txtNikAyah.setText(Perintah.VAR_NIK_AYAH);
                    txtAlamatAyah.setText(Perintah.VAR_ALAMAT_AYAH);
                }
                tampilData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try {
            if (txtKdWarga.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null,"Silahkan Pilih Data terlebih dahulu");
                txtKdWarga.requestFocus();
            } else if (dataValid()){
                String kdWarga=txtKdWarga.getText();
                String noKK=txtNoKK.getText();
                String nik=txtNik.getText();
                String nama=txtNama.getText();
                String tempatLahir=txtTempatLahir.getText();
                String tglLahir=txtTglLahir.getText();
                String jenisKelamin=txtJenisKelamin.getText();
                String agama=txtAgama.getText();
                String golDarah=txtGolDarah.getText();
                String pekerjaan=txtPekerjaan.getText();
                String statPernikahan=txtStatPernikahan.getText();
                String alamat=txtAlamat.getText();
                String rtRw=txtRtRw.getText();
                String statTmptTinggal=txtStatTmptTinggal.getText();
                String pendidikan=txtPendidikan.getText();
                String nmaIbu=txtNmaIbu.getText();
                String nikIbu=txtNikIbu.getText();
                String alamatIbu=txtAlamatIbu.getText();
                String namaAyah=txtNamaAyah.getText();
                String nikAyah=txtNikAyah.getText();
                String alamatAyah=txtAlamatAyah.getText();
                Perintah.ubahWarga(kdWarga, noKK, nik, nama, tempatLahir, tglLahir, jenisKelamin, agama, golDarah, pekerjaan, statPernikahan, alamat, rtRw, statTmptTinggal, pendidikan, nmaIbu, nikIbu, alamatIbu, namaAyah, nikAyah, alamatAyah);
                tampilData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtKdWargaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtKdWargaKeyReleased
        // TODO add your handling code here:
        try {
            String cari ="SELECT*FROM warga WHERE Kd_Warga=?";
            PreparedStatement cek = Perintah.koneksidb.prepareStatement(cari);
            cek.setString(1, txtKdWarga.getText());
            ResultSet data = cek.executeQuery();
            if (data.next()){
                txtNoKK.setText(data.getString("No_KK"));
                txtNik.setText(data.getString("NIK"));
                txtNama.setText(data.getString("Nama"));
                txtTempatLahir.setText(data.getString("Tempat_Lahir"));
                txtTglLahir.setText(data.getString("Tgl_Lahir"));
                txtJenisKelamin.setText(data.getString("Jenis_Kelamin"));
                txtAgama.setText(data.getString("Agama"));
                txtGolDarah.setText(data.getString("Gol_Darah"));
                txtPekerjaan.setText(data.getString("Pekerjaan"));
                txtStatPernikahan.setText(data.getString("Stat_Pernikahan"));
                txtAlamat.setText(data.getString("Alamat"));
                txtRtRw.setText(data.getString("Rt_Rw"));
                txtStatTmptTinggal.setText(data.getString("Stat_Tmpt_Tinggal"));
                txtPendidikan.setText(data.getString("Pendidikan"));
                txtNmaIbu.setText(data.getString("Nma_Ibu"));
                txtNikIbu.setText(data.getString("NIK_Ibu"));
                txtAlamatIbu.setText(data.getString("Alamat_Ibu"));
                txtNamaAyah.setText(data.getString("Nama_Ayah"));
                txtNikAyah.setText(data.getString("NIK_Ayah"));
                txtAlamatAyah.setText(data.getString("Alamat_Ayah"));
            }
            
        } catch (Exception e) {
        }
    }//GEN-LAST:event_txtKdWargaKeyReleased

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {
            if (txtKdWarga.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(null,"Silahkan Pilih Data terlebih dahulu");
                txtKdWarga.requestFocus();
            } else{
                String kdWarga=txtKdWarga.getText();
                Perintah.hapusWarga(kdWarga);
                kosongkan();
                tampilData();
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void tableWargaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableWargaMouseClicked
        // TODO add your handling code here:
        try {
            int baris = tableWarga.getSelectedRow();
           
            txtKdWarga.setText(ambil(baris,0));
            txtNoKK.setText(ambil(baris,1));
            txtNik.setText(ambil(baris,2));
            txtNama.setText(ambil(baris,3));
            txtTempatLahir.setText(ambil(baris,4));
            txtTglLahir.setText(ambil(baris,5));
            txtJenisKelamin.setText(ambil(baris,6));
            txtAgama.setText(ambil(baris,7));
            txtGolDarah.setText(ambil(baris,8));
            txtPekerjaan.setText(ambil(baris,9));
            txtStatPernikahan.setText(ambil(baris,10));
            txtAlamat.setText(ambil(baris,11));
            txtRtRw.setText(ambil(baris,12));
            txtStatTmptTinggal.setText(ambil(baris,13));
            txtPendidikan.setText(ambil(baris,14));
            txtNmaIbu.setText(ambil(baris,15));
            txtNikIbu.setText(ambil(baris,16));
            txtAlamatIbu.setText(ambil(baris,17));
            txtNamaAyah.setText(ambil(baris,18));
            txtNikAyah.setText(ambil(baris,19));
            txtAlamatAyah.setText(ambil(baris,20));
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_tableWargaMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new frameWarga().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableWarga;
    private javax.swing.JTextField txtAgama;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtAlamatAyah;
    private javax.swing.JTextField txtAlamatIbu;
    private javax.swing.JTextField txtGolDarah;
    private javax.swing.JTextField txtJenisKelamin;
    private javax.swing.JTextField txtKdWarga;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtNamaAyah;
    private javax.swing.JTextField txtNik;
    private javax.swing.JTextField txtNikAyah;
    private javax.swing.JTextField txtNikIbu;
    private javax.swing.JTextField txtNmaIbu;
    private javax.swing.JTextField txtNoKK;
    private javax.swing.JTextField txtPekerjaan;
    private javax.swing.JTextField txtPendidikan;
    private javax.swing.JTextField txtRtRw;
    private javax.swing.JTextField txtStatPernikahan;
    private javax.swing.JTextField txtStatTmptTinggal;
    private javax.swing.JTextField txtTempatLahir;
    private javax.swing.JTextField txtTglLahir;
    // End of variables declaration//GEN-END:variables
}
