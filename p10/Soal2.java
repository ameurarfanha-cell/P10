/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p10;

/**
 *
 * @author OS
 */
interface DataUniversitas {
    void tampilkanData();
}

class UniversitasSuryakancana implements DataUniversitas {
    private String nama = "Universitas Suryakancana";
    private String alamat = "Pasir Gede";
    private String telepon = "08123-3210-3123";
    private String provinsi = "Jawa Barat";
    private String negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("=== Data Universitas Suryakancana ===");
        System.out.printf("%-18s: %s%n", "Nama Universitas", nama);
        System.out.printf("%-18s: %s%n", "Alamat", alamat);
        System.out.printf("%-18s: %s%n", "Telepon", telepon);
        System.out.printf("%-18s: %s%n", "Provinsi", provinsi);
        System.out.printf("%-18s: %s%n", "Negara", negara);
    }
}

public class Soal2 {
    public static void main(String[] args) {
        DataUniversitas univ = new UniversitasSuryakancana();
        univ.tampilkanData();
    }
}