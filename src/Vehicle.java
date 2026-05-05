public class Vehicle {
    private static int counter = 1;
    private int idMobil;
    private String merk;
    private double harga;
    private String status;

    public Vehicle(String merk, double harga) {
        this.idMobil = counter++;
        this.merk = merk;
        this.harga = harga;
        this.status = "Tersedia";
    }

    public int getIdMobil() { return idMobil; }
    public String getMerk() { return merk; }
    public double getHarga() { return harga; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}