package DAO_Classlari;

import Model_Classlari.Oyun;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OyunDAO {


    public boolean oyunEkle(Oyun yeniOyun) {
        String sorgu = "INSERT INTO oyunlar (oyun_adi, kategori, fiyat, stok) VALUES (?, ?, ?, ?)";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu)) {

            pst.setString(1, yeniOyun.getOyunAdi());
            pst.setString(2, yeniOyun.getKategori());
            pst.setDouble(3, yeniOyun.getFiyat());
            pst.setInt(4, yeniOyun.getStok());

            int etkilenenSatir = pst.executeUpdate();
            return etkilenenSatir > 0;

        } catch (SQLException e) {
            System.out.println("Oyun ekleme hatası: " + e.getMessage());
            return false;
        }
    }

    /**
     * Mağazadaki (Veritabanındaki) tüm oyunları bir liste halinde getirir
     */
    public List<Oyun> tumOyunlariGetir() {
        List<Oyun> oyunListesi = new ArrayList<>();
        String sorgu = "SELECT * FROM oyunlar";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Oyun oyun = new Oyun(
                    rs.getInt("id"),
                    rs.getString("oyun_adi"),
                    rs.getString("kategori"),
                    rs.getDouble("fiyat"),
                    rs.getInt("stok")
                );
                oyunListesi.add(oyun); // Bulunan her oyunu listeye ekle
            }
        } catch (SQLException e) {
            System.out.println("Oyunları listeleme hatası: " + e.getMessage());
        }
        
        return oyunListesi;
    }

    /**
     * Satın alma işleminden sonra oyunun stokunu 1 azaltır
     */
    public boolean stokDus(int oyunId) {
        String sorgu = "UPDATE oyunlar SET stok = stok - 1 WHERE id = ? AND stok > 0";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu)) {

            pst.setInt(1, oyunId);

            int etkilenenSatir = pst.executeUpdate();
            return etkilenenSatir > 0; // Stok başarıyla düştüyse true döner

        } catch (SQLException e) {
            System.out.println("Stok düşme hatası: " + e.getMessage());
            return false;
        }
    }
    // Veritabanından ID'sine göre oyunu silen metot
    public boolean oyunSil(int oyunId) {
        try {
            java.sql.Connection con = VeritabaniBaglantisi.baglantiGetir();
            String sorgu = "DELETE FROM oyunlar WHERE id = ?";
            
            java.sql.PreparedStatement ps = con.prepareStatement(sorgu);
            ps.setInt(1, oyunId);
            
            return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println("Oyun silme hatası: " + e.getMessage());
            return false;
        }
    }
}