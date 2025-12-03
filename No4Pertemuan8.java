package no4pertemuan8;
public class No4Pertemuan8 {
    
     public static class Barang {
        private double hargaBarang;
        private int jumlahBarang;
        private double diskon; 
        private double totalHarga;
        
        public Barang(double hargaBarang, int jumlahBarang, double diskon) {
            this.hargaBarang = hargaBarang;
            this.jumlahBarang = jumlahBarang;
            this.diskon = diskon;
            hitungTotalHarga();
        }
        
        private void hitungTotalHarga() {
            double subTotal = this.hargaBarang * this.jumlahBarang;
          
            double potongan = subTotal * this.diskon;
         
            this.totalHarga = subTotal - potongan;
        }

        public String getDetail() {
            return String.format("Harga: Rp %.0f, Jumlah: %d, Diskon: %.0f%%, Total Bayar: Rp %.0f",
                   this.hargaBarang, 
                   this.jumlahBarang, 
                   this.diskon * 100, 
                   this.totalHarga);
        }
    }
    

    public static void main(String[] args) {
        
        double harga = 80000; 
        int jumlah = 5;
        double diskon = 0.20;  
        Barang tShirt = new Barang(harga, jumlah, diskon);
        
        System.out.println("--- Detail Transaksi ---");
        System.out.println("Nama Barang: Kaos");
        System.out.println(tShirt.getDetail());
        
        System.out.println("\n--- Perhitungan ---");
        System.out.println("1. Sub Total (Harga x Jumlah): Rp " + (harga * jumlah));
        System.out.println("2. Potongan Diskon (20% dari 400.000): Rp " + (harga * jumlah * diskon));
        System.out.println("3. Total Bayar (Sub Total - Potongan): Rp " + (tShirt.totalHarga));
        
    }
    
}