public abstract class Payment {
    protected double jumlah;

    public Payment(double jumlah) {
        this.jumlah = jumlah;
    }

    public abstract void bayar();
}