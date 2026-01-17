import java.text.NumberFormat;
import java.util.Locale;

public class TrxPulsa extends Transaksi {
    private String nomorHp;
    private String provider;

    public TrxPulsa(double nominal, String nomorHp, String provider) {
        super("Beli Pulsa " + provider, nominal);
        this.nomorHp = nomorHp;
        this.provider = provider;
    }

    @Override
    public String cetakStruk() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        return "=== STRUK PULSA ===\n" +
                "Tgl     : " + getTanggalFormatted() + "\n" +
                "No HP   : " + nomorHp + "\n" +
                "Paket   : " + provider + "\n" +
                "Harga   : Rp " + nf.format(nominal) + "\n" +
                "SN      : " + System.currentTimeMillis() + "\n";
    }
}