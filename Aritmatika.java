public class Aritmatika {

    // non-static
    public void hitungPenjumlahan(int a, int b){
        int nilai = a + b;
        System.out.println("nilai penjumlahan adalah : " + nilai);

        // memanggil method static
        hitungPerkalian(a, b);
    }

    // static
    public static void hitungPerkalian(int a, int b){
        int nilai = a * b;
        System.out.println("nilai perkalian adalah : " + nilai);
    }

    // static
    public static void hitungPengurangan(int a, int b){
        int nilai = a - b;
        System.out.println("nilai pengurangan adalah : " + nilai);
    }

    // non-static (no 6)
    public double hitungPembagian(String nil1, String nil2){
        int a = Integer.parseInt(nil1);
        int b = Integer.parseInt(nil2);
        return (double) a / b;
    }
}