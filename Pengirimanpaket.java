import java.util.Scanner;

public class Pengirimanpaket {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int jarak, berat, panjang, tinggi, lebar;
        System.out.println("Keterangan Biaya Pengiriman");
        System.out.println("1 \tJarak <= 10km \tRp 4250/kg");
        System.out.println("2 \tJarak >10km \tRp 6000/kg");
        System.out.println("3 \tVolume > 100 \tRp 50000");

        System.out.println("Masukkan Panjang (cm)");
        panjang=input.nextInt();

        System.out.println("Masukkan lebar (cm)");
        lebar=input.nextInt();

        System.out.println("Masukkan tinggi (cm)");
        tinggi=input.nextInt();

        System.out.println("Masukkan Berat Barang (kg)");
        berat=input.nextInt();

        System.out.println("Masukkan Jarak Tempuh (km)");
        jarak=input.nextInt();
        
        int tambahanbiaya= 0;

        if (jarak <= 10){
            tambahanbiaya += 4250;   
        }
        if (jarak > 10) {
            tambahanbiaya += 6000;  
        }
            
       int volume= lebar*tinggi*panjang;
       int tambahanbiayav = 0;
       if (volume > 100) {
        tambahanbiayav += 50000;
       }

    
        int total= tambahanbiayav+tambahanbiaya*berat;
        System.out.println("=======Biaya Pengiriman=======");
        System.out.println("Jaraknya adalah: " + jarak + "km");
        System.out.println("Volumenya adalah: " + volume + "cm3");
        System.out.println("totalnya adalah: " + "Rp" + total);


    }
    
}
