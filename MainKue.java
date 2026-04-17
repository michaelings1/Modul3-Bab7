public class MainKue {
    public static void main(String[] args) {

        Kue[] kue = new Kue[20];

        for (int i = 0; i < 20; i++) {
            if (i % 2 == 0) {
                kue[i] = new KuePesanan("KuePesanan" + i, 20000, i + 1);
            } else {
                kue[i] = new KueJadi("KueJadi" + i, 10000, i + 2);
            }
        }

        double totalHarga = 0;

        double totalHargaPesanan = 0;
        double totalBerat = 0;

        double totalHargaJadi = 0;
        double totalJumlah = 0;

        Kue kueTermahal = kue[0];

        System.out.println("--- Semua Kue ---");

        for (Kue k : kue) {
            System.out.println(k);

            double harga = k.hitungHarga();
            totalHarga += harga;
            
            if (k instanceof KuePesanan) {
                KuePesanan pesanan = (KuePesanan) k;
                totalHargaPesanan += harga;
                totalBerat += pesanan.getBerat();
            } else if (k instanceof KueJadi) {
                KueJadi jadi = (KueJadi) k;
                totalHargaJadi += harga;
                totalJumlah += jadi.getJumlah();
            }
            
            if (harga > kueTermahal.hitungHarga()) {
                kueTermahal = k;
            }
        }   

        System.out.println("--- Total ---");
        System.out.println("Total Harga Semua Kue: " + totalHarga);

        System.out.println("-- KuePesanan ---");
        System.out.println("Total Harga: " + totalHargaPesanan);
        System.out.println("Total Berat: " + totalBerat);

        System.out.println("--- KueJadi ---");
        System.out.println("Total Harga: " + totalHargaJadi);
        System.out.println("Total Jumlah: " + totalJumlah);

        System.out.println("--- Kue Termahal ---");
        System.out.println(kueTermahal);
    }
}