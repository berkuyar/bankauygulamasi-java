package model;

import java.time.LocalDate;

public class VadeliHesap extends Hesap{
    private LocalDate vadeTarihi;
    private double faizOrani;

    public VadeliHesap(int hesapNo, double bakiye, Musteri musteri, LocalDate acilisTarihi, LocalDate vadeTarihi, double faizOrani) {
        super(hesapNo, bakiye, musteri, acilisTarihi);
        this.vadeTarihi = vadeTarihi;
        this.faizOrani = faizOrani;
    }
  }

