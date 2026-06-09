public class Antrean implements Runnable {
    UGD ugd;
    
    public Antrean(UGD ugd) { 
        this.ugd = ugd; 
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(2000); // Cek antrean tiap 2 detik
                if (!ugd.antrean.isEmpty()) {
                    for (Bed b : ugd.daftarBed) {
                        if (b.pasien == null) { // Jika bed kosong
                            b.pasien = ugd.antrean.poll();
                            System.out.println("\n[SISTEM] " + b.pasien.nama + " dipindahkan ke Bed " + b.nomor);
                            b.pasien.beriTindakan(); // Memanggil Polymorphism
                            break;
                        }
                    }
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread Antrean dimatikan.");
        }
    }
}
