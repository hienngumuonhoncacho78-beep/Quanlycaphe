package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class HoaDon implements Serializable {

    private String maHD;
    private List<ChiTietHoaDon> ds;

    public HoaDon(String maHD) {
        this.maHD = maHD;
        this.ds = new ArrayList<>();
    }

    // ===== Getter =====
    public String getMaHD() {
        return maHD;
    }

    public List<ChiTietHoaDon> getDs() {
        return ds;
    }

    // ===== Them mon =====
    public void themMon(
            DoUong doUong,
            int soLuong) {

        for (ChiTietHoaDon ct : ds) {

            if (ct.getDoUong()
                    .getMa()
                    .equals(
                            doUong.getMa())) {

                ct.setSoLuong(
                        ct.getSoLuong()
                                + soLuong
                );

                return;
            }
        }

        ds.add(
                new ChiTietHoaDon(
                        doUong,
                        soLuong
                )
        );
    }

    // ===== Xoa mon =====
    public void xoaMon(int index) {

        if (index >= 0 &&
                index < ds.size()) {

            ds.remove(index);
        }
    }

    // ===== Cap nhat SL =====
    public void capNhatSoLuong(
            int index,
            int slMoi) {

        if (index >= 0
                && index < ds.size()
                && slMoi > 0) {

            ds.get(index)
                    .setSoLuong(slMoi);
        }
    }

    // ===== Tong tien =====
    public double tongTien() {

        double tong = 0;

        for (ChiTietHoaDon ct : ds) {

            tong += ct.thanhTien();
        }

        return tong;
    }

    // ===== Lam moi =====
    public void clear() {
        ds.clear();
    }

    @Override
    public String toString() {

        return "HoaDon{"
                + "maHD='"
                + maHD
                + '\''
                + ", tong="
                + tongTien()
                + '}';
    }
}