package latihanOOP;

public class parkir {
//Bagian proses hitung biaya
public static int hitungBiaya(String jenisKendaraan, int lamaParkir, int disc, boolean isMember)
{
    int biaya = 0;
    if(jenisKendaraan.equalsIgnoreCase(anotherString:"Mobil")) {
        biaya = 5000;
        lamaParkir--;
        Biaya += lamaParkir * 3000;
    } else if (jenisKendaraa.equalsIgnoreCase(anotherString:"Motor")){
        biaya = 3000;
        lamaParkir--;
        biaya += lamaParkir * 2000;
    }
    // untuk menghitung discount jika member
    // if(isMember){                                                
    //     disc = (int) (biaya * 0,1);
    // }
    return biaya;
}

    // Bagian Tampilan Program
    public static void tampilanProgram(String jenisKendaraan, int lamaParkir, int biaya,  int discount, boolean isMember){
        System.out.println();
        System.out.println(x:"Rincian Parkir");
        System.out.println(x:"==============================================");
        System.out.ptintln("Jenis Kendaraan\t\t: "+jenisKendaraan);
        System.out.ptintln("Lama Parkir\t\t: "+lamaParkir+ " jam");
        System.out.println("Status Member/Tidak\t: "+isMember);
        System.out.println(x:"==============================================");
        System.out.println("Besar Nominal Discount\t:Rp. "+disc);
        System.out.println("Total Biaya\t: "+biaya);
        System.out.println(x:"==============================================");
        if(isMember){
            System.out.println(x:"Besar nominal discount\t:Rp. "+disc);
        } else {
            System.out.println(x:"Besar nominal discount\t:Rp.0");
        }
    }

    // Bagian program utama
    public static void main(String[] args) {
        Scanner masukan = new Scanner(System.in);

        System.out.println(s:"Masukan jenis kendaraan\t: ");
        String jenisKendaraan = masukan.nextline();

        System.out.println(s:"Lama Parkir\t\t\t: ");
        int lamaParkir = masukan.nextInt();

        System.out.println(s:"Apakah member (ya/tidak): ");
        String userMember = masukan.next();
        boolean isMember = userMember.equalsIgnoreCase(anotherString:"ya");
        
        int biayaAwal = 0;
        if(isMember){
            disc = (int) (biayaAwal * 0.1);
        }

        int biayaParkir = biayaAwal - discount;
        tampilanProgram(jenisKendaraan, lamaParkir, biayaParkir, disc, biayaParkir, isMember);

        masukan.close();
    }

}
