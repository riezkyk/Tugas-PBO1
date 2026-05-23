package toko;

public class Barang {
    //==================
    //atribut barang
    //==================
    private String idBarang;
    private String namaBarang;
    private int stok;
    private double harga;
    
    //==============
    // tiga constructor
    //==============
    //1. tanpa parameter (default)
    public Barang() {
        this.idBarang = "UNKNOWN";
        this.namaBarang = "Belum Diisi";
        this.stok = 0;
        this.harga = 0.0;
        }
    //2. dengan parameter ID dan Nama yang diisi sisanya degault
       public Barang(String idBarang, String namaBarang) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.stok = 0;
        this.harga = 0.0;
        }
    // 3. Mengisi semua atribut lengkap
        public Barang(String idBarang, String namaBarang, int stok, double harga) {
            this.idBarang = idBarang;
            this.namaBarang = namaBarang;
            this.stok = stok;
            this.harga = harga;
        }
        
    //=================
    //METHOD CRUD (SQL)   
    //=================
        // Method Tanpa Nilai Balik (void) - CREATE
        public void createSQL() {
            String sql = "INSERT INTO t_barang (id_barang, nama_barang, stok, harga) VALUES ('" 
                         + this.idBarang + "', '" + this.namaBarang + "', " + this.stok + ", " + this.harga + ");";
            System.out.println("[SQL INSERT] Berhasil menjalankan perintah:");
            System.out.println(sql);
            System.out.println("--------------------------------------------------------------------------------");
        }
        // Method Dengan Nilai Balik (String) - READ
        public String readSQL() {
            String sql = "SELECT * FROM t_barang WHERE id_barang = '" + this.idBarang + "';";
            System.out.println("[SQL SELECT] Berhasil memproses pencarian:");
            System.out.println(sql);
            // Mengembalikan nilai balik berupa informasi data object saat ini
            return "Hasil Data -> ID: " + this.idBarang + " | Nama: " + this.namaBarang + " | Stok: " + this.stok + " | Harga: Rp" + this.harga;
        }
        // Method Tanpa Nilai Balik (void) - UPDATE
        public void updateSQL(String namaBaru, int stokBaru, double hargaBaru) {
            // Mengubah atribut internal object terlebih dahulu
            this.namaBarang = namaBaru;
            this.stok = stokBaru;
            this.harga = hargaBaru;

            String sql = "UPDATE t_barang SET nama_barang = '" + this.namaBarang + "', stok = " + this.stok 
                         + ", harga = " + this.harga + " WHERE id_barang = '" + this.idBarang + "';";
            System.out.println("[SQL UPDATE] Berhasil memperbarui data:");
            System.out.println(sql);
            System.out.println("--------------------------------------------------------------------------------");
        }

        // Method Tanpa Nilai Balik (void) - DELETE
        public void deleteSQL() {
            String sql = "DELETE FROM t_barang WHERE id_barang = '" + this.idBarang + "';";
            System.out.println("[SQL DELETE] Berhasil menghapus data:");
            System.out.println(sql);
            System.out.println("--------------------------------------------------------------------------------");
        }
}