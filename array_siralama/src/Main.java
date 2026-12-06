public class Main {
    public static void main(String[] args) {
        int[] s={5, 87, 3, 99, 101, 67, 9, 33, 64, 13};
        for (int tur=0; tur < s.length - 1; tur++){
            for(int i = 0; i < s.length - 1 - tur; i++){
                if (s[i]>s[i+1]){
                    int gecici=s[i];
                    s[i]=s[i+1];
                    s[i+1]=gecici;
                }
            }
        }
        for(int sayi:s) {
            System.out.println(sayi + "");
        }
    }
}