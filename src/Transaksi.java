public class Transaksi {
    private int idRental;
    private int idUser;
    private int idMobil;
    private double total;
    private String status;

    public Transaksi(Rental r, String status) {
        this.idRental = r.getIdRental();
        this.idUser = r.getUser().getIdUser();
        this.idMobil = r.getMobil().getIdMobil();
        this.total = r.getTotal();
        this.status = status;
    }

    public int getIdRental() {
        return idRental;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void tampil() {
        System.out.println(
            "ID Rental : " + idRental +
            " | ID User : " + idUser +
            " | ID Mobil : " + idMobil +
            " | Total : " + total +
            " | Status : " + status
        );
    }
}