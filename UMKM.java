/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.umkm;

/**
 *
 * @author michael ganteng
 */

public abstract class UMKM implements HitungOmzet {

    protected String namaToko;
    protected double hpp;
    protected double hargaSatuan;
    protected int jumlahTerjual;

    public UMKM(String namaToko, double hpp, double hargaSatuan, int jumlahTerjual) {
        this.namaToko = namaToko;
        this.hpp = hpp;
        this.hargaSatuan = hargaSatuan;
        this.jumlahTerjual = jumlahTerjual;
    }

    public abstract double hitungOmzet();
}
