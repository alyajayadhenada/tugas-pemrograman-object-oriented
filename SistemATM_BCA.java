import java.util.Scanner;

// ===== CLASS WARNA =====
class Warna {
    public static final String RESET = "\u001B[0m";
    public static final String MERAH = "\u001B[31m";
    public static final String HIJAU = "\u001B[32m";
    public static final String KUNING = "\u001B[33m";
    public static final String BIRU = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
}

// ===== CLASS NASABAH =====
class Nasabah {
    private String nama;
    private String noRekening;
    private int pin;
    private double saldo;

    public Nasabah(String nama, String noRekening, int pin, double saldo) {
        this.nama = nama;
        this.noRekening = noRekening;
        this.pin = pin;
        this.saldo = saldo;
    }

    public int getPin() {
        return pin;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setor(double jumlah) {
        saldo += jumlah;
    }

    public boolean tarik(double jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    public boolean transfer(double jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }
}

// ===== CLASS UTAMA =====
public class SistemATM_BCA {

    static Scanner input = new Scanner(System.in);

    static Nasabah nasabah = new Nasabah(
            "Alya",
            "1234567890",
            1234,
            5000000
    );

    public static void main(String[] args) {
        if (login()) {
            menuUtama();
        } else {
            System.out.println(Warna.MERAH +
                    "Kartu terblokir. Silakan hubungi bank." +
                    Warna.RESET);
        }
    }

    // ===== LOGIN =====
    static boolean login() {
        int kesempatan = 3;

        while (kesempatan > 0) {
            System.out.print(Warna.KUNING + "Masukkan PIN: " + Warna.RESET);
            int pinInput = input.nextInt();

            if (pinInput == nasabah.getPin()) {
                System.out.println(Warna.HIJAU + "Login berhasil!" + Warna.RESET);
                return true;
            } else {
                kesempatan--;
                System.out.println(Warna.MERAH +
                        "PIN salah! Sisa percobaan: " + kesempatan +
                        Warna.RESET);
            }
        }
        return false;
    }

    // ===== MENU =====
    static void menuUtama() {
        int pilihan;

        do {
            System.out.println(Warna.BIRU + "\n===== MENU ATM BCA =====" + Warna.RESET);
            System.out.println(Warna.CYAN + "1. Cek Saldo" + Warna.RESET);
            System.out.println(Warna.CYAN + "2. Setor Tunai" + Warna.RESET);
            System.out.println(Warna.CYAN + "3. Tarik Tunai" + Warna.RESET);
            System.out.println(Warna.CYAN + "4. Transfer" + Warna.RESET);
            System.out.println(Warna.CYAN + "5. Keluar" + Warna.RESET);
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1 -> cekSaldo();
                case 2 -> setorTunai();
                case 3 -> tarikTunai();
                case 4 -> transfer();
                case 5 -> System.out.println(Warna.HIJAU +
                        "Terima kasih telah menggunakan ATM BCA" +
                        Warna.RESET);
                default -> System.out.println(Warna.MERAH +
                        "Menu tidak tersedia" +
                        Warna.RESET);
            }
        } while (pilihan != 5);
    }

    // ===== FITUR =====
    static void cekSaldo() {
        System.out.println(Warna.HIJAU +
                "Saldo Anda: Rp " + nasabah.getSaldo() +
                Warna.RESET);
    }

    static void setorTunai() {
        System.out.print("Masukkan jumlah setor: ");
        double jumlah = input.nextDouble();
        nasabah.setor(jumlah);
        System.out.println(Warna.HIJAU + "Setor tunai berhasil" + Warna.RESET);
    }

    static void tarikTunai() {
        System.out.print("Masukkan jumlah tarik: ");
        double jumlah = input.nextDouble();

        if (nasabah.tarik(jumlah)) {
            System.out.println(Warna.HIJAU +
                    "Silakan ambil uang Anda" +
                    Warna.RESET);
        } else {
            System.out.println(Warna.MERAH +
                    "Saldo tidak mencukupi" +
                    Warna.RESET);
        }
    }

    // ===== TRANSFER =====
    static void transfer() {
        System.out.print("Masukkan no rekening tujuan: ");
        String tujuan = input.next();

        System.out.print("Masukkan jumlah transfer: ");
        double jumlah = input.nextDouble();

        if (nasabah.transfer(jumlah)) {
            System.out.println(Warna.HIJAU +
                    "Transfer ke rekening " + tujuan + " berhasil" +
                    Warna.RESET);
        } else {
            System.out.println(Warna.MERAH +
                    "Saldo tidak mencukupi" +
                    Warna.RESET);
        }
    }
}
