
package praktikum9;

public class Komik2 extends Produk{
     int halaman;

    Komik2(String judul, String penulis, int halaman) {
        super(judul, penulis);
        this.halaman = halaman;
    }

    String getInfoProduk() {
        return super.getInfoProduk() + ", Halaman: " + halaman;
    }
}
