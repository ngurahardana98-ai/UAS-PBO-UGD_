public class Pemantau implements Runnable {
    UGD ugd;
    
    public Pemantau(UGD ugd) { 
        this.ugd = ugd; 
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(3000); // Pantau pasien di bed tiap 3 detik
                System.out.println("--- Memindai Pasien di Bed ---");
                for (Bed b : ugd.daftarBed) {
                    if (b.pasien != null) {
                        System.out.println("Bed " + b.nomor + ": " + b.pasien.nama + " aman (" + b.monitor.status + ")");
                    }
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread Pemantau dimatikan.");
        }
    }
}
