
package dapurkos.model;

public class Bahan {

    private int idBahan;
    private String namaBahan;
    private int jumlahStok;
    private String satuan;

    public Bahan() {
    }

    public Bahan(int idBahan, String namaBahan,
                 int jumlahStok, String satuan) {
        this.idBahan = idBahan;
        this.namaBahan = namaBahan;
        this.jumlahStok = jumlahStok;
        this.satuan = satuan;
    }

    public int getIdBahan() {
        return idBahan;
    }

    public void setIdBahan(int idBahan) {
        this.idBahan = idBahan;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public void setNamaBahan(String namaBahan) {
        this.namaBahan = namaBahan;
    }

    public int getJumlahStok() {
        return jumlahStok;
    }

    public void setJumlahStok(int jumlahStok) {
        this.jumlahStok = jumlahStok;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }
}
