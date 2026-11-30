
package dapurkos.model;

public class DetailResep {

    private int idDetail;
    private int idResep;
    private int idBahan;
    private int jumlahDibutuhkan;

    public DetailResep() {
    }

    public DetailResep(int idDetail, int idResep,
                       int idBahan, int jumlahDibutuhkan) {
        this.idDetail = idDetail;
        this.idResep = idResep;
        this.idBahan = idBahan;
        this.jumlahDibutuhkan = jumlahDibutuhkan;
    }

    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public int getIdResep() {
        return idResep;
    }

    public void setIdResep(int idResep) {
        this.idResep = idResep;
    }

    public int getIdBahan() {
        return idBahan;
    }

    public void setIdBahan(int idBahan) {
        this.idBahan = idBahan;
    }

    public int getJumlahDibutuhkan() {
        return jumlahDibutuhkan;
    }

    public void setJumlahDibutuhkan(int jumlahDibutuhkan) {
        this.jumlahDibutuhkan = jumlahDibutuhkan;
    }
}
