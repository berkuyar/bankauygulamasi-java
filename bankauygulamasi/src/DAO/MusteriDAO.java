package DAO;

import model.Musteri;

import java.util.ArrayList;
import java.util.List;

public class MusteriDAO {
    private List<Musteri> musteriListesi;
     private int nextId = 1;

     public MusteriDAO(){
         this.musteriListesi = new ArrayList<>();
     }

     public void musteriEkle(Musteri musteri){
         musteri.setId(nextId);
         nextId++;
         musteriListesi.add(musteri);
     }
     public Musteri musteriGetir(int id){
         for(Musteri m : musteriListesi){
             if(m.getId() == id){
                 return m;
             }
         }
         return null;
     }
     public List<Musteri> tumMusterileriGetir(){
         return new ArrayList<>(musteriListesi);
     }
     public boolean musteriSil(int id){
         for(int i = musteriListesi.size() - 1; i >= 0; i--){

             if(musteriListesi.get(i).getId() == id){
                 musteriListesi.remove(i);
                 return true;
             }
         }
         return false;
     }

}
