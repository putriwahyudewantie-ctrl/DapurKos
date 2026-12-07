
package dapurkos.model;

public class HasilResep {

    private int idResep;
    private String namaResep;
    private int bahanCocok;
    private int totalBahan;

    public HasilResep(int idResep, String namaResep,
                      int bahanCocok, int totalBahan) {
        this.idResep = idResep;
        this.namaResep = namaResep;
        this.bahanCocok = bahanCocok;
        this.totalBahan = totalBahan;
    }

    public int getIdResep() {
        return idResep;
    }

    public String getNamaResep() {
        return namaResep;
    }

    public int getBahanCocok() {
        return bahanCocok;
    }

    public int getTotalBahan() {
        return totalBahan;
    }
}
