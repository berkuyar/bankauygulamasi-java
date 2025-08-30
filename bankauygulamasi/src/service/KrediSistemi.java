package service;

import DAO.KrediDAO;
import DAO.MusteriDAO;
import model.IslemGecmisi;
import model.Kredi;
import model.Musteri;

import java.time.LocalDate;

public class KrediSistemi {

    private KrediDAO krediDAO;
    private MusteriDAO musteriDAO;

    public KrediSistemi(KrediDAO krediDAO, MusteriDAO musteriDAO) {
        this.krediDAO = krediDAO;
        this.musteriDAO = musteriDAO;
    }

    public boolean krediBasvurusu(int musteriId, double krediTutari, int taksitSayisi){
        Musteri musteri = musteriDAO.musteriGetir(musteriId);
        if(musteri == null){
            System.out.println("Müşteri bulunamadı");
            return false;
        }
        if(krediTutari < 0){
            System.out.println("Kredi tutarı mantıksız");
            return false;
        }
        if(taksitSayisi <= 0 || taksitSayisi > 60){
            System.out.println("Taksit sayısı geçersiz.");
            return false;
        }
        double aylikOdeme = krediTutari / taksitSayisi;

        Kredi kredi = new Kredi();
        kredi.setAylikOdeme(aylikOdeme);
         kredi.setKrediTutari(krediTutari);
         kredi.setTaksitSayisi(taksitSayisi);
         kredi.setMusteri(musteri);
         kredi.setCekilmeTarihi(LocalDate.now());
        krediDAO.krediEkle(kredi);
        System.out.println("Kredi kaydedildi");
        return true;


    }
    public boolean krediOde(String krediId, double odemeTutari){
        Kredi kredi = krediDAO.krediGetir(krediId);
        if(kredi == null){
            System.out.println("Kredi bulunmuyor");
            return false;
        }
        if(odemeTutari <= 0){
            System.out.println("Ödeme tutarı hatalı");
            return false;
        }
        if(odemeTutari < kredi.getAylikOdeme() + 100 || odemeTutari > kredi.getAylikOdeme() - 100){
            System.out.println("Ödeme tutarı yanlış");
            return false;
        }
          double krediTutari = kredi.getKrediTutari() - odemeTutari;
        kredi.setKrediTutari(krediTutari);
         krediDAO.krediEkle(kredi);
        System.out.println("Başarıyla ödendi");
        return true;
    }
}
