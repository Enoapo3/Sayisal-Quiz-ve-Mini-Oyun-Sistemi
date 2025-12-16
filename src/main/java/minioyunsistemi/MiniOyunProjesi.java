package minioyunsistemi;

import java.util.Random;
import java.util.Scanner;

public class MiniOyunProjesi {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n=== JAVA PRACTICE PROJECT ===");
            System.out.println("1 - Toplama / Çıkarma Oyunu");
            System.out.println("2 - Sayı Tahmin Oyunu");
            System.out.println("3 - Basit Hesap Makinesi");
            System.out.println("4 - Yaş Kontrolü ve Ehliyet");
            System.out.println("5 - Karakter Analizi");
            System.out.println("6 - Çıkış");
            System.out.print("Seçiminizi girin: ");

            int menuSecimi = scanner.nextInt();

            switch (menuSecimi) {

                case 1:
                    toplamaCikarmaOyunu();
                    break;

                case 2:
                    sayiTahminOyunu();
                    break;

                case 3:
                    basitHesapMakinesi();
                    break;

                case 4:
                    yasVeEhliyetKontrolu();
                    break;

                case 5:
                    karakterAnalizi();
                    break;

                case 6:
                    System.out.println("\nProgramdan çıkılıyor...");
                    System.out.println("Görüşürüz 👋");
                    return;

                default:
                    System.out.println("Geçersiz seçim! Tekrar deneyin.");
            }
        }
    }

    // ------------------------------------------------
    // 1) TOPLAMA / ÇIKARMA OYUNU
    // ------------------------------------------------
    static void toplamaCikarmaOyunu() {

        Random random = new Random();
        int dogruSayisi = 0;

        for (int soruNo = 1; soruNo <= 5; soruNo++) {

            int sayi1 = random.nextInt(10) + 1;
            int sayi2 = random.nextInt(10) + 1;

            boolean toplamaMi = random.nextBoolean();
            int dogruCevap;

            if (toplamaMi) {
                System.out.print("Soru " + soruNo + ": " + sayi1 + " + " + sayi2 + " = ");
                dogruCevap = sayi1 + sayi2;
            } else {
                System.out.print("Soru " + soruNo + ": " + sayi1 + " - " + sayi2 + " = ");
                dogruCevap = sayi1 - sayi2;
            }

            int kullaniciCevabi = scanner.nextInt();

            if (kullaniciCevabi == dogruCevap) {
                System.out.println("Doğru ✔");
                dogruSayisi++;
            } else {
                System.out.println("Yanlış ❌ Doğru cevap: " + dogruCevap);
            }

            System.out.println();
        }

        System.out.println("Toplam doğru sayınız: " + dogruSayisi);
    }

    // ------------------------------------------------
    // 2) SAYI TAHMİN OYUNU
    // ------------------------------------------------
    static void sayiTahminOyunu() {

        Random random = new Random();
        int tutulanSayi = random.nextInt(100) + 1;
        int kalanHak = 7;

        System.out.println("\n1-100 arasında bir sayı tuttum.");

        while (kalanHak > 0) {

            System.out.print("Tahmininizi girin (" + kalanHak + " hak): ");
            int tahmin = scanner.nextInt();

            if (tahmin < 1 || tahmin > 100) {
                System.out.println("Geçersiz giriş! 1-100 arası girin.");
                continue;
            }

            kalanHak--;

            if (tahmin == tutulanSayi) {
                System.out.println("Tebrikler 🎉 Doğru bildiniz!");
                break;
            }

            if (tahmin < tutulanSayi) {
                System.out.println("Daha BÜYÜK bir sayı deneyin.");
            } else {
                System.out.println("Daha KÜÇÜK bir sayı deneyin.");
            }

            if (kalanHak == 0) {
                System.out.println("Hakkınız bitti. Doğru sayı: " + tutulanSayi);
            }
        }
    }

    // ------------------------------------------------
    // 3) BASİT HESAP MAKİNESİ
    // ------------------------------------------------
    static void basitHesapMakinesi() {

        System.out.print("İşlem seçin (+ - * /): ");
        char islem = scanner.next().charAt(0);

        System.out.print("Birinci sayıyı girin: ");
        double sayi1 = scanner.nextDouble();

        System.out.print("İkinci sayıyı girin: ");
        double sayi2 = scanner.nextDouble();

        double sonuc = 0;
        boolean gecerliIslem = true;

        switch (islem) {

            case '+':
                sonuc = sayi1 + sayi2;
                break;

            case '-':
                sonuc = sayi1 - sayi2;
                break;

            case '*':
                sonuc = sayi1 * sayi2;
                break;

            case '/':
                if (sayi2 == 0) {
                    System.out.println("Hata: 0'a bölme yapılamaz!");
                    gecerliIslem = false;
                } else {
                    sonuc = sayi1 / sayi2;
                }
                break;

            default:
                System.out.println("Geçersiz işlem girdiniz!");
                gecerliIslem = false;
        }

        if (gecerliIslem) {
            System.out.println("Sonuç: " + sonuc);
        }
    }

    // ------------------------------------------------
    // 4) YAŞ VE EHLİYET KONTROLÜ
    // ------------------------------------------------
    static void yasVeEhliyetKontrolu() {

        System.out.print("Yaşınızı girin: ");
        int yas = scanner.nextInt();

        if (yas < 18) {
            System.out.println("Ehliyet alamazsınız.");
        } else if (yas <= 60) {
            System.out.println("Ehliyet alabilirsiniz.");
        } else {
            System.out.println("Doktor raporu gereklidir.");
        }
    }

    // ------------------------------------------------
    // 5) KARAKTER ANALİZİ
    // ------------------------------------------------
    static void karakterAnalizi() {

        System.out.print("Bir karakter girin: ");
        char karakter = scanner.next().charAt(0);

        if (karakter >= '0' && karakter <= '9') {
            System.out.println("Sayı karakter girdiniz.");
        } else if (karakter >= 'A' && karakter <= 'Z') {
            System.out.println("Büyük harf girdiniz.");
        } else if (karakter >= 'a' && karakter <= 'z') {
            System.out.println("Küçük harf girdiniz.");
        } else {
            System.out.println("Özel karakter girdiniz.");
        }
    }
}

