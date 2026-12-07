
package dapurkos.model;

public class DetailBahanResep {

    private String namaBahan;
    private double jumlah;
    private String satuan;
    private boolean tersedia;

    public DetailBahanResep(String namaBahan, double jumlah,
                            String satuan, boolean tersedia) {
        this.namaBahan = namaBahan;
        this.jumlah = jumlah;
        this.satuan = satuan;
        this.tersedia = tersedia;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public double getJumlah() {
        return jumlah;
    }

    public String getSatuan() {
        return satuan;
    }

    public boolean isTersedia() {
        return tersedia;
    }
}
