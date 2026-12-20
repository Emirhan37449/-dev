public class Main {
    public static void main(String[] args) {
        Ders beden = new Ders("Beden", "Yılmaz Yavuz");
        Ders bilisim = new Ders("Bilişim", "Özgür Demir");
        Ders edebiyat = new Ders("Edebiyat", "Mustafa Tekin");
        Ders ingilizceMC = new Ders("İngilizce", "Erman Çekinmez");
        Ders ingilizceRWR = new Ders("İngilizce", "Ertan Yıldız");
        Ders ingilizceSL = new Ders("İngilizce", "Fatma Kaplan");
        Ders ingilizceSL2 = new Ders("İngilizce", "Fatma Kaplan");
        Ders matematik = new Ders("Matematik", "Harun Yavuz");
        Ders resim = new Ders("Resim", "Aysel Çalışkan, Sevil Erkaya");
        Ders yabanciDil = new Ders("Yabancı Dil", "Şeyda Köse");
        Ders rehberlik = new Ders("Rehberlik", "Erman Çekinmez");
        String[] normalSaatler = {
                "08:30-09:10", "09:20-10:00", "10:10-10:50", "11:00-11:40",
                "11:50-12:30", "13:15-13:55", "14:05-14:45", "14:55-15:35"
        };
        String[] cumaSaatleri = {
                "08:30-09:10", "09:20-10:00", "10:05-10:45", "10:50-11:30",
                "11:35-12:15", "12:20-13:00", "14:05-14:45", "14:55-15:35"
        };

        Gun pazartesi = new Gun("Pazartesi", new Ders[]{
                beden, beden, ingilizceSL, ingilizceSL,
                ingilizceRWR, ingilizceRWR, yabanciDil, yabanciDil
        }, normalSaatler);

        Gun sali = new Gun("Salı", new Ders[]{
                ingilizceMC, ingilizceMC, yabanciDil, yabanciDil,
                bilisim, bilisim, ingilizceSL2, ingilizceSL2
        }, normalSaatler);

        Gun carsamba = new Gun("Çarşamba", new Ders[]{
                ingilizceSL, ingilizceSL, resim, resim,
                rehberlik, ingilizceMC, ingilizceMC, ingilizceMC
        }, normalSaatler);

        Gun persembe = new Gun("Perşembe", new Ders[]{
                bilisim, bilisim, matematik, ingilizceMC,
                ingilizceMC, ingilizceMC, edebiyat, edebiyat
        }, normalSaatler);

        Gun cuma = new Gun("Cuma", new Ders[]{
                edebiyat, edebiyat, ingilizceRWR, ingilizceRWR,
                ingilizceMC, ingilizceMC, matematik, matematik
        }, cumaSaatleri);

        Gun[] hafta = {pazartesi, sali, carsamba, persembe, cuma};
        for (Gun gun : hafta) {
            gun.yazdir();
        }
    }
}