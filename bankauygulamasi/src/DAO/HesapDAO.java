package DAO;

import model.Hesap;

import java.util.ArrayList;
import java.util.List;

public class HesapDAO {

    private List<Hesap> hesapListesi;
    private int nextHesapNo = 1;

    public HesapDAO(){
        this.hesapListesi = new ArrayList<>();
    }

    public void hesapEkle(Hesap hesap){
        hesap.setHesapNo(nextHesapNo);
        nextHesapNo++;
        hesapListesi.add(hesap);
    }
    public Hesap hesapGetir(int hesapNo){
        for(Hesap h : hesapListesi){
            if(h.getHesapNo() == hesapNo){
                return h;
            }
        }
        return null;
    }
    public List<Hesap> tumHesaplariGetir(){
        return new ArrayList<>(hesapListesi);
    }
    public boolean hesapSil(int hesapNo){

        for(int i = hesapListesi.size() - 1; i >= 0; i--){

            if(hesapListesi.get(i).getHesapNo() == hesapNo){
                hesapListesi.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Hesap> musteriHesaplariGetir(int musteriId){
        List<Hesap> hesaps  = new ArrayList<>();
        for(Hesap hesap : hesapListesi){
            if (hesap.getMusteri().getId() == musteriId){
                hesaps.add(hesap);
            }
        }
        return hesaps;
    }

}
