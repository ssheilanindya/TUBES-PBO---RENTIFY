public class TransferPayment extends Payment {

    public TransferPayment(double jumlah) {
        super(jumlah);
    }

    @Override
    public void bayar() {
        System.out.println("Pembayaran Transfer: " + jumlah);
    }
}