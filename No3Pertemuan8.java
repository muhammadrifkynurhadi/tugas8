package no3pertemuan8;

public class No3Pertemuan8 {
    private int bilanganDesimal;
    public No3Pertemuan8(int bilanganDesimal) {
        this.bilanganDesimal = bilanganDesimal;
        System.out.println(" angka: " + this.bilanganDesimal);
    }
    
    public String konversi() {
        if (bilanganDesimal == 0) {
            return "0";
        }
        
        int tempDesimal = bilanganDesimal;
        String biner = "";
        while (tempDesimal > 0) {
            int sisa = tempDesimal % 2;
            biner = sisa + biner;
            tempDesimal = tempDesimal / 2;
        }
        
        return biner;
    }
    
    public int getBilanganDesimal() {
        return bilanganDesimal;
    }


    public static void main(String[] args) {
        No3Pertemuan8 konverter1 = new No3Pertemuan8(25);
        
        String hasilBiner1 = konverter1.konversi();
        
        System.out.println("Desimal: " + konverter1.getBilanganDesimal());
        System.out.println("Biner: " + hasilBiner1);
        
    }
    
}
