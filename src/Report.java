public class Report {
    private double totalPendapatan;
    private int totalTransaksi;

    public void tambah(double jumlah) {
        totalPendapatan += jumlah;
        totalTransaksi++;
    }

    public void tampilLaporan() {
        System.out.println("\n=== LAPORAN ===");
        System.out.println("Total Transaksi : " + totalTransaksi);
        System.out.println("Total Pendapatan : " + totalPendapatan);
    }
}