
package dapurkos.model;

public class Resep {

    private int idResep;
    private String namaResep;
    private String deskripsi;
    private String caraMemasak;

    public Resep() {
    }

    public Resep(int idResep, String namaResep,
                 String deskripsi, String caraMemasak) {
        this.idResep = idResep;
        this.namaResep = namaResep;
        this.deskripsi = deskripsi;
        this.caraMemasak = caraMemasak;
    }

    public int getIdResep() {
        return idResep;
    }

    public void setIdResep(int idResep) {
        this.idResep = idResep;
    }

    public String getNamaResep() {
        return namaResep;
    }

    public void setNamaResep(String namaResep) {
        this.namaResep = namaResep;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getCaraMemasak() {
        return caraMemasak;
    }

    public void setCaraMemasak(String caraMemasak) {
        this.caraMemasak = caraMemasak;
    }
}
