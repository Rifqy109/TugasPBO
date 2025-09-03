/*Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license*/

package com.mycompany.nilai;

/*@author p*/
import java.util.Scanner;
public class Nilai {
    String nim;
    String nama;
    double absen, tugas, uts, uas, nilaiAkhir;

    // Constructor untuk isi data
    public Nilai(String nim, String nama, double absen, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
        hitungNilaiAkhir();
    }

    // Method hitung nilai akhir
    private void hitungNilaiAkhir() {
        this.nilaiAkhir = (absen * 0.1) + (tugas * 0.2) + (uts * 0.3) + (uas * 0.4);
    }

    // Method cetak nilai
    public void cetakNilai() {
        System.out.println("NIM\t\t: " + nim);
        System.out.println("Nama\t\t: " + nama);
        System.out.println("Nilai Absen [10%]\t: " + absen);
        System.out.println("Nilai Tugas [20%]\t: " + tugas);
        System.out.println("Nilai UTS [30%]\t\t: " + uts);
        System.out.println("Nilai UAS [40%]\t\t: " + uas);
        System.out.println("Nilai Akhir\t\t: " + nilaiAkhir);
    }
}



class DemoNilai {
    public static void main(String[] args) {
        // Input manual dari user
        try (Scanner input = new Scanner(System.in)) {
            // Input manual dari user
            System.out.print("Masukkan NIM   : ");
            String nim = input.nextLine();
            
            System.out.print("Masukkan Nama  : ");
            String nama = input.nextLine();
            
            System.out.print("Masukkan Nilai Absen : ");
            double absen = input.nextDouble();
            
            System.out.print("Masukkan Nilai Tugas : ");
            double tugas = input.nextDouble();
            
            System.out.print("Masukkan Nilai UTS   : ");
            double uts = input.nextDouble();
            
            System.out.print("Masukkan Nilai UAS   : ");
            double uas = input.nextDouble();
            
            // Buat objek Nilai
            Nilai nilaiMhs = new Nilai(nim, nama, absen, tugas, uts, uas);
            
            // Cetak hasil
            System.out.println("\n===== HASIL NILAI MAHASISWA =====");
            nilaiMhs.cetakNilai();
        }
    }
}