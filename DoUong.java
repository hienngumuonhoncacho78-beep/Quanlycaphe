package Model;

import java.io.Serializable;

public class DoUong implements Serializable {

    private String ma;
    private String ten;
    private String loai;
    private double gia;
    public DoUong() {
    }

    public DoUong(String ma, String ten, double gia,String loai) {
    this.ma = ma;
    this.ten = ten;
    this.gia = gia;
    this.loai = loai;
}

    // ===== Getter & Setter =====
    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getLoai() {
        return loai;
    }

    public void setLoai(String loai) {
        this.loai = loai;
    }
    

    // Hiển thị trên JComboBox
    @Override
    public String toString() {
        return ten + " - " +
                String.format("%,.0f", gia) +
                " VNĐ";
    }
}