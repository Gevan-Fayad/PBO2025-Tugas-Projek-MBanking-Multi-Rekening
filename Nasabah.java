import java.util.ArrayList;
import java.util.List;

public class Nasabah {
    private String nama;
    private String rekening;
    private String pin;
    private double saldo;
    private List<Transaksi> riwayatTransaksi;

    public Nasabah(String nama, String rekening, String pin) {
        this.nama = nama;
        this.rekening = rekening;
        this.pin = pin;
        this.saldo = 0;
        this.riwayatTransaksi = new ArrayList<>();
    }

    public String getNama() { return nama; }
    public String getRekening() { return rekening; }
    public double getSaldo() { return saldo; }
    public List<Transaksi> getRiwayatTransaksi() { return riwayatTransaksi; }

    public boolean cekPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public void kredit(double jumlah) {
        this.saldo += jumlah;
    }

    public boolean debit(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    public void tambahRiwayat(Transaksi trx) {
        riwayatTransaksi.add(0, trx);
    }
}