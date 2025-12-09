
package praktikum9;

public class Main6 {
     public static void main(String[] args) {

        Komik komik = new Komik("Baruto", "Masashi Kishimoto", 72);
        Games game = new Games("God of War", "Sony", "Playstation");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
