package toko;

public class Main {
    public static void main(String[] args) {
        System.out.println("SIMULASI CRUD SQL DENGAN OVERLOADING COSTRUCTOR\n");
        
        //1. membuat objek dengan constructor 1 tanpa parameter
        System.out.println("MEMPROSES OBJECT 1 (construktor default)");
        Barang barang1 = new Barang();
        barang1.createSQL();
        
        //2. membuat objek menggunakan constructor 2 (2 parameter 2 default)
        System.out.println("MEMPROSES OBJECT 2 (constructor 2 parameter)");
        Barang barang2 = new Barang("M1", "Martabak biasa");
        barang2.createSQL();
        
        //update untuk objek 2
        System.out.println("Mengubah data pada object 2");
        barang2.updateSQL("Martabak Manis", 50, 20000.0);
        
        // 3. Membuat Object menggunakan Constructor 3 (Semua Parameter Lengkap)
        System.out.println(">>> MEMPROSES OBJECT 3 (Constructor Lengkap) <<<");
        Barang barang3 = new Barang("B003", "Kopi Susu Gula Aren", 50, 15000.0);
        
        // Memanggil method READ (Menampilkan nilai balik String)
        String infoBarang3 = barang3.readSQL();
        System.out.println(infoBarang3);
        System.out.println("--------------------------------------------------------------------------------\n");

        // Melakukan DELETE pada Object 3
        System.out.println("--> Menghapus data pada Object 3:");
        barang3.deleteSQL();
    }
}