import java.util.Scanner;

public class wifiNay21 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("--- SISTEM HOTSPOT KAMPUS ---");
        System.out.print("Jenis pengguna (Dosen/Mahasiswa/Lainnya): ");
        String pengguna = sc.nextLine().trim().toLowerCase();

        if (pengguna.equals("dosen")) {
            System.out.println("Akses wifi diberikan (Dosen).");
        } else if (pengguna.equals("mahasiswa")) {
            System.out.print("Masukkan jumlah SKS yang diambil: ");
            int SKS = sc.nextInt();

            if (SKS >= 12) {
                System.out.println("Akses wifi diberikan (Mahasiswa Aktif).");
            } else {
                System.out.println("Akses ditolak, SKS kurang dari 12.");
            }
        } else {
            System.out.println("Akses ditolak.");
        }
        sc.close();
    }
}
