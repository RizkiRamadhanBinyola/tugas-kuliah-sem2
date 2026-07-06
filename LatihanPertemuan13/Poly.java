public class Poly {
    public static void main(String[] args) {
        Kucing kucingku = new Kucing();
        Anjing Anjingku = new Anjing();
        kucingku.bersuara();
        Anjingku.bersuara();
        Hewan hewan = new Hewan();
        hewan.bersuara();
    }
}

class Hewan {
    void bersuara() {
        System.out.println("Suara" );
    }
}

class Kucing extends Hewan {
    void bersuara() {
        System.out.println("Meong");
    }
}

class Anjing extends Hewan {
    void bersuara() {
        System.out.println("Guk");
    }
}