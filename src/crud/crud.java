/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Ramdhani
 */
public class crud {
    
    private String username ="root";
    private String password ="";
    private String urlDatabase ="jdbc:mysql://localhost:3306/masyarakat_2410010427";
    public Connection koneksidb;
    public String VAR_NO_KK,VAR_NIK,VAR_NAMA,VAR_TEMPAT_LAHIR,VAR_TGL_LAHIR,VAR_JENIS_KELAMIN,VAR_AGAMA,VAR_GOL_DARAH,VAR_PEKERJAAN,VAR_STAT_PERNIKAHAN,VAR_ALAMAT,VAR_RT_RW,VAR_STAT_TMPT_TINGGAL,VAR_PENDIDIKAN,VAR_NMA_IBU,VAR_NIK_IBU,VAR_ALAMAT_IBU,VAR_NAMA_AYAH,VAR_NIK_AYAH,VAR_ALAMAT_AYAH,VAR_KD_WARGA,VAR_TGL_DAFTAR,VAR_STAT_KK,VAR_TGL_AKHIR,VAR_STAT_KTP,VAR_STAT_HUB,VAR_TGL_DAFTAR_SKPA,VAR_NO_TLP,VAR_STAT_SKPA,VAR_NO_REG_SKPA=null;
    public boolean DUPLIKASIDATA=false;
    
    public crud(){
        try {
             //Driver driverku = new com.mysql.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi");
        } catch (SQLException e) {
            String msg = (e.getMessage() != null) ? e.getMessage() : e.toString();
    JOptionPane.showMessageDialog(null, msg);
        }
    }
    
    public crud(String username, String password){
          try {
            //Driver driverku = new com.mysql.jdbc.Driver();
            Driver driverku = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    // isi parameter teks; kosong disimpan sebagai NULL (kolom yang boleh NULL / UNIQUE)
    private void isiParameter(PreparedStatement perintah, int urutan, String nilai) throws SQLException {
        if (nilai == null || nilai.trim().isEmpty()) {
            perintah.setNull(urutan, Types.VARCHAR);
        } else {
            perintah.setString(urutan, nilai.trim());
        }
    }
    
    // tanggal boleh kosong, kalau diisi harus format yyyy-mm-dd
    public boolean tanggalValid(String tanggal){
        if (tanggal == null || tanggal.trim().isEmpty()) {
            return true;
        }
        try {
            java.time.LocalDate.parse(tanggal.trim());
            return true;
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }

    // ===================== tabel warga =====================
    
    public void simpanWarga(String kdWarga,String noKK,String nik,String nama,String tempatLahir,String tglLahir,String jenisKelamin,String agama,String golDarah,String pekerjaan,String statPernikahan,String alamat,String rtRw,String statTmptTinggal,String pendidikan,String nmaIbu,String nikIbu,String alamatIbu,String namaAyah,String nikAyah,String alamatAyah){
        
        try {
            String sqlSimpan ="insert into warga (Kd_Warga,No_KK,NIK,Nama,Tempat_Lahir,Tgl_Lahir,Jenis_Kelamin,Agama,Gol_Darah,Pekerjaan,Stat_Pernikahan,Alamat,Rt_Rw,Stat_Tmpt_Tinggal,Pendidikan,Nma_Ibu,NIK_Ibu,Alamat_Ibu,Nama_Ayah,NIK_Ayah,Alamat_Ayah)"
                    + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM warga WHERE Kd_Warga=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kdWarga);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NO_KK=data.getString("No_KK");
                this.VAR_NIK=data.getString("NIK");
                this.VAR_NAMA=data.getString("Nama");
                this.VAR_TEMPAT_LAHIR=data.getString("Tempat_Lahir");
                this.VAR_TGL_LAHIR=data.getString("Tgl_Lahir");
                this.VAR_JENIS_KELAMIN=data.getString("Jenis_Kelamin");
                this.VAR_AGAMA=data.getString("Agama");
                this.VAR_GOL_DARAH=data.getString("Gol_Darah");
                this.VAR_PEKERJAAN=data.getString("Pekerjaan");
                this.VAR_STAT_PERNIKAHAN=data.getString("Stat_Pernikahan");
                this.VAR_ALAMAT=data.getString("Alamat");
                this.VAR_RT_RW=data.getString("Rt_Rw");
                this.VAR_STAT_TMPT_TINGGAL=data.getString("Stat_Tmpt_Tinggal");
                this.VAR_PENDIDIKAN=data.getString("Pendidikan");
                this.VAR_NMA_IBU=data.getString("Nma_Ibu");
                this.VAR_NIK_IBU=data.getString("NIK_Ibu");
                this.VAR_ALAMAT_IBU=data.getString("Alamat_Ibu");
                this.VAR_NAMA_AYAH=data.getString("Nama_Ayah");
                this.VAR_NIK_AYAH=data.getString("NIK_Ayah");
                this.VAR_ALAMAT_AYAH=data.getString("Alamat_Ayah");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kdWarga);
                isiParameter(perintah, 2, noKK);
                isiParameter(perintah, 3, nik);
                isiParameter(perintah, 4, nama);
                isiParameter(perintah, 5, tempatLahir);
                isiParameter(perintah, 6, tglLahir);
                isiParameter(perintah, 7, jenisKelamin);
                isiParameter(perintah, 8, agama);
                isiParameter(perintah, 9, golDarah);
                isiParameter(perintah, 10, pekerjaan);
                isiParameter(perintah, 11, statPernikahan);
                isiParameter(perintah, 12, alamat);
                isiParameter(perintah, 13, rtRw);
                isiParameter(perintah, 14, statTmptTinggal);
                isiParameter(perintah, 15, pendidikan);
                isiParameter(perintah, 16, nmaIbu);
                isiParameter(perintah, 17, nikIbu);
                isiParameter(perintah, 18, alamatIbu);
                isiParameter(perintah, 19, namaAyah);
                isiParameter(perintah, 20, nikAyah);
                isiParameter(perintah, 21, alamatAyah);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusWarga(String kdWarga){
        
        try {
            String sqlHapus ="delete from warga where Kd_Warga = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kdWarga);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahWarga(String kdWarga,String noKK,String nik,String nama,String tempatLahir,String tglLahir,String jenisKelamin,String agama,String golDarah,String pekerjaan,String statPernikahan,String alamat,String rtRw,String statTmptTinggal,String pendidikan,String nmaIbu,String nikIbu,String alamatIbu,String namaAyah,String nikAyah,String alamatAyah){
        try {
            String sqlUbah ="UPDATE warga SET No_KK=?, NIK=?, Nama=?, Tempat_Lahir=?, Tgl_Lahir=?, Jenis_Kelamin=?, Agama=?, Gol_Darah=?, Pekerjaan=?, Stat_Pernikahan=?, Alamat=?, Rt_Rw=?, Stat_Tmpt_Tinggal=?, Pendidikan=?, Nma_Ibu=?, NIK_Ibu=?, Alamat_Ibu=?, Nama_Ayah=?, NIK_Ayah=?, Alamat_Ayah=? WHERE Kd_Warga=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(21, kdWarga);
            isiParameter(perintah, 1, noKK);
            isiParameter(perintah, 2, nik);
            isiParameter(perintah, 3, nama);
            isiParameter(perintah, 4, tempatLahir);
            isiParameter(perintah, 5, tglLahir);
            isiParameter(perintah, 6, jenisKelamin);
            isiParameter(perintah, 7, agama);
            isiParameter(perintah, 8, golDarah);
            isiParameter(perintah, 9, pekerjaan);
            isiParameter(perintah, 10, statPernikahan);
            isiParameter(perintah, 11, alamat);
            isiParameter(perintah, 12, rtRw);
            isiParameter(perintah, 13, statTmptTinggal);
            isiParameter(perintah, 14, pendidikan);
            isiParameter(perintah, 15, nmaIbu);
            isiParameter(perintah, 16, nikIbu);
            isiParameter(perintah, 17, alamatIbu);
            isiParameter(perintah, 18, namaAyah);
            isiParameter(perintah, 19, nikAyah);
            isiParameter(perintah, 20, alamatAyah);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    // ===================== tabel kartu_keluarga =====================
    
    public void simpanKK(String noKK,String kdWarga,String tglDaftar,String statKK){
        
        try {
            String sqlSimpan ="insert into kartu_keluarga (No_KK,Kd_Warga,Tgl_Daftar,Stat_KK)"
                    + "values(?,?,?,?)";
            
            String duplikasi="SELECT*FROM kartu_keluarga WHERE No_KK=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, noKK);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_KD_WARGA=data.getString("Kd_Warga");
                this.VAR_TGL_DAFTAR=data.getString("Tgl_Daftar");
                this.VAR_STAT_KK=data.getString("Stat_KK");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, noKK);
                isiParameter(perintah, 2, kdWarga);
                isiParameter(perintah, 3, tglDaftar);
                isiParameter(perintah, 4, statKK);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusKK(String noKK){
        
        try {
            String sqlHapus ="delete from kartu_keluarga where No_KK = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, noKK);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahKK(String noKK,String kdWarga,String tglDaftar,String statKK){
        try {
            String sqlUbah ="UPDATE kartu_keluarga SET Kd_Warga=?, Tgl_Daftar=?, Stat_KK=? WHERE No_KK=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(4, noKK);
            isiParameter(perintah, 1, kdWarga);
            isiParameter(perintah, 2, tglDaftar);
            isiParameter(perintah, 3, statKK);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    // ===================== tabel kartu_tanda_penduduk =====================
    
    public void simpanKTP(String nik,String kdWarga,String tglDaftar,String tglAkhir,String statKtp){
        
        try {
            String sqlSimpan ="insert into kartu_tanda_penduduk (NIK,Kd_Warga,Tgl_Daftar,Tgl_Akhir,Stat_Ktp)"
                    + "values(?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM kartu_tanda_penduduk WHERE NIK=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, nik);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_KD_WARGA=data.getString("Kd_Warga");
                this.VAR_TGL_DAFTAR=data.getString("Tgl_Daftar");
                this.VAR_TGL_AKHIR=data.getString("Tgl_Akhir");
                this.VAR_STAT_KTP=data.getString("Stat_Ktp");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, nik);
                isiParameter(perintah, 2, kdWarga);
                isiParameter(perintah, 3, tglDaftar);
                isiParameter(perintah, 4, tglAkhir);
                isiParameter(perintah, 5, statKtp);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusKTP(String nik){
        
        try {
            String sqlHapus ="delete from kartu_tanda_penduduk where NIK = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, nik);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahKTP(String nik,String kdWarga,String tglDaftar,String tglAkhir,String statKtp){
        try {
            String sqlUbah ="UPDATE kartu_tanda_penduduk SET Kd_Warga=?, Tgl_Daftar=?, Tgl_Akhir=?, Stat_Ktp=? WHERE NIK=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(5, nik);
            isiParameter(perintah, 1, kdWarga);
            isiParameter(perintah, 2, tglDaftar);
            isiParameter(perintah, 3, tglAkhir);
            isiParameter(perintah, 4, statKtp);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    // ===================== tabel kk_hubungan =====================
    
    public void simpanKKHubungan(String kdKKHub,String noKK,String kdWarga,String statHub){
        
        try {
            String sqlSimpan ="insert into kk_hubungan (Kd_KK_Hub,No_KK,Kd_Warga,Stat_Hub)"
                    + "values(?,?,?,?)";
            
            String duplikasi="SELECT*FROM kk_hubungan WHERE Kd_KK_Hub=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kdKKHub);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NO_KK=data.getString("No_KK");
                this.VAR_KD_WARGA=data.getString("Kd_Warga");
                this.VAR_STAT_HUB=data.getString("Stat_Hub");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kdKKHub);
                isiParameter(perintah, 2, noKK);
                isiParameter(perintah, 3, kdWarga);
                isiParameter(perintah, 4, statHub);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusKKHubungan(String kdKKHub){
        
        try {
            String sqlHapus ="delete from kk_hubungan where Kd_KK_Hub = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kdKKHub);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahKKHubungan(String kdKKHub,String noKK,String kdWarga,String statHub){
        try {
            String sqlUbah ="UPDATE kk_hubungan SET No_KK=?, Kd_Warga=?, Stat_Hub=? WHERE Kd_KK_Hub=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(4, kdKKHub);
            isiParameter(perintah, 1, noKK);
            isiParameter(perintah, 2, kdWarga);
            isiParameter(perintah, 3, statHub);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    // ===================== tabel skpa =====================
    
    public void simpanSKPA(String noRegSKPA,String noKK,String tglDaftarSKPA,String noTlp,String statKK,String statSKPA){
        
        try {
            String sqlSimpan ="insert into skpa (No_Reg_SKPA,No_KK,Tgl_Daftar_SKPA,No_Tlp,Stat_KK,Stat_SKPA)"
                    + "values(?,?,?,?,?,?)";
            
            String duplikasi="SELECT*FROM skpa WHERE No_Reg_SKPA=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, noRegSKPA);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NO_KK=data.getString("No_KK");
                this.VAR_TGL_DAFTAR_SKPA=data.getString("Tgl_Daftar_SKPA");
                this.VAR_NO_TLP=data.getString("No_Tlp");
                this.VAR_STAT_KK=data.getString("Stat_KK");
                this.VAR_STAT_SKPA=data.getString("Stat_SKPA");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, noRegSKPA);
                isiParameter(perintah, 2, noKK);
                isiParameter(perintah, 3, tglDaftarSKPA);
                isiParameter(perintah, 4, noTlp);
                isiParameter(perintah, 5, statKK);
                isiParameter(perintah, 6, statSKPA);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusSKPA(String noRegSKPA){
        
        try {
            String sqlHapus ="delete from skpa where No_Reg_SKPA = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, noRegSKPA);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahSKPA(String noRegSKPA,String noKK,String tglDaftarSKPA,String noTlp,String statKK,String statSKPA){
        try {
            String sqlUbah ="UPDATE skpa SET No_KK=?, Tgl_Daftar_SKPA=?, No_Tlp=?, Stat_KK=?, Stat_SKPA=? WHERE No_Reg_SKPA=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(6, noRegSKPA);
            isiParameter(perintah, 1, noKK);
            isiParameter(perintah, 2, tglDaftarSKPA);
            isiParameter(perintah, 3, noTlp);
            isiParameter(perintah, 4, statKK);
            isiParameter(perintah, 5, statSKPA);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

    // ===================== tabel skpa_hubungan =====================
    
    public void simpanSKPAHubungan(String noSKPAHub,String noRegSKPA,String kdWarga){
        
        try {
            String sqlSimpan ="insert into skpa_hubungan (No_SKPA_Hub,No_Reg_SKPA,Kd_Warga)"
                    + "values(?,?,?)";
            
            String duplikasi="SELECT*FROM skpa_hubungan WHERE No_SKPA_Hub=?";
            
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, noSKPAHub);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()){
                this.VAR_NO_REG_SKPA=data.getString("No_Reg_SKPA");
                this.VAR_KD_WARGA=data.getString("Kd_Warga");
                this.DUPLIKASIDATA=true;
                JOptionPane.showMessageDialog(null, "Data duplikasi bro");  
            }else{
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, noSKPAHub);
                isiParameter(perintah, 2, noRegSKPA);
                isiParameter(perintah, 3, kdWarga);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan"); 
                this.DUPLIKASIDATA=false;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void hapusSKPAHubungan(String noSKPAHub){
        
        try {
            String sqlHapus ="delete from skpa_hubungan where No_SKPA_Hub = ?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, noSKPAHub);
        
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        
    }
    
    public void ubahSKPAHubungan(String noSKPAHub,String noRegSKPA,String kdWarga){
        try {
            String sqlUbah ="UPDATE skpa_hubungan SET No_Reg_SKPA=?, Kd_Warga=? WHERE No_SKPA_Hub=?";
            
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
            perintah.setString(3, noSKPAHub);
            isiParameter(perintah, 1, noRegSKPA);
            isiParameter(perintah, 2, kdWarga);
            int hasil = perintah.executeUpdate();
            if (hasil > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil diubah");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }    

}
