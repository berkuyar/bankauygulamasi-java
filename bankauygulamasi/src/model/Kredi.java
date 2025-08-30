package model;

import java.time.LocalDate;

public class Kredi {

    private String id;
    private double krediTutari;
    private int taksitSayisi;
    private double aylikOdeme;
    private Musteri musteri;
    private LocalDate cekilmeTarihi;

    public Kredi() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getKrediTutari() {
        return krediTutari;
    }

    public void setKrediTutari(double krediTutari) {
        this.krediTutari = krediTutari;
    }

    public int getTaksitSayisi() {
        return taksitSayisi;
    }

    public void setTaksitSayisi(int taksitSayisi) {
        this.taksitSayisi = taksitSayisi;
    }

    public double getAylikOdeme() {
        return aylikOdeme;
    }

    public void setAylikOdeme(double aylikOdeme) {
        this.aylikOdeme = aylikOdeme;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public void setMusteri(Musteri musteri) {
        this.musteri = musteri;
    }

    public LocalDate getCekilmeTarihi() {
        return cekilmeTarihi;
    }

    public void setCekilmeTarihi(LocalDate cekilmeTarihi) {
        this.cekilmeTarihi = cekilmeTarihi;
    }

    public Kredi(String id, double krediTutari, int taksitSayisi, double aylikOdeme, Musteri musteri, LocalDate cekilmeTarihi) {
        this.id = id;
        this.krediTutari = krediTutari;
        this.taksitSayisi = taksitSayisi;
        this.aylikOdeme = aylikOdeme;
        this.musteri = musteri;
        this.cekilmeTarihi = cekilmeTarihi;
    }
}
