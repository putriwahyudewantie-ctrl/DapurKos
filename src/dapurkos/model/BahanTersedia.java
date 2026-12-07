
package dapurkos.model;

public class BahanTersedia {

    private int idBahanTersedia;
    private String namaBahan;

    public BahanTersedia() {
    }

    public BahanTersedia(int idBahanTersedia, String namaBahan) {
        this.idBahanTersedia = idBahanTersedia;
        this.namaBahan = namaBahan;
    }

    public int getIdBahanTersedia() {
        return idBahanTersedia;
    }

    public void setIdBahanTersedia(int idBahanTersedia) {
        this.idBahanTersedia = idBahanTersedia;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public void setNamaBahan(String namaBahan) {
        this.namaBahan = namaBahan;
    }
}
