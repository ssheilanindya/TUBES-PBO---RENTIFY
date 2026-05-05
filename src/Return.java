public class Return {
    private int hariTerlambat;
    private double denda;

    public Return(int hariTerlambat) {
        this.hariTerlambat = hariTerlambat;
        this.denda = hariTerlambat * 50000;
    }

    public double getDenda() {
        return denda;
    }
}