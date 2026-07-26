package DAO_Classlari;

import DTO_Classlari.SatisDetayDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SatisDAO {

   
    public boolean satisYap(int kullaniciId, int oyunId, double odenenTutar) {
 
        String sorgu = "INSERT INTO satislar (kullanici_id, oyun_id, odenen_tutar) VALUES (?, ?, ?)";

        try (Connection baglanti = VeritabaniBaglantisi.baglantiGetir();
             PreparedStatement pst = baglanti.prepareStatement(sorgu)) {

            pst.setInt(1, kullaniciId);
            pst.setInt(2, oyunId);
            pst.setDouble(3, odenenTutar);

            int etkilenenSatir = pst.executeUpdate();
            return etkilenenSatir > 0;

        } catch (SQLException e) {
            System.out.println("Satış kayıt hatası: " + e.getMessage());
            return false;
        }
    }

    
    public java.util.List<DTO_Classlari.SatisDetayDTO> satisRaporlariGetir() {
        java.util.List<DTO_Classlari.SatisDetayDTO> liste = new java.util.ArrayList<>();
        
        // Senin veritabanındaki isimlerle birebir aynı olan sorgumuz
        String sorgu = "SELECT s.id, k.ad_soyad, o.oyun_adi, s.satin_alim_tarihi, s.odenen_tutar " +
                       "FROM satislar s " +
                       "INNER JOIN kullanicilar k ON s.kullanici_id = k.id " +
                       "INNER JOIN oyunlar o ON s.oyun_id = o.id " +
                       "ORDER BY s.satin_alim_tarihi DESC";
        
        try {
            java.sql.Connection con = VeritabaniBaglantisi.baglantiGetir();
            java.sql.PreparedStatement ps = con.prepareStatement(sorgu);
            java.sql.ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                DTO_Classlari.SatisDetayDTO dto = new DTO_Classlari.SatisDetayDTO();
                dto.setSatisId(rs.getInt("id"));
                dto.setMusteriAdSoyad(rs.getString("ad_soyad"));
                dto.setOyunAdi(rs.getString("oyun_adi"));
                
                // DİKKAT: Veritabanındaki sütun adın "satin_alim_tarihi" olduğu için burayı da öyle çektik
                dto.setSatinAlmaTarihi(rs.getString("satin_alim_tarihi")); 
                dto.setOdenenTutar(rs.getDouble("odenen_tutar"));
                
                liste.add(dto);
            }
        } catch (Exception e) {
            // EĞER BİR HATA VARSA ARTIK GİZLENMEYECEK, KONSOLA KIRMIZI YAZACAK!
            System.err.println("!!! SatisDAO DOSYASINDA BÜYÜK HATA !!!");
            System.err.println("Hata Detayı: " + e.getMessage());
        }
        
        return liste;
    }
}