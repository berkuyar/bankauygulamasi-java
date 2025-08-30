package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class IslemGecmisi {
    private String id;
    private String islemTuru;
    private double miktar;
    private Hesap hesap;
    private LocalDateTime neZaman;

    public IslemGecmisi() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIslemTuru() {
        return islemTuru;
    }

    public void setIslemTuru(String islemTuru) {
        this.islemTuru = islemTuru;
    }

    public double getMiktar() {
        return miktar;
    }

    public void setMiktar(double miktar) {
        this.miktar = miktar;
    }

    public Hesap getHesap() {
        return hesap;
    }

    public void setHesap(Hesap hesap) {
        this.hesap = hesap;
    }

    public LocalDateTime getNeZaman() {
        return neZaman;
    }

    public void setNeZaman(LocalDateTime neZaman) {
        this.neZaman = neZaman;
    }

    public IslemGecmisi(String id, String islemTuru, double miktar, Hesap hesap, LocalDateTime neZaman) {
        this.id = id;
        this.islemTuru = islemTuru;
        this.miktar = miktar;
        this.hesap = hesap;
        this.neZaman = neZaman;
    }
}
