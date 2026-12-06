/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan4;

/**
 *
 * @author hi
 */
public class Main {
    public static void main(String[] args) {
       // 1. Buat Nasabah 1 (Budi)
        nasabah budi = new nasabah("Budi", "1234", 2);
        Reekening rekBcaBudi = new Reekening("BCA-100022456", 1500000);
        budi.tambahRekening(rekBcaBudi);

        // 2. Buat Nasabah 2 (Ani)
        nasabah ani = new nasabah("Ani", "5678", 2);
        Reekening rekMandiriAni = new Reekening("Mandiri-200099734", 2000000);
        ani.tambahRekening(rekMandiriAni);
        
        
        nasabah karim = new nasabah ("karim", "2392", 2);
        Reekening rekBriK = new Reekening ("BRI-1252287", 250000);
        karim.tambahRekening(rekBriK);
        
        // 3. Masukkan semua nasabah ke dalam array database ATM
        nasabah[] databaseBank = new nasabah[10];
        databaseBank[0] = budi;
        databaseBank[1] = ani;
        databaseBank[2] = karim;
        
        // 4. Buat SATU mesin ATM untuk melayani seluruh database tersebut
        Atm mesinAtmPusat = new Atm(databaseBank);
        
        // Jalankan mesin ATM-nya sekali saja
        mesinAtmPusat.mulai();
        
    }
}
