package Model_Classlari;

public class Oyun {
    private int id;
    private String oyunAdi;
    private String kategori;
    private double fiyat;
    private int stok;

    
    public Oyun() {
    }

    
    public Oyun(int id, String oyunAdi, String kategori, double fiyat, int stok) {
        this.id = id;
        this.oyunAdi = oyunAdi;
        this.kategori = kategori;
        this.fiyat = fiyat;
        this.stok = stok;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getOyunAdi() { return oyunAdi; }
    public void setOyunAdi(String oyunAdi) { this.oyunAdi = oyunAdi; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public double getFiyat() { return fiyat; }
    public void setFiyat(double fiyat) { this.fiyat = fiyat; }

    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
}