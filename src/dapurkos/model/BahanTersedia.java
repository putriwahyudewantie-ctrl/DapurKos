//ntuk menampung data bahan yang dimasukkan pengguna.
package dapurkos.model;

public class BahanTersedia {
//satu data bahan mempunyai dua atribut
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

    public String getNamaBahan() {//mengambil nama bahan
        return namaBahan;
    }

    public void setNamaBahan(String namaBahan) {//mengubah atau mengisi nilai nama bahan.
        this.namaBahan = namaBahan;
    }
}
