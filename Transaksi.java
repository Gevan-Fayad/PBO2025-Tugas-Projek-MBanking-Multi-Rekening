import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class Transaksi {
    protected String jenis;
    protected double nominal;
    protected Date tanggal;

    public Transaksi(String jenis, double nominal) {
        this.jenis = jenis;
        this.nominal = nominal;
        this.tanggal = new Date();
    }

    public String getTanggalFormatted() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        return sdf.format(tanggal);
    }

    public double getNominal() { return nominal; }
    public String getJenis() { return jenis; }

    public abstract String cetakStruk();
}