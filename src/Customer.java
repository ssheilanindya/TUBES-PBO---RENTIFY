public class Customer extends User {
    private String noHP;

    public Customer(String nama, String noHP) {
        super(nama);
        this.noHP = noHP;
    }

    public void lihatMobil() {
        System.out.println("==== DAFTAR MOBIL ====");
    }

    public Rental bookingMobil(Vehicle v, int hari) {
        System.out.println("Booking mobil : " + v.getMerk());
        return new Rental(this, v, hari);
    }

    public String getNoHP() {
        return noHP;
    }
}