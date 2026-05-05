public class CashPayment extends Payment {

    public CashPayment(double jumlah) {
        super(jumlah);
    }

    @Override
    public void bayar() {
        System.out.println("Pembayaran Cash: " + jumlah);
    }
}