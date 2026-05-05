public class Rental {
    private static int counter = 1;
    private int idRental;

    private User user;
    private Vehicle mobil;
    private int hari;
    private double total;

    public Rental(User user, Vehicle mobil, int hari) {
        this.idRental = counter++;
        this.user = user;
        this.mobil = mobil;
        this.hari = hari;
        this.total = hari * mobil.getHarga();
    }

    public int getIdRental() { return idRental; }
    public User getUser() { return user; }
    public Vehicle getMobil() { return mobil; }
    public double getTotal() { return total; }
}