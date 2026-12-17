/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p10;

/**
 *
 * @author OS
 */
class Bentuk {
    double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    double sisi;

    BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    double alas, tinggi;

    Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Bentuk[] daftar = {
            new PersegiPanjang(8, 5),
            new BujurSangkar(6),
            new Segitiga(10, 4),
            new Lingkaran(7)
        };
        String[] nama = {"Persegi Panjang", "Bujur Sangkar", "Segitiga", "Lingkaran"};

        // Polimorfisme: tipe referensi Bentuk, method yang dipanggil sesuai objek aslinya
        for (int i = 0; i < daftar.length; i++) {
            System.out.printf("Luas %-16s: %.2f%n", nama[i], daftar[i].luas());
        }
    }
}