/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p10;

/**
 *
 * @author OS
 */
// Soal 4: hak akses property superclass diubah menjadi protected

class Kendaraan {
    protected String model;

    public String informasi() {
        return "Model: " + model;
    }
}

class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        // Menampilkan property superclass dan subclass
        return "Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        // Menampilkan property superclass dan subclass
        return "Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        this.model = model;
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        // Menampilkan property superclass dan subclass
        return "Model: " + model + ", Nama: " + nama + ", Jenis: " + jenis;
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Kendaraan k = new Kendaraan();
        // model protected: tidak bisa diakses langsung dari kelas lain di package berbeda
        System.out.println("Kendaraan -> " + k.informasi());
        Kendaraan v0 = new Mobil("Darat", "Avanza", "Minivan");
        System.out.println("Mobil -> " + v0.informasi());
        Kendaraan v1 = new Pesawat("Udara", "Boeing 737", "Penumpang");
        System.out.println("Pesawat -> " + v1.informasi());
        Kendaraan v2 = new KapalLaut("Air", "KM Lawit", "Kapal Feri");
        System.out.println("KapalLaut -> " + v2.informasi());
    }
}