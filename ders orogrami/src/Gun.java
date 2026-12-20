public class Gun {
    public String ad;
    public Ders[] dersler;
    public String[] saatler;
    public Gun(String ad, Ders[] dersler, String[] saatler) {
        this.ad = ad;
        this.dersler = dersler;
        this.saatler = saatler;
    }

    public void yazdir() {
        System.out.println("\n" + ad);
        for (int i = 0; i < dersler.length; i++) {
            System.out.println((i + 1) + ". ders (" + saatler[i] + "): "
                    + dersler[i].ad + " - " + dersler[i].ogretmen);
        }
    }
}