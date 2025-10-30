package com.finalmodule.model;

public class HinhThucThanhToan {
    private int id;
    private String tenHinhThuc;

    public HinhThucThanhToan() {}
    public HinhThucThanhToan(int id, String ten) {
        this.id = id; this.tenHinhThuc = ten;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenHinhThuc() {
        return tenHinhThuc;
    }

    public void setTenHinhThuc(String tenHinhThuc) {
        this.tenHinhThuc = tenHinhThuc;
    }
}

