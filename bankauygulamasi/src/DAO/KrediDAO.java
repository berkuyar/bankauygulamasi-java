package DAO;

import model.Kredi;

import java.util.ArrayList;
import java.util.List;

public class KrediDAO {
    private List<Kredi> krediListesi;
    private String nextId = "K001";

    public KrediDAO() {
        this.krediListesi = new ArrayList<>();
    }

    public void krediEkle(Kredi kredi) {
        kredi.setId(nextId);
        nextId = "K" + String.format("%03d", Integer.parseInt(nextId.substring(1)) + 1);
        krediListesi.add(kredi);
    }

    public Kredi krediGetir(String id) {
        for (Kredi k : krediListesi) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    public List<Kredi> tumKredileriGetir() {
        return new ArrayList<>(krediListesi);
    }

    public boolean krediSil(String id) {
        for (int i = krediListesi.size() - 1; i >= 0; i--) {
            if (krediListesi.get(i).getId().equals(id)) {
                krediListesi.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Kredi> musteriKredileriGetir(int musteriId) {
        List<Kredi> sonuc = new ArrayList<>();
        for (Kredi k : krediListesi) {
            if (k.getMusteri().getId() == musteriId) {
                sonuc.add(k);
            }
        }
        return sonuc;
    }
}