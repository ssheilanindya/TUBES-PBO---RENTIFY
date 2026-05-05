import java.util.Scanner;

public class Main {

    static Transaksi[] riwayat = new Transaksi[100];
    static int jumlah = 0;
    static Report report = new Report();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Car[] mobil = {
            new Car("Porsche 911", 1500000),
            new Car("BMW M3 ", 900000),
            new Car("Honda Civic", 700000)
        };

        int pilih;

        do {
            System.out.println("\nSelamat datang di Sistem Manajemen Rentify.");
            System.out.println("\nMenu:");
            System.out.println("1. Lihat Mobil");
            System.out.println("2. Rental Mobil");
            System.out.println("3. Return Mobil");
            System.out.println("4. Riwayat Transaksi");
            System.out.println("5. Laporan");
            System.out.println("6. Keluar");

            System.out.print("\nPilih : ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:
                    tampilMobil(mobil);
                    break;

                case 2:
                    tampilMobil(mobil);
                    System.out.print("Pilih nomor mobil: ");
                    int i = input.nextInt() - 1;
                    input.nextLine();

                    if (i >= 0 && i < mobil.length && mobil[i].getStatus().equals("Tersedia")) {

                        System.out.print("Nama : ");
                        String nama = input.nextLine();

                        System.out.print("No HP : ");
                        String noHP = input.nextLine();

                        System.out.print("Lama sewa (hari) : ");
                        int hari = input.nextInt();

                        Customer cust = new Customer(nama, noHP);
                        Rental r = cust.bookingMobil(mobil[i], hari);

                        System.out.println("Total bayar : " + r.getTotal());

                        System.out.println("Metode pembayaran :");
                        System.out.println("1. Cash");
                        System.out.println("2. Transfer");

                        int metode = input.nextInt();

                        Payment p = (metode == 1)
                                ? new CashPayment(r.getTotal())
                                : new TransferPayment(r.getTotal());

                        p.bayar();

                        mobil[i].setStatus("Disewa");

                        riwayat[jumlah++] = new Transaksi(r, "Dipinjam");
                        report.tambah(r.getTotal());

                        System.out.println("Rental berhasil!");
                    } else {
                        System.out.println("Mobil tidak tersedia!");
                    }
                    break;

                case 3:
                    System.out.print("Masukkan ID Rental : ");
                    int id = input.nextInt();

                    System.out.print("Hari terlambat : ");
                    int telat = input.nextInt();

                    Return ret = new Return(telat);
                    boolean ditemukan = false;

                    for (int j = 0; j < jumlah; j++) {
                        if (riwayat[j].getIdRental() == id) {

                            riwayat[j].setStatus("Selesai (Denda : " + ret.getDenda() + ")");
                            ditemukan = true;

                            System.out.println("Denda : " + ret.getDenda());
                            System.out.println("Return berhasil!");

                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("ID tidak ditemukan!");
                    }

                    break;

                case 4:
                    if (jumlah == 0) {
                        System.out.println("Belum ada transaksi.");
                    } else {
                        for (int j = 0; j < jumlah; j++) {
                            riwayat[j].tampil();
                        }
                    }
                    break;

                case 5:
                    report.tampilLaporan();
                    break;

                case 6:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 6);

        input.close();
    }

    static void tampilMobil(Car[] mobil) {
        System.out.println("\nDaftar Mobil:");
        for (int i = 0; i < mobil.length; i++) {
            System.out.println((i + 1) + ". ID: " +
                    mobil[i].getIdMobil() + " | " +
                    mobil[i].getMerk() + " | " +
                    mobil[i].getHarga() + " | " +
                    mobil[i].getStatus());
        }
    }
}