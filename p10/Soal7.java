/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p10;

/**
 *
 * @author OS
 */
// Soal 6: superclass diubah menjadi abstract class

// Soal 7: sesuai diagram kelas (Main, Kendaraan, Mobil, Pesawat, KapalLaut)

class Kendaraan {
    public String model;

    public String informasi() {
        return "Model: " + model;
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    @Override
    public String informasi() {
        return "Mobil -> Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    @Override
    public String informasi() {
        return "Pesawat -> Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    @Override
    public String informasi() {
        return "Kapal Laut -> Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil();
        mobil.model = "Darat";
        mobil.nama = "Avanza";
        mobil.jenis = "Minivan";

        Pesawat pesawat = new Pesawat();
        pesawat.model = "Udara";
        pesawat.nama = "Boeing 737";
        pesawat.jenis = "Penumpang";

        KapalLaut kapal = new KapalLaut();
        kapal.model = "Air";
        kapal.nama = "KM Lawit";
        kapal.jenis = "Kapal Feri";

        System.out.println(mobil.informasi());
        System.out.println(pesawat.informasi());
        System.out.println(kapal.informasi());
    }
}