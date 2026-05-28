package Model;

import java.io.Serializable;

public class ChiTietHoaDon implements Serializable {

    private DoUong doUong;
    private int soLuong;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(DoUong doUong, int soLuong) {
        this.doUong = doUong;
        this.soLuong = soLuong;
    }

    // ===== Getter & Setter =====
    public DoUong getDoUong() {
        return doUong;
    }

    public void setDoUong(DoUong doUong) {
        this.doUong = doUong;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {

        if (soLuong > 0) {
            this.soLuong = soLuong;
        }
    }

    // ===== Thành tiền =====
    public double thanhTien() {

        if (doUong == null) {
            return 0;
        }

        return doUong.getGia() * soLuong;
    }

    @Override
    public String toString() {
        return doUong.getTen()
                + " x"
                + soLuong
                + " = "
                + String.format("%,.0f", thanhTien())
                + " VNĐ";
    }
}