public class PasienKritis extends Pasien {
    public PasienKritis(String nama) { 
        super(nama); 
    }
    
    @Override 
    public String getPrioritas() { 
        return "KRITIS (Merah)"; 
    }
    
    @Override 
    public void beriTindakan() { 
        System.out.println("-> Melakukan RJP darurat untuk " + nama); 
    }
}