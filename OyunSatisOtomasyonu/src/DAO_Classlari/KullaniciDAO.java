
package DAO_Classlari;

import Model_Classlari.Kullanici;
import Model_Classlari.Kullanici;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class KullaniciDAO {

    public Kullanici girisYap(String email, String sifre) {
        Kullanici girisYapanKullanici = null;
        String sorgu = "SELECT * FROM kullanicilar WHERE email = ? AND sifre = ?";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu)) {

            pst.setString(1, email);
            pst.setString(2, sifre);
            
            ResultSet rs = pst.executeQuery(); 

            if (rs.next()) {
                girisYapanKullanici = new Kullanici(
                    rs.getInt("id"),
                    rs.getString("ad_soyad"),
                    rs.getString("email"),
                    rs.getString("sifre"),
                    rs.getDouble("bakiye"),
                    rs.getInt("rol")
                );
            }
        } catch (SQLException e) {
            System.out.println("Giriş işlemi sırasında veritabanı hatası: " + e.getMessage());
        }
        
        return girisYapanKullanici; 
    }

    public boolean bakiyeYukle(int kullaniciId, double eklenecekTutar) {
        String sorgu = "UPDATE kullanicilar SET bakiye = bakiye + ? WHERE id = ?";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu)) {

            pst.setDouble(1, eklenecekTutar);
            pst.setInt(2, kullaniciId);

            int etkilenenSatirSayisi = pst.executeUpdate(); 
            return etkilenenSatirSayisi > 0; 

        } catch (SQLException e) {
            System.out.println("Bakiye yükleme hatası: " + e.getMessage());
            return false;
        }
    }
    // Yeni kullanıcıyı veritabanına ekleyen metodumuz
    public boolean kayitEkle(String adSoyad, String email, String sifre) {
        try {
            java.sql.Connection con = VeritabaniBaglantisi.baglantiGetir();
            
            // DİKKAT: rol = 2 (Standart Oyuncu) ve bakiye = 500.0 (Hoş geldin hediyesi) olarak sabitliyoruz!
            String sorgu = "INSERT INTO kullanicilar (ad_soyad, email, sifre, bakiye, rol) VALUES (?, ?, ?, 500.0, 2)";
            
            java.sql.PreparedStatement ps = con.prepareStatement(sorgu);
            ps.setString(1, adSoyad);
            ps.setString(2, email);
            ps.setString(3, sifre);
            
            int sonuc = ps.executeUpdate(); // Sorguyu çalıştır
            
            return sonuc > 0; // Eğer kayıt başarılıysa true dönecek
            
        } catch (Exception e) {
            System.out.println("Kayıt veritabanı hatası: " + e.getMessage());
            return false;
        }
    }
    // Kullanıcının bakiyesine dışarıdan para ekleyen metot
    public boolean bakiyeEkle(int kullaniciId, double eklenecekMiktar) {
        try {
            java.sql.Connection con = VeritabaniBaglantisi.baglantiGetir();
            
            // Mevcut bakiyenin üzerine yeni miktarı ekliyoruz (bakiye = bakiye + ?)
            String sorgu = "UPDATE kullanicilar SET bakiye = bakiye + ? WHERE id = ?";
            
            java.sql.PreparedStatement ps = con.prepareStatement(sorgu);
            ps.setDouble(1, eklenecekMiktar);
            ps.setInt(2, kullaniciId);
            
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println("Bakiye yükleme hatası: " + e.getMessage());
            return false;
        }
    }
}