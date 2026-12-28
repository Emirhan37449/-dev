import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<hesap> hesaplar = new ArrayList<>();
        ArrayList<String> gecmis = new ArrayList<>();
        while (true) {
            System.out.println("======== BANKA SİSTEMİ ========\n1 - Hesap Oluştur\n2 - Hesapları Listele\n3 - Para Yatır\n4 - Para Çek\n5 - Para Aktar\n6 - Hesap Ara\n7 - İşlem Geçmişi\n0 - Çıkış");
            int cevp = scan.nextInt();
            scan.nextLine();

            if (cevp == 1) {
                System.out.println("adın?");
                String ad = scan.nextLine();
                System.out.println("numaran?");
                int num = scan.nextInt();
                scan.nextLine();

                boolean varmi = false;
                for (hesap h : hesaplar) {
                    if (h.numara == num) {
                        varmi = true;
                    }
                }

                if (varmi) {
                    System.out.println("Bu hesap numarası zaten kullanılıyor");
                } else {
                    System.out.println("bakiye?");
                    int baki = scan.nextInt();
                    scan.nextLine();
                    if (baki <= 0) {
                        System.out.println("Başlangıç bakiyesi sıfırdan büyük olmalı");
                    } else {
                        System.out.println("durumu?");
                        String dur = scan.nextLine();
                        hesap hesp = new hesap(ad, num, baki, dur);
                        hesaplar.add(hesp);
                        System.out.println("Hesap oluşturuldu");
                    }
                }

            } else if (cevp == 2) {
                if (hesaplar.isEmpty()) {
                    System.out.println("Henüz hesap yok");
                } else {
                    for (hesap h : hesaplar) {
                        System.out.println("Ad: " + h.ad);
                        System.out.println("Hesap numarası: " + h.numara);
                        System.out.println("Bakiye: " + h.bakiye);
                        System.out.println("Durum: " + h.durum);
                    }
                }

            } else if (cevp == 3) {
                System.out.println("Hesap numarası:");
                int arananNumara = scan.nextInt();
                scan.nextLine();
                hesap hedef = null;
                for (hesap h : hesaplar) {
                    if (h.numara == arananNumara) {
                        hedef = h;
                    }
                }

                if (hedef == null) {
                    System.out.println("Hesap bulunamadı");
                } else if (!hedef.durum.equalsIgnoreCase("aktif")) {
                    System.out.println("Hesap aktif değil para yatırılamaz");
                } else {
                    System.out.println("Yatırılacak tutar");
                    int tutar = scan.nextInt();
                    scan.nextLine();
                    if (tutar <= 0) {
                        System.out.println("Tutar sıfırdan büyük olmalı");
                    } else {
                        hedef.bakiye = hedef.bakiye + tutar;
                        gecmis.add("Para yatırma | Hesap: " + arananNumara
                                + " | Tutar: " + tutar
                                + " | Yeni bakiye: " + hedef.bakiye);
                        System.out.println("Para yatırıldı. Yeni bakiye: " + hedef.bakiye);
                    }
                }

            } else if (cevp == 4) {
                System.out.println("Hesap numarası?");
                int num = scan.nextInt();
                scan.nextLine();
                hesap hedef = null;
                for (hesap h : hesaplar) {
                    if (h.numara == num) {
                        hedef = h;
                    }
                }

                if (hedef == null) {
                    System.out.println("Hesap bulunamadı");
                } else if (!hedef.durum.equalsIgnoreCase("aktif")) {
                    System.out.println("Hesap aktif değil");
                } else {
                    System.out.println("Çekilecek tutar?");
                    int tutar = scan.nextInt();
                    scan.nextLine();
                    if (tutar <= 0) {
                        System.out.println("Tutar sıfırdan büyük olmalı");
                    } else if (tutar > hedef.bakiye) {
                        System.out.println("Yetersiz bakiye");
                    } else {
                        hedef.bakiye = hedef.bakiye - tutar;
                        gecmis.add("Para çekme | Hesap: " + num
                                + " | Tutar: " + tutar
                                + " | Yeni bakiye: " + hedef.bakiye);
                        System.out.println("Yeni bakiye: " + hedef.bakiye);
                    }
                }

            } else if (cevp == 5) {
                System.out.println("Gönderen hesap numarası?");
                int gonderenno = scan.nextInt();
                System.out.println("Alıcı hesap numarası?");
                int aliciNo = scan.nextInt();
                scan.nextLine();
                hesap gonderen = null;
                hesap alici = null;
                for (hesap h : hesaplar) {
                    if (h.numara == gonderenno) {
                        gonderen = h;
                    }
                    if (h.numara == aliciNo) {
                        alici = h;
                    }
                }

                if (gonderen == null || alici == null) {
                    System.out.println("Hesaplardan biri bulunamadı");
                } else if (gonderenno == aliciNo) {
                    System.out.println("Aynı hesaba para aktarılamaz");
                } else if (!gonderen.durum.equalsIgnoreCase("aktif")
                        || !alici.durum.equalsIgnoreCase("aktif")) {
                    System.out.println("İki hesap da aktif olmalı");
                } else {
                    System.out.println("Aktarılacak tutar?");
                    int tutar = scan.nextInt();
                    scan.nextLine();
                    if (tutar <= 0) {
                        System.out.println("Tutar sıfırdan büyük olmalı.");
                    } else if (tutar > gonderen.bakiye) {
                        System.out.println("Gönderen hesapta yeterli bakiye yok.");
                    } else {
                        gonderen.bakiye = gonderen.bakiye - tutar;
                        alici.bakiye = alici.bakiye + tutar;
                        gecmis.add("Para aktarımı | Gönderen: " + gonderenno
                                + " | Alıcı: " + aliciNo
                                + " | Tutar: " + tutar);
                        System.out.println("Para aktarıldı.");
                    }
                }

            } else if (cevp == 6) {
                System.out.println("Aranacak hesap numarası?");
                int num = scan.nextInt();
                scan.nextLine();
                hesap hedef = null;
                for (hesap h : hesaplar) {
                    if (h.numara == num) {
                        hedef = h;
                    }
                }

                if (hedef == null) {
                    System.out.println("Bu numaraya ait hesap bulunamadı");
                } else {
                    System.out.println("Hesap bulundu:");
                    System.out.println("Ad: " + hedef.ad);
                    System.out.println("Hesap numarası: " + hedef.numara);
                    System.out.println("Bakiye: " + hedef.bakiye);
                    System.out.println("Durum: " + hedef.durum);
                }

            } else if (cevp == 7) {
                if (gecmis.isEmpty()) {
                    System.out.println("Henüz işlem yapılmadı");
                } else {
                    for (String islem : gecmis) {
                        System.out.println(islem);
                    }
                }

            } else if (cevp == 0) {
                System.out.println("Çıkış yapılıyor");
                break;
            } else {
                System.out.println("Geçersiz seçim");
            }
        }
        scan.close();
    }
}