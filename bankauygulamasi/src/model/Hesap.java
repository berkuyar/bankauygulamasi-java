package model;

import java.time.LocalDate;

public abstract class Hesap {

    private int hesapNo;
    private double bakiye;
    private Musteri musteri;
    private LocalDate acilisTarihi;

    public int getHesapNo() {
        return hesapNo;
    }

    public void setHesapNo(int hesapNo) {
        this.hesapNo = hesapNo;
    }

    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public void setMusteri(Musteri musteri) {
        this.musteri = musteri;
    }

    public LocalDate getAcilisTarihi() {
        return acilisTarihi;
    }

    public void setAcilisTarihi(LocalDate acilisTarihi) {
        this.acilisTarihi = acilisTarihi;
    }

    public Hesap(int hesapNo, double bakiye, Musteri musteri, LocalDate acilisTarihi) {
        this.hesapNo = hesapNo;
        this.bakiye = bakiye;
        this.musteri = musteri;
        this.acilisTarihi = acilisTarihi;
    }
}
