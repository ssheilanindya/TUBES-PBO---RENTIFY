public class User {
    private static int counter = 1;
    private int idUser;
    private String nama;

    public User(String nama) {
        this.idUser = counter++;
        this.nama = nama;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getNama() {
        return nama;
    }
}