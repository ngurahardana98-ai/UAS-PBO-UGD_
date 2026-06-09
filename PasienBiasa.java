public class PasienBiasa extends Pasien {
    public PasienBiasa(String nama) { 
        super(nama); 
    }
    
    @Override 
    public String getPrioritas() { 
        return "BIASA (Hijau)"; 
    }
    
    @Override 
    public void beriTindakan() { 
        System.out.println("-> Memberikan obat jalan untuk " + nama); 
    }
}