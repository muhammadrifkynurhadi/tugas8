package tugas2pertemuan8;
public class Tugas2Pertemuan8 {
     static class Pangkat {
         
        private int basis;
        private int eksponen;

        public Pangkat(int basis, int eksponen) {
            this.basis = basis;
            this.eksponen = eksponen;
        }
        
        public long hitungPangkat() {
            if (this.eksponen < 0) {
                System.out.println(" Eksponentidak boleh negatif.");
                return 0; 
            }
            if (this.eksponen == 0) {
                return 1;
            }
            
            long hasil = 1;
            for (int i = 0; i < this.eksponen; i++) {
                hasil *= this.basis;
            }
            return hasil;
        }
        
         public void tampilkanHasil() {
            System.out.println("Perhitungan: " + this.basis + "^" + this.eksponen);
            System.out.println("Hasilnya adalah: " + hitungPangkat());
            System.out.println("--------------------------------");
        }
    }
     
    public static void main(String[] args) {
        System.out.println("Perpangkatan : ");
        
        Pangkat pangkat1 = new Pangkat(2, 5); 
        pangkat1.tampilkanHasil();
        
        Pangkat pangkat2 = new Pangkat(10, 3);
        pangkat2.tampilkanHasil();
        
        Pangkat pangkat3 = new Pangkat(5, 4);
        pangkat3.tampilkanHasil(); 
    }
}