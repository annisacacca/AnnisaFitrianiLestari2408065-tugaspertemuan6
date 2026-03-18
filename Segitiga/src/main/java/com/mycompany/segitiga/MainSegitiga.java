/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.segitiga;

/**
 *
 * @author ANNISA F L
 */
public class MainSegitiga {

    public static void main(String[] args) {

        // Membuat objek segitiga pertama
        Segitiga segitiga1 = new Segitiga(1,1,1);

        System.out.println("Segitiga 1");
        System.out.println("Luas = " + segitiga1.getLuas());
        System.out.println("Keliling = " + segitiga1.getKeliling());
        System.out.println();

        // Membuat objek segitiga kedua
        Segitiga segitiga2 = new Segitiga(30,10,90);

        System.out.println("Segitiga 2");
        System.out.println("Luas = " + segitiga2.getLuas());
        System.out.println("Keliling = " + segitiga2.getKeliling());
        System.out.println();

        // Membuat objek segitiga ketiga
        Segitiga segitiga3 = new Segitiga(20,30,60);

        System.out.println("Segitiga 3");
        System.out.println("Luas = " + segitiga3.getLuas());
        System.out.println("Keliling = " + segitiga3.getKeliling());

    }
}
