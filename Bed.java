public class Bed {
    int nomor;
    AlatMonitor monitor; // AGREGASI: Bed punya monitor, monitor bisa dilepas
    Pasien pasien;       // ASOSIASI: Bed menampung pasien sementara

    public Bed(int no, AlatMonitor m) { 
        this.nomor = no; 
        this.monitor = m; 
    }
}
