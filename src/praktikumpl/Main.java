package praktikumpl;

interface Colorable {
    void howToColor();
}

interface Comparable {
    void compareTo(Object obj);
}

class Rectangle implements Colorable, Comparable {

    private String warna;
    private int kategori;

    public Rectangle() {}

    public Rectangle(String warna) {
        this.warna = warna;
    }

    public void howToColor() {
        if (warna == null) {
            System.out.println("tidak ada warna, bangun kotak masih polos");
        } else {
            System.out.println("bangun kotak diwarnai dengan " + warna);
        }
    }

    public void compareTo(Object obj) {
        kategori = (int) obj;

        if (kategori == 0) {
            System.out.println("ukuran cat 2.5L");
        } else {
            System.out.println("ukuran cat 6.5L");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle kotak1 = new Rectangle("merah");
        Rectangle kotak2 = new Rectangle();

        // Colorable c = new Colorabble();

        kotak1.howToColor();
        kotak2.howToColor();
        kotak1.compareTo(1);
    }
}