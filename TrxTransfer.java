import java.text.NumberFormat;
import java.util.Locale;

public class TrxTransfer extends Transaksi {
    private String rekTujuan;
    private String namaPenerima;

    public TrxTransfer(double nominal, String rekTujuan, String namaPenerima) {
        super("Transfer Dana", nominal);
        this.rekTujuan = rekTujuan;
        this.namaPenerima = namaPenerima;
    }

    @Override
    public String cetakStruk() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        return "=== BUKTI TRANSFER ===\n" +
                "Tgl     : " + getTanggalFormatted() + "\n" +
                "Ke      : " + rekTujuan + " (" + namaPenerima + ")\n" +
                "Nominal : Rp " + nf.format(nominal) + "\n" +
                "Status  : BERHASIL\n";
    }
}