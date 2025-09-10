import java.util.Scanner;
public class ifelse {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan Nama       :");
        String nama = input.nextLine();
        System.out.print("Masukkan Jabatan    :");
        String jabatan = input.nextLine();
        
        int gaji_pokok=0;
        int tunjangan=0;
        String namajabatan="";

            if (jabatan.equalsIgnoreCase("m")){
                namajabatan= "Manajer";
              gaji_pokok= 5000000;
              tunjangan= 2000000;
            } else if (jabatan.equalsIgnoreCase("s")) {
              namajabatan= "Staff";
              gaji_pokok= 2500000;
              tunjangan= 1000000;
            } else if (jabatan.equalsIgnoreCase("cs")){
              namajabatan ="Cleaning Service";
              gaji_pokok= 1500000;
              tunjangan= 500000;
            } else {
                System.out.println("Jabatan Tidak Valid!");
            }

            int total= gaji_pokok+tunjangan;

            System.out.println("Nama       :"+nama);
            System.out.println("Jabatan    :"+namajabatan);
            System.out.println("Gaji Pokok :"+gaji_pokok);
            System.out.println("Tunjangan  :"+tunjangan);
            System.out.println("Total      :"+total);

            input.close();
      }
    }