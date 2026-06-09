public class MainUGD {
    
    // M4: STATIC METHOD
    public static void rekapData() {
        System.out.println("\n=== KESIMPULAN OPERASIONAL ===");
        System.out.println("Total Pasien Hari Ini: " + UGD.totalPasienMasuk + " Orang");
        System.out.println("Kapasitas Bed UGD    : " + StandarUGD.MAKS_BED);
    }

    public static void main(String[] args) {
        System.out.println("=== PROGRAM TRIAGE UGD SEDERHANA ===\n");
        UGD ugd = new UGD();

        // 1. Tes Error Handling (Akan ditangkap oleh Exception)
        ugd.daftar(null); 

        // 2. Input Data Normal
        ugd.daftar(new PasienKritis("Budi (Jantung)"));
        ugd.daftar(new PasienBiasa("Andi (Demam)"));
        ugd.daftar(new PasienKritis("Siti (Kecelakaan)"));

        // 3. Menjalankan Thread Latar Belakang (Multithreading M3)
        Thread t1 = new Thread(new Antrean(ugd));
        Thread t2 = new Thread(new Pemantau(ugd));
        t1.start();
        t2.start();

        // Biarkan program berjalan 7 detik untuk simulasi presentasi
        try { 
            Thread.sleep(7000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Matikan thread dengan aman
        t1.interrupt();
        t2.interrupt();

        // 4. Panggil metode Integrator (M4)
        rekapData();
    } 
}
