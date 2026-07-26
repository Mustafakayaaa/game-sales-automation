package DTO_Classlari;

public class SatisDetayDTO {
    private int satisId;
    private String musteriAdSoyad;
    private String oyunAdi;
    private String satinAlmaTarihi;
    private double odenenTutar;

   
    public SatisDetayDTO() {
    }

   
    public SatisDetayDTO(int satisId, String musteriAdSoyad, String oyunAdi, String satinAlmaTarihi, double odenenTutar) {
        this.satisId = satisId;
        this.musteriAdSoyad = musteriAdSoyad;
        this.oyunAdi = oyunAdi;
        this.satinAlmaTarihi = satinAlmaTarihi;
        this.odenenTutar = odenenTutar;
    }

    
    public int getSatisId() { return satisId; }
    public void setSatisId(int satisId) { this.satisId = satisId; }

    public String getMusteriAdSoyad() { return musteriAdSoyad; }
    public void setMusteriAdSoyad(String musteriAdSoyad) { this.musteriAdSoyad = musteriAdSoyad; }

    public String getOyunAdi() { return oyunAdi; }
    public void setOyunAdi(String oyunAdi) { this.oyunAdi = oyunAdi; }

    public String getSatinAlmaTarihi() { return satinAlmaTarihi; }
    public void setSatinAlmaTarihi(String satinAlmaTarihi) { this.satinAlmaTarihi = satinAlmaTarihi; }

    public double getOdenenTutar() { return odenenTutar; }
    public void setOdenenTutar(double odenenTutar) { this.odenenTutar = odenenTutar; }
}