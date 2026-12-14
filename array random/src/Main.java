import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] s = new int[20];

        for (int i = 0; i < s.length; i++) {
            s[i] = rand.nextInt(1000);
        }

        sirala(s);

        for (int sayi : s) {
            System.out.println(sayi);
        }
    }

    public static void sirala(int[] s) {
        for (int tur = 0; tur < s.length - 1; tur++) {
            for (int i = 0; i < s.length - 1 - tur; i++) {
                if (s[i] > s[i + 1]) {
                    int gecici = s[i];
                    s[i] = s[i + 1];
                    s[i + 1] = gecici;
                }
            }
        }
    }
}