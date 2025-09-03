/*Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license*/
package com.mycompany.mahasiswaberaksi;
/**@author RIFQY KURNIAWAN FATTAHILLAH**/
class Mahasiswa {
    void membaca() {
        System.out.println("Mahasiswa sedang membaca buku.");
    }

    void nyontek() {
        System.out.println("Mahasiswa sedang menyontek.");
    }

    void modifikasi() {
        System.out.println("Mahasiswa sedang memodifikasi tugas.");
    }
}

public class MahasiswaBeraksi {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();

        mhs.membaca();
        mhs.nyontek();
        mhs.modifikasi();
    }
}
