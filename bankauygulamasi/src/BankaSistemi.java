import DAO.HesapDAO;
import DAO.IslemGecmisiDAO;
import DAO.KrediDAO;
import DAO.MusteriDAO;
import model.Hesap;
import model.Kredi;
import model.Musteri;
import model.VadesizHesap;
import service.Islemler;
import service.KrediSistemi;

import java.time.LocalDate;
import java.util.Scanner;

public class BankaSistemi {
    private MusteriDAO musteriDAO;
    private HesapDAO hesapDAO;
    private KrediDAO krediDAO;
    private IslemGecmisiDAO islemGecmisiDAO;

    private Islemler islemler;
    private KrediSistemi krediSistemi;

    private Scanner scanner;

    public BankaSistemi() {
        // DAO'ları oluştur
        this.musteriDAO = new MusteriDAO();
        this.hesapDAO = new HesapDAO();
        this.krediDAO = new KrediDAO();
        this.islemGecmisiDAO = new IslemGecmisiDAO();


        this.islemler = new Islemler(hesapDAO, islemGecmisiDAO);
        this.krediSistemi = new KrediSistemi(krediDAO, musteriDAO);

        this.scanner = new Scanner(System.in);


        testVerisiEkle();
    }

    private void testVerisiEkle() {

        Musteri musteri1 = new Musteri(0, "Ali", "Veli", 5551234567L, 12345678901L);
        musteriDAO.musteriEkle(musteri1);

        // Test hesabı
        VadesizHesap hesap1 = new VadesizHesap(0, 10000.0, musteri1, LocalDate.now());
        hesapDAO.hesapEkle(hesap1);

        System.out.println("Test verisi eklendi: Müşteri ID=1, Hesap No=1, Bakiye=10000 TL");
    }

    public void calistir() {
        System.out.println("=== BANKA YÖNETİM SİSTEMİ ===");

        while (true) {
            anaMenuGoster();
            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1: hesapIslemleriMenu(); break;
                case 2: krediIslemleriMenu(); break;
                case 3: musteriIslemleriMenu(); break;
                case 0:
                    System.out.println("Çıkış yapılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim!");
            }

            System.out.println("\nDevam etmek için Enter'a basın...");
            scanner.nextLine();
        }
    }

    private void anaMenuGoster() {
        System.out.println("\n=== ANA MENÜ ===");
        System.out.println("1. Hesap İşlemleri");
        System.out.println("2. Kredi İşlemleri");
        System.out.println("3. Müşteri İşlemleri");
        System.out.println("0. Çıkış");
        System.out.print("Seçiminiz: ");
    }

    private void hesapIslemleriMenu() {
        while (true) {
            System.out.println("\n=== HESAP İŞLEMLERİ ===");
            System.out.println("1. Para Yatır");
            System.out.println("2. Para Çek");
            System.out.println("3. Havale Yap");
            System.out.println("4. Hesap Listele");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1: paraYatirMenu(); break;
                case 2: paraCekMenu(); break;
                case 3: havaleMenu(); break;
                case 4: hesapListeleMenu(); break;
                case 0: return;
                default: System.out.println("Geçersiz seçim!");
            }

            if (secim != 0) {
                System.out.println("\nDevam etmek için Enter'a basın...");
                scanner.nextLine();
            }
        }
    }

    private void krediIslemleriMenu() {
        while (true) {
            System.out.println("\n=== KREDİ İŞLEMLERİ ===");
            System.out.println("1. Kredi Başvurusu");
            System.out.println("2. Kredi Öde");
            System.out.println("3. Kredileri Listele");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1: krediBasvuruMenu(); break;
                case 2: krediOdeMenu(); break;
                case 3: krediListeleMenu(); break;
                case 0: return;
                default: System.out.println("Geçersiz seçim!");
            }

            if (secim != 0) {
                System.out.println("\nDevam etmek için Enter'a basın...");
                scanner.nextLine();
            }
        }
    }

    private void musteriIslemleriMenu() {
        while (true) {
            System.out.println("\n=== MÜŞTERİ İŞLEMLERİ ===");
            System.out.println("1. Müşteri Ekle");
            System.out.println("2. Müşterileri Listele");
            System.out.println("0. Ana Menüye Dön");
            System.out.print("Seçiminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1: musteriEkleMenu(); break;
                case 2: musteriListeleMenu(); break;
                case 0: return;
                default: System.out.println("Geçersiz seçim!");
            }

            if (secim != 0) {
                System.out.println("\nDevam etmek için Enter'a basın...");
                scanner.nextLine();
            }
        }
    }


    private void paraYatirMenu() {
        System.out.print("Hesap No: ");
        int hesapNo = scanner.nextInt();
        System.out.print("Miktar: ");
        double miktar = scanner.nextDouble();
        scanner.nextLine();

        islemler.paraYatir(hesapNo, miktar);
    }

    private void paraCekMenu() {
        System.out.print("Hesap No: ");
        int hesapNo = scanner.nextInt();
        System.out.print("Miktar: ");
        double miktar = scanner.nextDouble();
        scanner.nextLine();

        islemler.paraCek(hesapNo, miktar);
    }

    private void havaleMenu() {
        System.out.print("Gönderen Hesap No: ");
        int gonderenHesap = scanner.nextInt();
        System.out.print("Alıcı Hesap No: ");
        int aliciHesap = scanner.nextInt();
        System.out.print("Miktar: ");
        double miktar = scanner.nextDouble();
        scanner.nextLine();

        islemler.havaleYap(aliciHesap, gonderenHesap, miktar);
    }

    private void hesapListeleMenu() {
        System.out.println("\n=== HESAP LİSTESİ ===");
        for (Hesap hesap : hesapDAO.tumHesaplariGetir()) {
            System.out.println("Hesap No: " + hesap.getHesapNo() +
                    " | Müşteri: " + hesap.getMusteri().getAd() + " " + hesap.getMusteri().getSoyad() +
                    " | Bakiye: " + hesap.getBakiye() + " TL" +
                    " | Tür: " + hesap.getClass().getSimpleName());
        }
    }

    private void krediBasvuruMenu() {
        System.out.print("Müşteri ID: ");
        int musteriId = scanner.nextInt();
        System.out.print("Kredi Tutarı: ");
        double krediTutari = scanner.nextDouble();
        System.out.print("Taksit Sayısı: ");
        int taksitSayisi = scanner.nextInt();
        scanner.nextLine();

        krediSistemi.krediBasvurusu(musteriId, krediTutari, taksitSayisi);
    }

    private void krediOdeMenu() {
        System.out.print("Kredi ID: ");
        String krediId = scanner.nextLine();
        System.out.print("Ödeme Tutarı: ");
        double odemeTutari = scanner.nextDouble();
        scanner.nextLine();

        krediSistemi.krediOde(krediId, odemeTutari);
    }

    private void krediListeleMenu() {
        System.out.println("\n=== KREDİ LİSTESİ ===");
        for (Kredi kredi : krediDAO.tumKredileriGetir()) {
            System.out.println("Kredi ID: " + kredi.getId() +
                    " | Müşteri: " + kredi.getMusteri().getAd() + " " + kredi.getMusteri().getSoyad() +
                    " | Tutar: " + kredi.getKrediTutari() + " TL" +
                    " | Aylık Ödeme: " + kredi.getAylikOdeme() + " TL" +
                    " | Taksit: " + kredi.getTaksitSayisi());
        }
    }

    private void musteriEkleMenu() {
        System.out.print("Ad: ");
        String ad = scanner.nextLine();
        System.out.print("Soyad: ");
        String soyad = scanner.nextLine();
        System.out.print("Telefon: ");
        long telefon = scanner.nextLong();
        System.out.print("TC Kimlik: ");
        long tcKimlik = scanner.nextLong();
        scanner.nextLine();

        Musteri yeniMusteri = new Musteri(0, ad, soyad, telefon, tcKimlik);
        musteriDAO.musteriEkle(yeniMusteri);
        System.out.println("Müşteri eklendi: " + ad + " " + soyad);
    }

    private void musteriListeleMenu() {
        System.out.println("\n=== MÜŞTERİ LİSTESİ ===");
        for (Musteri musteri : musteriDAO.tumMusterileriGetir()) {
            System.out.println("ID: " + musteri.getId() +
                    " | " + musteri.getAd() + " " + musteri.getSoyad() +
                    " | Tel: " + musteri.getTelefon() +
                    " | TC: " + musteri.getTckimlik());
        }
    }

    public static void main(String[] args) {
        BankaSistemi sistem = new BankaSistemi();
        sistem.calistir();
    }
}