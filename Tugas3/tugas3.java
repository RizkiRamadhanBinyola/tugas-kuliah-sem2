class Hewan {

    protected String nama;

    // Constructor default
    public Hewan() {
        this.nama = "Hewan";
    }

    // Constructor Overloading
    public Hewan(String nama) {
        this.nama = nama;
    }

    // Method
    public void bersuara() {
        System.out.println(nama + " : bersuara!");
    }

    // Getter
    public String getNama() {
        return nama;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }
}

// ===============================

class Kucing extends Hewan {

    public Kucing() {
        super("Kucing");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " : Meong!");
    }
}

// ===============================

class Anjing extends Hewan {

    public Anjing() {
        super("Anjing");
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " : Guk!");
    }
}

// ===============================

class ThreadHewan extends Thread {

    private Hewan hewan;

    public ThreadHewan(Hewan hewan) {
        this.hewan = hewan;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            hewan.bersuara();

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread terganggu.");
            }

        }

    }

}

// ===============================

public class tugas3 {

    public static void main(String[] args) {

        System.out.println("===== POLIMORFISME =====");

        Hewan[] daftarHewan = {
                new Kucing(),
                new Anjing()
        };

        for (Hewan h : daftarHewan) {
            h.bersuara();
        }

        System.out.println("\n===== MULTITHREADING =====");

        ThreadHewan thread1 = new ThreadHewan(new Kucing());
        ThreadHewan thread2 = new ThreadHewan(new Anjing());

        thread1.start();
        thread2.start();

    }

}