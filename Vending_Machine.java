import java.util.Scanner;
public class Vending_Machine {
    public static void main(String[] args) {
        Scanner fael = new Scanner(System.in);

        /*
        1. memesan variable UserLogin,nama,stok,harga dimana nama,stok,harga bertipe array
        2. memasukkan 3 barang utama supaya list awal vending machine tidak kosong (oreo,chocolatos,chitatos) saat program di mulai
        3. memakai do-while agar menu selalu muncul minimal 1 kali, dan terus berulang selama user belum memilih pilihan keluar.
        4. memesan 4 jumlah method (pembeli, tambahBarang, hapusBarang, gantiBarang)
         */

        // ============== wili
        // Pemessanan variable
        int userLogin;
        String[] nama = new String[50]; // memesan variable nama bertipe string array lalu memesan 50 stok/index didslsm variable nama
        int[] stok = new int[50];
        double[] harga = new double[50];

        //Inisiasi stok/list snack tetap
        nama[0] = "Oreo"; // memasukkan oreo sebagai barang pertama
        stok[0] = 5;
        harga[0] = 5000;

        nama[1] = "Chocolatos"; //memasukkan chocolatos sebagai barang kedua
        stok[1] = 7;
        harga[1] = 7000;

        nama[2] = "Chitatos"; // memasukkan chitatos sebagai barang ketiga
        stok[2] = 10;
        harga[2] = 10000;

        do { // opsi menu ini akan di jalankan
            // putra
            System.out.println("SELAMAT DATANG DI VENDING MACHINE USD");
            System.out.println("=======================");
            System.out.println("1. Pembeli");
            System.out.println("2. Admin");
            System.out.println("3. Keluar");
            System.out.print("Masukkan pilihan anda : ");
            userLogin = fael.nextInt();

            // vito
            switch (userLogin){

                //case 1 => jika user login sebagai pembeli
                case 1 :
                    System.out.println("=====LOGIN PEMBELI!======");

                    pembeli(nama,stok,harga,fael);
                    break;

                    //case 2 => jika user login sebagai admin/penjual
                case 2 : // kris
                    int pilihanAdmin;
                    do {
                        System.out.println("\n=== MENU ADMIN ===");
                        System.out.println("1. Tambah barang");
                        System.out.println("2. Hapus barang");
                        System.out.println("3. Ganti harga barang");
                        System.out.println("4. Kembali ke menu utama");
                        System.out.print("Masukkan pilihan anda : ");
                        pilihanAdmin = fael.nextInt();

                        if (pilihanAdmin == 1) {
                            tambahBarang(nama, stok, harga, fael);
                        } else if (pilihanAdmin == 2) {
                            hapusBarang(nama, stok, harga, fael);
                        } else if (pilihanAdmin == 3) {
                            gantiBarang(nama, stok, harga, fael);
                        } else if (pilihanAdmin == 4) {
                            System.out.println("Kembali ke menu utama...");
                        } else {
                            System.out.println("Pilihan tidak valid! Masukkan 1-4.");
                        }

                    } while (pilihanAdmin != 4);

                    break;

                    //case 3 => jika user keluar dari program
                case 3 : // fabi
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (userLogin != 3); // selama user tidak memilih opsi ke-3 (keluar)
// 5 != 3

System.out.println("==========================");
    }

    //Method untuk pembeli() ==============
    static void pembeli (String[] nama, int[] stok, double[] harga, Scanner fael){

        System.out.println("===== MENU BARANG =====");
        for (int i = 0; i < nama.length; i++) {

            if (nama[i] != null){ // null itu berarti index kosong
                System.out.println((i + 1) + ". " + nama[i]
                + " | Stok " +stok[i] + " | Harga: Rp" + harga[i]);
            }
        }

        System.out.print("Masukkan nomor barang yang dibeli :");
        int pilihBarang = fael.nextInt();

        if (pilihBarang < 1 || pilihBarang > nama.length || nama[pilihBarang-1] == null){
            System.out.println("Pilihan tidak valid!");
            return;
        }

        int iDpb = pilihBarang -1; // pb = pilih barang <= u/ mengurangi angka yang dipilih user
        // sehingga sesuai dengan index yang dipilih!

        System.out.print("Masukkan jumlah barang yang dibeli :");
        int jumlahBarang = fael.nextInt();

        if (jumlahBarang <= 0){
            System.out.println("Jumlah tidak valid!");
            return;
        }

        if (jumlahBarang > stok[iDpb]){// jika nilai jumlahBarang lebih banyak dari nilai index iDpb
            System.out.println("Stok tidak cukup! Sisa stok: " + stok[iDpb]);
            return;
        }

        double total = harga[iDpb] * jumlahBarang;
        System.out.println("Total harga : " + total);

        System.out.print("Masukkan uang anda :");
        int bayar = fael.nextInt();

        if (bayar < total){
            System.out.println("Uang anda tidak cukup!");
            return;
        }

        double kembalian = bayar - total;
        stok[iDpb] -= jumlahBarang; //<= mengurangi stok awal yang tersedia dengan jumlah barang yang kita beli

        System.out.println("\tPembelian berhasil!");
        System.out.println("===STRUK BELANJA===");
        System.out.println("Barang : " + nama[iDpb]);
        System.out.println("Jumlah barang : " + jumlahBarang);
        System.out.println("Harga barang  : " + harga[iDpb]);
        System.out.println("Total harga   : " + total);
        System.out.println("Nominal yang dibayar : " + bayar);
        System.out.println("Kembalian     : " + kembalian);
        System.out.println("==============================");
    }

    //Method untuk menambah barang (admin)
    static void tambahBarang(String[] nama, int[] stok, double[] harga, Scanner fael) {

        // Mencari index kosong (null) pada array nama
        // Index kosong digunakan sebagai tempat menyimpan barang baru
        int idxKosong = -1;
        for (int i = 0; i < nama.length; i++) {
            if (nama[i] == null){
                idxKosong = i;
                break;
            }
        }

        if (idxKosong == -1){
            System.out.println("Slot barang penuh! Tidak bisa menambah barang baru!");
            return;
        }

        fael.nextLine(); // mengreset enter sebelumnya sehingga user bisa menjalankan input di bawah ini

        System.out.print("Masukkan nama barang yang ditambahkan : ");
        String namaBarangBaru = fael.nextLine();

        System.out.print("Masukkan jumlah barang : ");
        int jumlahBaru = fael.nextInt();

        System.out.print("Masukkan harga barang : ");
        double hargaBaru = fael.nextDouble();

        // simpan barang baru kedalam index array lama
        nama[idxKosong] = namaBarangBaru;
        stok[idxKosong] = jumlahBaru;
        harga[idxKosong] = hargaBaru;

        System.out.println("Barang berhasil ditambahkan!");
    }

    // Method untuk menghapus barang
    static void hapusBarang(String[] nama, int[] stok, double[] harga, Scanner fael){

        fael.nextLine();
        System.out.print("Masukkan barang yang mau di hapus : ");
        String hapusBarang =fael.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < nama.length; i++) {
            if (nama[i] != null && nama[i].equalsIgnoreCase(hapusBarang)){
                // Mengosongkan data barang dengan mengubah nilai array menjadi null dan 0
                // mengapa memakai null? karena null digunakan sebagai penanda bahwa index tersebut kosong dan belum menyimpan data barang
                nama[i]  = null;
                stok[i]  = 0;
                harga[i] = 0;

                System.out.println("Barang yang dipilih /" + hapusBarang + "/ berhasil dihapus!");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan){//jika barang yang dipilih tidak ada dalam daftar maka print 'Barang tidak ada'
            System.out.println("Barang tidak ada!");
        }
    }

    // Method untuk mengganti barang
    static void gantiBarang(String[] nama, int[] stok, double[] harga, Scanner fael){

        fael.nextLine();
        System.out.println("Pilih barang mana yang mau di ganti harganya : ");
        String gantiBarang = fael.nextLine();

        boolean ditemukan = false;

        for (int i = 0; i < nama.length; i++) {
            if (nama[i] != null && nama[i].equalsIgnoreCase(gantiBarang)){
                System.out.println("Masukkan harga baru : ");
                double hargaGanti = fael.nextDouble();

                harga[i] = hargaGanti;

                System.out.println("Harga barang /" + gantiBarang + "/ berhasil diganti menjadi Rp " + hargaGanti);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan){ // jika tidak ditemukan barang yang mau diganti maka
            System.out.println("Barang tidak ditemukan!");
        }
    }

}

