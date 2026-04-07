 abstract class Hewan {
    // method abstract (tidak punya isi)
    abstract void suara();

    // method biasa
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

// Class turunan
class Kucing extends Hewan {
    void suara() {
        System.out.println("Kucing mengeong");
    }
}

public class Main {
    public static void main(String[] args) {
        Kucing k = new Kucing();

        k.suara(); // implementasi dari abstract
        k.makan(); // dari parent
    }
}