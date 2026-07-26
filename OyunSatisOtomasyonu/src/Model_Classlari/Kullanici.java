package Model_Classlari;

public class Kullanici {
   private int id;
    private String adSoyad;
    private String email;
    private String sifre;
    private double bakiye;
    private int rol;

   
    public Kullanici() {
    }

   
    public Kullanici(int id, String adSoyad, String email, String sifre, double bakiye, int rol) {
        this.id = id;
        this.adSoyad = adSoyad;
        this.email = email;
        this.sifre = sifre;
        this.bakiye = bakiye;
        this.rol = rol;
    }

   
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAdSoyad() { return adSoyad; }
    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    public double getBakiye() { return bakiye; }
    public void setBakiye(double bakiye) { this.bakiye = bakiye; }

    public int getRol() { return rol; }
    public void setRol(int rol) { this.rol = rol; }
} 

