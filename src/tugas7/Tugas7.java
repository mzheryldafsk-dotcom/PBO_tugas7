/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas7;

/**
 *
 * @author muham
 */

class Mahasiswa {
    String nama;
    int umur;

    void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur);
    }
}

public class p1 {
    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa(); // membuat objek
        m1.nama = "Reyhan";
        m1.umur = 19;

        m1.tampil();
    }
}