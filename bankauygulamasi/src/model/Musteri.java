package model;

public class Musteri {

    private int id;
    private String ad;
    private String soyad;
    private Long telefon;
    private Long tckimlik;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public Long getTelefon() {
        return telefon;
    }

    public void setTelefon(Long telefon) {
        this.telefon = telefon;
    }

    public Long getTckimlik() {
        return tckimlik;
    }

    public void setTckimlik(Long tckimlik) {
        this.tckimlik = tckimlik;
    }

    public Musteri(int id, String ad, String soyad, Long telefon, Long tckimlik) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.telefon = telefon;
        this.tckimlik = tckimlik;
    }
}
