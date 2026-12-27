/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.utt.diemdanh.model;

/**
 *
 * @author Admin
 */

public class LopHocPhan {
    private String maLopHP;
    private String tenLopHP;
    private String maMon;
    private String tenMon;
    private String maGV;
    private String tenGV;
    private String phongHoc;
    private String namHoc;
    private int siSo;

    public LopHocPhan() {}

    public LopHocPhan(String maLopHP, String tenLopHP, String maMon, String tenMon,
                      String maGV, String tenGV, String phongHoc, String namHoc, int siSo) {
        this.maLopHP = maLopHP;
        this.tenLopHP = tenLopHP;
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.maGV = maGV;
        this.tenGV = tenGV;
        this.phongHoc = phongHoc;
        this.namHoc = namHoc;
        this.siSo = siSo;
    }

    public String getMaLopHP() { return maLopHP; }
    public String getTenLopHP() { return tenLopHP; }
    public String getMaMon() { return maMon; }
    public String getTenMon() { return tenMon; }
    public String getMaGV() { return maGV; }
    public String getTenGV() { return tenGV; }
    public String getPhongHoc() { return phongHoc; }
    public String getNamHoc() { return namHoc; }
    public int getSiSo() { return siSo; }

    @Override
    public String toString() {
        return maLopHP + " - " + tenLopHP; // dùng luôn cho Tab 4 Phân lớp!
    }
}