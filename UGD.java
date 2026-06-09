import java.util.LinkedList;
import java.util.Queue;

public class UGD {
    Bed[] daftarBed; // KOMPOSISI: Bed adalah bagian mutlak dari UGD
    Queue<Pasien> antrean = new LinkedList<>();
    
    // M4: STATIC VARIABLE
    public static int totalPasienMasuk = 0; 

    public UGD() {
        daftarBed = new Bed[StandarUGD.MAKS_BED];
        for (int i = 0; i < StandarUGD.MAKS_BED; i++) {
            daftarBed[i] = new Bed(i + 1, new AlatMonitor());
        }
    }

    public void daftar(Pasien p) {
        // M2: TRY-CATCH-FINALLY & MULTIPLE EXCEPTION
        try {
            if (p == null) {
                throw new IllegalArgumentException("Data pasien kosong/null!"); // Exception 1 (Bawaan Java)
            }
            if (totalPasienMasuk >= 5) {
                throw new DaruratException("Kapasitas antrean UGD penuh!");     // Exception 2 (Custom M2)
            }
            
            antrean.add(p);
            totalPasienMasuk++;
            System.out.println("[INFO] " + p.nama + " (" + p.getPrioritas() + ") masuk antrean.");
            
        } catch (IllegalArgumentException | DaruratException e) { // Multiple Catch
            System.out.println("[ERROR] " + e.getMessage());
        } finally {
            System.out.println("-> Log server: Pendaftaran diakses.\n");
        }
    }
}
