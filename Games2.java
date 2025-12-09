
package praktikum9;

public class Games2 extends Produk{
    int waktuMain;

    Games2(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    String getInfoProduk() {
        return super.getInfoProduk() + ", Waktu Main: " + waktuMain + " jam";
    }
}
