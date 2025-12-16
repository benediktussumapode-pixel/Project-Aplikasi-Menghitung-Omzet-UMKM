/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.umkm;

/**
 *
 * @author michael ganteng
 */

public class UMKMMakanan extends UMKM {

    public UMKMMakanan(String namaToko, double hpp, double hargaSatuan, int jumlahTerjual) {
        super(namaToko, hpp, hargaSatuan, jumlahTerjual);
    }

    @Override
    public double hitungOmzet() {
        return hargaSatuan * jumlahTerjual;
    }
}
