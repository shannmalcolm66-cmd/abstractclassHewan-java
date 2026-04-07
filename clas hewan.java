public class clas hewan {
    class Hewan {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

// Class turunan (child)
class Kucing extends Hewan {
    void suara() {
        System.out.println(nama + " mengeong");
    }
}

public class Main {
    public static void main(String[] args) {
        Kucing k = new Kucing();

        k.nama = "Kitty";
        k.makan();   // dari class Hewan
        k.suara();   // dari class Kucing
    }
}
}
