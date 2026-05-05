public class Admin extends User {
    private String kontak;

    public Admin(String nama, String kontak) {
        super(nama);
        this.kontak = kontak;
    }

    public void tampilkanInfo() {
        System.out.println("Admin : " + getNama());
        System.out.println("Kontak : " + kontak);
    }
}