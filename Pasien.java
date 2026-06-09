public abstract class Pasien implements Perawatan {
    String nama;
    
    public Pasien(String nama) { 
        this.nama = nama; 
    }
    
    // Abstract method untuk memicu Polymorphism di subclass
    public abstract String getPrioritas(); 
}
