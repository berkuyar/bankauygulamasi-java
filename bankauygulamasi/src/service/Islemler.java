package service;

import DAO.HesapDAO;
import DAO.IslemGecmisiDAO;
import model.Hesap;
import model.IslemGecmisi;

import java.time.LocalDateTime;

public class Islemler {
    private HesapDAO hesapDAO;
    private IslemGecmisiDAO islemGecmisiDAO;

    public Islemler(HesapDAO hesapDAO, IslemGecmisiDAO islemGecmisiDAO) {
        this.hesapDAO = hesapDAO;
        this.islemGecmisiDAO = islemGecmisiDAO;
    }
    public boolean paraYatir(int hesapNo, double miktar){

        if(miktar <= 0){
            System.out.println("Yatırılacak miktar 0 da nbüyük olmalıdır.");
            return false;
        }
        Hesap hesap = hesapDAO.hesapGetir(hesapNo);
        if(hesap == null){
            System.out.println("Hata: Hesap bulunamadı");
            return false;
        }
        double yeniBakiye = hesap.getBakiye() + miktar;
        hesap.setBakiye(yeniBakiye);

        IslemGecmisi islemGecmisi = new IslemGecmisi();
        islemGecmisi.setIslemTuru("Para Yatırma");
        islemGecmisi.setMiktar(miktar);
        islemGecmisi.setHesap(hesap);
        islemGecmisi.setNeZaman(LocalDateTime.now());
        islemGecmisiDAO.islemEkle(islemGecmisi);
        System.out.println("Para yatırma başarılı! Yeni bakiye: " + yeniBakiye + " TL");
        return true;
    }

    public boolean paraCek(int hesapNo, double miktar){
        if(miktar <= 0){
            System.out.println("Çekilecek miktar 0 dan büyük olmalıdır.");
            return false;
        }
        Hesap hesap = hesapDAO.hesapGetir(hesapNo);
        if(hesap == null){
            System.out.println("Hata: Hesap bulunamadı.");
            return false;
        }
        if(hesap.getBakiye() < miktar){
            System.out.println("Hata: Hesabınızda yeterli bakiye yok.");
            return false;
        }
        double yeniBakiye = hesap.getBakiye() - miktar;
        hesap.setBakiye(yeniBakiye);

        IslemGecmisi islem = new IslemGecmisi();
        islem.setIslemTuru("Para çekme");
        islem.setHesap(hesap);
        islem.setMiktar(miktar);
        islem.setNeZaman(LocalDateTime.now());
        islemGecmisiDAO.islemEkle(islem);
        System.out.println("Para çekme başarılı! Yeni bakiye: " + yeniBakiye + " TL");
        return true;
    }
    public boolean havaleYap(int aliciHesapNo, int gondericiHesapNo, double miktar){
        if(miktar <= 0 ){
            System.out.println("Hata: Miktar 0 dan büyük olmalıdır.");
            return false;
        }
        Hesap hesap = hesapDAO.hesapGetir(aliciHesapNo);
        if(hesap == null){
            System.out.println("Hata : Alıcı hesabı bulunmuyor");
            return false;
        }
        Hesap hesap1 = hesapDAO.hesapGetir(gondericiHesapNo);
        if(hesap1 == null) {
            System.out.println("Hata: Gönderici hesabı bulunmuyor");
            return false;
        }
        if(hesap1.getBakiye() < miktar) {
            System.out.println("Hata: Gönderici hesabında yeterli bakiye yok.");
            return false;
        }

        double gondericiYeniBakiye = hesap1.getBakiye() - miktar;
        double aliciYeniBakiye = hesap.getBakiye() + miktar;

        hesap.setBakiye(aliciYeniBakiye);
        hesap1.setBakiye(gondericiYeniBakiye);

        IslemGecmisi islem1 = new IslemGecmisi();
        islem1.setIslemTuru("Havale - Gönderici");
        islem1.setHesap(hesap1);
        islem1.setMiktar(miktar);
        islem1.setNeZaman(LocalDateTime.now());

        IslemGecmisi islem2 = new IslemGecmisi();
        islem2.setIslemTuru("Havale - Alıcı");
        islem2.setMiktar(miktar);
        islem2.setHesap(hesap);
        islem2.setNeZaman(LocalDateTime.now());

        islemGecmisiDAO.islemEkle(islem1);
        islemGecmisiDAO.islemEkle(islem2);

        System.out.println("Transfer başarıyla gerçekleşti.");
        return true;
    }

}
