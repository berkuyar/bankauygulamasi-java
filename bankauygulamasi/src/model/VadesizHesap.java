package model;

import java.time.LocalDate;

public class VadesizHesap extends Hesap{
    public VadesizHesap(int hesapNo, double bakiye, Musteri musteri, LocalDate acilisTarihi) {
        super(hesapNo, bakiye, musteri, acilisTarihi);
    }
}
