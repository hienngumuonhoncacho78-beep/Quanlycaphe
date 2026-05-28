/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.*;
import Service.BaoMatFile;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainGUI extends JFrame {


// ===== THEME =====
private final Color NAU_DAM = new Color(93,64,55);
private final Color NAU = new Color(121,85,72);
private final Color KEM = new Color(245,245,220);

// ===== DATA =====
private List<DoUong> dsMon;
private List<HoaDon> lichSuHoaDon;
private HoaDon hoaDonHienTai;
private DefaultComboBoxModel<DoUong> comboModel;
private String role;

// ===== PANEL =====
private OrderPanel orderPanel;
private MenuPanel menuPanel;
private ThongKePanel thongKePanel;

public MainGUI(String role) {

    this.role = role;

    setTitle("☕ Quản lý quán Cafe - " + role);
    setSize(1050,650);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

    loadData();

   taoTab();
  setVisible(true);
}

// =====================
// LOAD DATA
// =====================
private void loadData() {

    dsMon = BaoMatFile.docMenu();
    if(dsMon == null)
        dsMon = new ArrayList<>();

    lichSuHoaDon = BaoMatFile.docDanhSachHoaDon();
    if(lichSuHoaDon == null)
        lichSuHoaDon = new ArrayList<>();

    // tạo menu mẫu nếu chưa có
    if(dsMon.isEmpty()) {

        dsMon.add(new DoUong(
                "CF01",
                "Cafe Đen",
                25000,
                "Cafe"
        ));

        dsMon.add(new DoUong(
                "CF02",
                "Cafe Sữa",
                30000,
                "Cafe"
        ));

        dsMon.add(new DoUong(
                "TS01",
                "Trà Sữa",
                45000,
                "Trà sữa"
        ));

        dsMon.add(new DoUong(
                "AV01",
                "Bánh Ngọt",
                20000,
                "Ăn vặt"
        ));

        BaoMatFile.luuMenu(dsMon);
    }

    // luôn tạo comboModel
    comboModel = new DefaultComboBoxModel<>();

    for(DoUong d : dsMon) {
        comboModel.addElement(d);
    }

    // đọc order hiện tại
    hoaDonHienTai = BaoMatFile.docOrderHienTai();
}
// =====================
// TAB
// =====================
private void taoTab() {

    JTabbedPane tab = new JTabbedPane();
    tab.setFont(new Font("Segoe UI", Font.BOLD, 14));

    orderPanel = new OrderPanel(this);
    tab.addTab("🛒 Order", orderPanel);

    if(role.equals("Quản lý")) {

        menuPanel = new MenuPanel(this);
        thongKePanel = new ThongKePanel(this);

        tab.addTab("🍹 Thực đơn", menuPanel);
        tab.addTab("📊 Thống kê", thongKePanel);

        tab.addChangeListener(
                e -> capNhatThongKe()
        );
    }

    add(tab);
}

// =====================
// STYLE BUTTON
// =====================
public void styleButton(
        JButton btn,
        Color color
) {

    btn.setBackground(color);
    btn.setForeground(Color.WHITE);
    btn.setFont(
            new Font(
                    "Segoe UI",
                    Font.BOLD,
                    13
            )
    );

    btn.setFocusPainted(false);
    btn.setCursor(
            new Cursor(
                    Cursor.HAND_CURSOR
            )
    );
}

// =====================
// ORDER
// =====================
public void taoHoaDonMoi() {

    String ma =
            "HD"
            + System.currentTimeMillis();

    hoaDonHienTai =
            new HoaDon(ma);
}

public void xuLyThanhToan() {

    if(
            hoaDonHienTai == null
            ||
            hoaDonHienTai.getDs().isEmpty()
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Chưa có món!"
        );

        return;
    }

    StringBuilder bill =
            new StringBuilder();

    bill.append(
            "===== HÓA ĐƠN =====\n"
    );

    bill.append(
            "Mã: "
    )
    .append(
            hoaDonHienTai.getMaHD()
    )
    .append(
            "\n\n"
    );

    for(
            ChiTietHoaDon ct
            :
            hoaDonHienTai.getDs()
    ) {

        bill.append(
                ct.getDoUong().getTen()
        )
        .append(" x")
        .append(
                ct.getSoLuong()
        )
        .append(" = ")
        .append(
                String.format(
                        "%,.0f",
                        ct.thanhTien()
                )
        )
        .append(
                " VNĐ\n"
        );
    }

    bill.append(
            "\nTỔNG: "
    )
    .append(
            String.format(
                    "%,.0f",
                    hoaDonHienTai.tongTien()
            )
    )
    .append(
            " VNĐ"
    );

    JTextArea area =
            new JTextArea(
                    bill.toString()
            );

    area.setEditable(false);

    JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "Hóa đơn",
            JOptionPane.INFORMATION_MESSAGE
    );

    lichSuHoaDon.add(
            hoaDonHienTai
    );

    BaoMatFile.luuDanhSachHoaDon(
            lichSuHoaDon
    );

    taoHoaDonMoi();

    BaoMatFile.luuOrderHienTai(
            hoaDonHienTai
    );

    lamMoiBangOrder();
    capNhatThongKe();
}

// =====================
// REFRESH
// =====================
public void lamMoiBangOrder() {

    if(orderPanel != null) {
        orderPanel.lamMoiBang();
    }
}

public void lamMoiBangMenu() {

    if(menuPanel != null) {
        menuPanel.lamMoiBang();
    }
}

public void capNhatThongKe() {

    if(thongKePanel != null) {
        thongKePanel.capNhatThongKe();
    }
}

// =====================
// GET THEME
// =====================
public Color getNAU_DAM() {
    return NAU_DAM;
}

public Color getNAU() {
    return NAU;
}

public Color getKEM() {
    return KEM;
}

// =====================
// GET DATA
// =====================
public List<DoUong> getDsMon() {
    return dsMon;
}

public List<HoaDon> getLichSuHoaDon() {
    return lichSuHoaDon;
}

public HoaDon getHoaDonHienTai() {
    return hoaDonHienTai;
}

public void setHoaDonHienTai(
        HoaDon hd
) {

    hoaDonHienTai = hd;
}

public String getRole() {
    return role;
}

public DefaultComboBoxModel<DoUong>
getComboModel() {

    return comboModel;
}

// =====================
// GET PANEL
// =====================
public OrderPanel getOrderPanel() {
    return orderPanel;
}

public MenuPanel getMenuPanel() {
    return menuPanel;
}

public ThongKePanel getThongKePanel() {
    return thongKePanel;
}


}
