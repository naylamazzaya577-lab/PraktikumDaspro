import java.util.Scanner;

public class ifCetakKRS21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("---Cetak KRS SIAKAD---");
        System.out.println("Apakah UKT sudah lunas? (true/false)");
        boolean uktLunas = sc.nextBoolean();

        
        String pesan;
        pesan = (uktLunas==true)? "Cetak KRS" : "Bayar UKT terlebih dahulu";
        System.out.println(pesan);
         sc.close();
        }
        }

    

