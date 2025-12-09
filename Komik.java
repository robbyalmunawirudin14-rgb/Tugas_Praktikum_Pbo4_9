
package praktikum9;

public class Komik extends Produk{
    int volume;

    Komik(String judul, String penulis, int volume) {
        super(judul, penulis);
        this.volume = volume;
    }
}
