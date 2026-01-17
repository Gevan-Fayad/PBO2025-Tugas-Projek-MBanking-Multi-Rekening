import java.text.NumberFormat;
import java.util.Locale;
import java.util.Random;

public class TrxListrik extends Transaksi {
    private String idPelanggan;
    private String token;

    public TrxListrik(double nominal, String idPelanggan) {
        super("Token Listrik", nominal);
        this.idPelanggan = idPelanggan;
        this.token = generateToken();
    }

    private String generateToken() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<4; i++) {
            sb.append(rand.nextInt(9000)+1000).append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public String cetakStruk() {
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        return "=== TOKEN LISTRIK PLN ===\n" +
                "Tgl     : " + getTanggalFormatted() + "\n" +
                "ID Pel  : " + idPelanggan + "\n" +
                "Nominal : Rp " + nf.format(nominal) + "\n" +
                "TOKEN   : " + token + "\n";
    }
}