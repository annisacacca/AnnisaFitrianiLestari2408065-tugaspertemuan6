/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.segitiga;

/**
 *
 * @author ANNISA F L
 */

public class Segitiga {

    // Atribut
    double alas;
    double tinggi;
    double sisi;

    // Konstruktor tanpa parameter (default)
    Segitiga(){
        alas = 1;
        tinggi = 1;
        sisi = 1;
    }

    // Konstruktor dengan parameter
    Segitiga(double alasBaru, double tinggiBaru, double sisiBaru){
        alas = alasBaru;
        tinggi = tinggiBaru;
        sisi = sisiBaru;
    }

    // Method menghitung luas
    double getLuas(){
        return 0.5 * alas * tinggi;
    }

    // Method menghitung keliling
    double getKeliling(){
        return alas + tinggi + sisi;
    }

    // Setter alas
    void setAlas(double alasBaru){
        alas = alasBaru;
    }

    // Setter tinggi
    void setTinggi(double tinggiBaru){
        tinggi = tinggiBaru;
    }

    // Setter sisi
    void setSisi(double sisiBaru){
        sisi = sisiBaru;
    }
}
