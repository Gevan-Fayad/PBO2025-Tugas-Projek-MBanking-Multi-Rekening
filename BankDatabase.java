import java.util.HashMap;
import java.util.Map;

public class BankDatabase {
    private static Map<String, Nasabah> dataNasabah = new HashMap<>();

    static {
        // Akun Dosen/Admin untuk testing transfer
        Nasabah admin = new Nasabah("Admin", "12345", "123456");
        admin.kredit(5000000);
        dataNasabah.put("12345", admin );
    }

    public static void tambahNasabah(Nasabah n) {
        dataNasabah.put(n.getRekening(), n);
    }

    public static Nasabah getNasabah(String rek) {
        return dataNasabah.get(rek);
    }

    public static boolean isRekeningExist(String rek) {
        return dataNasabah.containsKey(rek);
    }
}