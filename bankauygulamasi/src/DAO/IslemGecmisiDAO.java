package DAO;

import model.IslemGecmisi;

import java.util.ArrayList;
import java.util.List;

public class IslemGecmisiDAO {
    private List<IslemGecmisi> islemListesi;
    private String nextId = "I001";

    public IslemGecmisiDAO() {
        this.islemListesi = new ArrayList<>();
    }

    public void islemEkle(IslemGecmisi islem) {
        islem.setId(nextId);
        nextId = "I" + String.format("%03d", Integer.parseInt(nextId.substring(1)) + 1);
        islemListesi.add(islem);
    }

    public IslemGecmisi islemGetir(String id) {
        for (IslemGecmisi i : islemListesi) {
            if (i.getId().equals(id)) {
                return i;
            }
        }
        return null;
    }

    public List<IslemGecmisi> tumIslemleriGetir() {
        return new ArrayList<>(islemListesi);
    }

    public List<IslemGecmisi> hesapIslemleriGetir(int hesapNo) {
        List<IslemGecmisi> sonuc = new ArrayList<>();
        for (IslemGecmisi i : islemListesi) {
            if (i.getHesap().getHesapNo() == hesapNo) {
                sonuc.add(i);
            }
        }
        return sonuc;
    }
}