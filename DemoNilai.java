/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nilai;

/**
 *
 * @author p
 */
import java.util.Scanner;

public class DemoNilai {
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
