public class Transfer extends Pembayaran
{
    private final int biayaAdmin = 2500;

    @Override
    public int hitungTotal(int total) {
        return total + biayaAdmin;
    }

    @Override
    public String getMetode() {
        return "Transfer";
    }

    public int getBiayaAdmin() {
        return biayaAdmin;
    }
}