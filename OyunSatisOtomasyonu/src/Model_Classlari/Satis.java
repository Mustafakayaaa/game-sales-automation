package Model_Classlari;

public class Satis {
    private int id;
    private int kullaniciId;
    private int oyunId;
    private String satinAlmaTarihi;
    private double odenenTutar;

    
    public Satis() {
    }
    public Satis(int id, int kullaniciId, int oyunId, String satinAlmaTarihi, double odenenTutar) {
        this.id = id;
        this.kullaniciId = kullaniciId;
        this.oyunId = oyunId;
        this.satinAlmaTarihi = satinAlmaTarihi;
        this.odenenTutar = odenenTutar;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getKullaniciId() { return kullaniciId; }
    public void setKullaniciId(int kullaniciId) { this.kullaniciId = kullaniciId; }

    public int getOyunId() { return oyunId; }
    public void setOyunId(int oyunId) { this.oyunId = oyunId; }

    public String getSatinAlmaTarihi() { return satinAlmaTarihi; }
    public void setSatinAlmaTarihi(String satinAlmaTarihi) { this.satinAlmaTarihi = satinAlmaTarihi; }

    public double getOdenenTutar() { return odenenTutar; }
    public void setOdenenTutar(double odenenTutar) { this.odenenTutar = odenenTutar; }
}
