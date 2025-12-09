
package praktikum9;

public class Main1 {
    public static void main(String[] args) {
        System.out.println("Macam-macam hewan:");
        System.out.println("- hewan berkaki dua");
        System.out.println("- hewan Berkaki Enam");
        System.out.println("- hewan berkaki empat");
        System.out.println("- hewan berkaki delapan");
        System.out.println();

        System.out.println("Contoh hewan:");
        Hewan h1 = new Monyet();
        Hewan h2 = new Nyamuk();
        Hewan h3 = new Anjing();
        Hewan h4 = new Belalang();

        h1.info();
        h2.info();
        h3.info();
        h4.info();
    }
}
