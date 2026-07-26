package DAO_Classlari;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class VeritabaniBaglantisi {
    
    // Veritabanı bağlantı bilgilerimiz
    private static final String URL = "jdbc:mysql://localhost:3306/oyun_otomasyonu?useUnicode=true&characterEncoding=UTF-8";
    private static final String KULLANICI_ADI = "root";
    private static final String SIFRE = "admin"; // XAMPP/WampServer'da varsayılan şifre boştur

    public static Connection baglantiGetir() {
        Connection baglanti = null;
        try {
            // MySQL Sürücüsünü çağırıyoruz
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Veritabanına giriş yapıyoruz
            baglanti = DriverManager.getConnection(URL, KULLANICI_ADI, SIFRE);
            
        } catch (ClassNotFoundException e) {
            System.out.println("Hata: MySQL JDBC Driver bulunamadı! ");
        } catch (SQLException e) {
            System.out.println("Hata: Veritabanına bağlanılamadı..");
            e.printStackTrace();
        }
        return baglanti;
    }
}