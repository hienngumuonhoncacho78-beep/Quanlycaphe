/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package View;

import Model.*;
import Service.BaoMatFile;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class OrderPanel extends JPanel {

    // =====================
    // FIELD
    // =====================

    private MainGUI main;

    private JTable tableOrder;
    private DefaultTableModel modelOrder;

    private JComboBox<DoUong> cboMon;
    private JSpinner spSoLuong;
    private JLabel lblTongTien;

    
    private JPanel menuContainer;
    private JPanel pnlAll;
    private JPanel pnlCafe;
    private JPanel pnlTraSua;
    private JPanel pnlAnVat;
    private JTextField txtSearch;
    

// =====================
// CONSTRUCTOR
// =====================

public OrderPanel(MainGUI main) {


this.main = main;

setLayout(new BorderLayout());
setBackground(main.getKEM());

taoUI();
lamMoiBang();


}

// =====================
// UI
// =====================

private void taoUI() {


setBorder(new EmptyBorder(15,15,15,15));

// ===== HEADER =====
JPanel header = new JPanel(new BorderLayout());
header.setBackground(main.getNAU_DAM());
header.setBorder(new EmptyBorder(18,25,18,25));

JLabel lblTitle = new JLabel("☕ ORDER ĐỒ UỐNG");
lblTitle.setForeground(Color.WHITE);
lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));

JLabel lblSub = new JLabel("Quản lý bán hàng quán cafe");
lblSub.setForeground(new Color(235,225,220));
lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));

JPanel titlePanel = new JPanel();
titlePanel.setOpaque(false);
titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

titlePanel.add(lblTitle);
titlePanel.add(Box.createVerticalStrut(4));
titlePanel.add(lblSub);

header.add(titlePanel, BorderLayout.WEST);

// ===== SPLIT =====
JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
split.setBorder(null);
split.setDividerSize(8);
split.setResizeWeight(0.38);
split.setContinuousLayout(true);

// =====================
// LEFT - GIỎ HÀNG
// =====================

JPanel left = new JPanel(new BorderLayout(15,15));
left.setBackground(main.getKEM());

JPanel cartCard = new JPanel(new BorderLayout(10,10));
cartCard.setBackground(Color.WHITE);
cartCard.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220,210,200),1,true),
        new EmptyBorder(18,18,18,18)
));

JLabel lblCart = new JLabel("🛒 GIỎ HÀNG");
lblCart.setFont(new Font("Segoe UI", Font.BOLD, 22));
lblCart.setForeground(main.getNAU_DAM());

cartCard.add(lblCart, BorderLayout.NORTH);

// ===== TABLE =====
String[] cols = {
        "STT",
        "Tên món",
        "SL",
        "Đơn giá",
        "Thành tiền"
};

modelOrder = new DefaultTableModel(cols,0) {

    @Override
    public boolean isCellEditable(int r,int c) {
        return false;
    }
};

tableOrder = new JTable(modelOrder);

tableOrder.setRowHeight(36);
tableOrder.setFont(new Font("Segoe UI", Font.PLAIN, 14));
tableOrder.setSelectionBackground(main.getNAU());
tableOrder.setSelectionForeground(Color.WHITE);
tableOrder.setGridColor(new Color(230,225,220));

tableOrder.getTableHeader().setFont(
        new Font("Segoe UI", Font.BOLD, 13)
);

tableOrder.getTableHeader().setBackground(
        main.getNAU_DAM()
);

tableOrder.getTableHeader().setForeground(
        Color.BLACK
);

JScrollPane scroll = new JScrollPane(tableOrder);
scroll.setBorder(BorderFactory.createEmptyBorder());

cartCard.add(scroll, BorderLayout.CENTER);

// ===== TOTAL + BUTTON =====
JPanel bottom = new JPanel(new BorderLayout(10,12));
bottom.setOpaque(false);
bottom.setBorder(new EmptyBorder(10,0,0,0));

JPanel totalCard = new JPanel();
totalCard.setBackground(new Color(250,245,238));
totalCard.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(
                new Color(215,205,195),
                1,
                true
        ),
        new EmptyBorder(15,15,15,15)
));

totalCard.setLayout(
        new BoxLayout(
                totalCard,
                BoxLayout.Y_AXIS
        )
);

JLabel lblTotalTitle = new JLabel("TỔNG TIỀN");
lblTotalTitle.setFont(new Font("Segoe UI", Font.BOLD, 13));
lblTotalTitle.setForeground(main.getNAU());

lblTongTien = new JLabel("0 VNĐ");
lblTongTien.setFont(new Font("Segoe UI", Font.BOLD, 28));
lblTongTien.setForeground(main.getNAU_DAM());

totalCard.add(lblTotalTitle);
totalCard.add(Box.createVerticalStrut(6));
totalCard.add(lblTongTien);

JPanel buttonPanel = new JPanel(new GridLayout(1,3,10,0));
buttonPanel.setOpaque(false);

JButton btnSua = new JButton("SỬA SL");
JButton btnXoa = new JButton("XÓA");
JButton btnTT = new JButton("THANH TOÁN");

main.styleButton(btnSua, main.getNAU());
main.styleButton(btnXoa, new Color(160,75,75));
main.styleButton(btnTT, new Color(210,95,60));

buttonPanel.add(btnSua);
buttonPanel.add(btnXoa);
buttonPanel.add(btnTT);

bottom.add(totalCard, BorderLayout.NORTH);
bottom.add(buttonPanel, BorderLayout.SOUTH);

cartCard.add(bottom, BorderLayout.SOUTH);

left.add(cartCard, BorderLayout.CENTER);

// =====================
// RIGHT - QUICK MENU
// =====================

JPanel right = new JPanel(new BorderLayout(12,12));
right.setBackground(main.getKEM());

JPanel menuCard = new JPanel(new BorderLayout(12,12));
menuCard.setBackground(Color.WHITE);
menuCard.setBorder(BorderFactory.createCompoundBorder(
BorderFactory.createLineBorder(
new Color(220,210,200),
1,
true
),
new EmptyBorder(18,18,18,18)
));

// ===== TOP BAR =====
JPanel topBar = new JPanel(new BorderLayout(10,0));
topBar.setOpaque(false);

JLabel lblMenu = new JLabel("🍹 CHỌN MÓN");
lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 22));
lblMenu.setForeground(main.getNAU_DAM());

JPanel rightTop = new JPanel(new FlowLayout(
FlowLayout.RIGHT,
8,
0
));

rightTop.setOpaque(false);

txtSearch = new JTextField();
txtSearch.setPreferredSize(
new Dimension(
180,
35
)
);

txtSearch.setFont(
new Font(
"Segoe UI",
Font.PLAIN,
13
)
);

JButton btnAll =
new JButton(
"Xem tất cả"
);

main.styleButton(
btnAll,
main.getNAU()
);

rightTop.add(txtSearch);
rightTop.add(btnAll);

topBar.add(
lblMenu,
BorderLayout.WEST
);

topBar.add(
rightTop,
BorderLayout.EAST
);

// ===== TAB =====
JTabbedPane tabMenu =
new JTabbedPane();

tabMenu.setFont(
new Font(
"Segoe UI",
Font.BOLD,
13
)
);

menuContainer =
new JPanel(
new GridLayout(
0,
3,
12,
12
)
);

menuContainer.setBackground(
Color.WHITE
);

JScrollPane menuScroll =
new JScrollPane(
menuContainer
);

menuScroll.setBorder(
BorderFactory.createEmptyBorder()
);

pnlAll = new JPanel(new GridLayout(0,3,12,12));
menuContainer = pnlAll;
pnlCafe = new JPanel(new GridLayout(0,3,12,12));
pnlTraSua = new JPanel(new GridLayout(0,3,12,12));
pnlAnVat = new JPanel(new GridLayout(0,3,12,12));

pnlAll.setBackground(Color.WHITE);
pnlCafe.setBackground(Color.WHITE);
pnlTraSua.setBackground(Color.WHITE);
pnlAnVat.setBackground(Color.WHITE);


tabMenu.addTab(
        "Tất cả",
       new JScrollPane(pnlAll)
);

tabMenu.addTab(
        "Cafe",
        new JScrollPane(pnlCafe)
);

tabMenu.addTab(
        "Trà sữa",
        new JScrollPane(pnlTraSua)
);

tabMenu.addTab(
        "Ăn vặt",
        new JScrollPane(pnlAnVat)
);

menuCard.add(
topBar,
BorderLayout.NORTH
);

menuCard.add(
tabMenu,
BorderLayout.CENTER
);

right.add(
menuCard,
BorderLayout.CENTER
);

// ===== SPLIT ADD =====
split.setLeftComponent(
left
);

split.setRightComponent(
right
);

// ===== MAIN ADD =====
add(
header,
BorderLayout.NORTH
);

add(
split,
BorderLayout.CENTER
);
loadMenuCards("");
bindEvent(btnSua, btnXoa, btnTT);
}
// =====================
// LOAD MENU CARD
// =====================

private void loadMenuCards(String keyword) {

    pnlAll.removeAll();
    pnlCafe.removeAll();
    pnlTraSua.removeAll();
    pnlAnVat.removeAll();

    for(DoUong d : main.getDsMon()) {

        String ten = d.getTen().toLowerCase();

        if(keyword != null &&
           !keyword.isEmpty() &&
           !ten.contains(keyword.toLowerCase())) {
            continue;
        }

        pnlAll.add(taoCardMon(d));

        if(d.getMa().startsWith("CF")) {
            pnlCafe.add(taoCardMon(d));
        }
        else if(d.getMa().startsWith("TS")) {
            pnlTraSua.add(taoCardMon(d));
        }
        else {
            pnlAnVat.add(taoCardMon(d));
        }
    }

    pnlAll.revalidate();
    pnlCafe.revalidate();
    pnlTraSua.revalidate();
    pnlAnVat.revalidate();

    pnlAll.repaint();
    pnlCafe.repaint();
    pnlTraSua.repaint();
    pnlAnVat.repaint();
}
// =====================
// CARD MÓN
// =====================

private JPanel taoCardMon(DoUong d) {


JPanel card =
        new JPanel(
                new BorderLayout(
                        8,
                        8
                )
        );

card.setBackground(
        new Color(
                252,
                248,
                242
        )
);

card.setBorder(
        BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                220,
                                210,
                                200
                        ),
                        1,
                        true
                ),
                new EmptyBorder(
                        12,
                        12,
                        12,
                        12
                )
        )
);

// ===== IMAGE =====
JLabel img =
        new JLabel(
                "☕",
                SwingConstants.CENTER
        );

img.setFont(
        new Font(
                "Segoe UI Emoji",
                Font.PLAIN,
                34
        )
);

// ===== INFO =====
JPanel info =
        new JPanel();

info.setOpaque(false);
info.setLayout(
        new BoxLayout(
                info,
                BoxLayout.Y_AXIS
        )
);

JLabel lblTen =
        new JLabel(
                d.getTen()
        );

lblTen.setFont(
        new Font(
                "Segoe UI",
                Font.BOLD,
                14
        )
);

lblTen.setForeground(
        main.getNAU_DAM()
);

JLabel lblGia =
        new JLabel(
                String.format(
                        "%,.0f VNĐ",
                        d.getGia()
                )
        );

lblGia.setFont(
        new Font(
                "Segoe UI",
                Font.PLAIN,
                13
        )
);

lblGia.setForeground(
        main.getNAU()
);

info.add(lblTen);
info.add(Box.createVerticalStrut(4));
info.add(lblGia);

// ===== BUTTON =====
JButton btnAdd =
        new JButton("+");

btnAdd.setFont(
        new Font(
                "Segoe UI",
                Font.BOLD,
                18
        )
);

btnAdd.setFocusPainted(false);

btnAdd.setBackground(
        main.getNAU()
);

btnAdd.setForeground(
        Color.WHITE
);

btnAdd.addActionListener(e -> {

    if(main.getHoaDonHienTai() == null) {

        String maHD =
                "HD" +
                System.currentTimeMillis();

        main.setHoaDonHienTai(
                new HoaDon(maHD)
        );
    }

    main.getHoaDonHienTai()
            .themMon(d,1);

    BaoMatFile.luuOrderHienTai(
            main.getHoaDonHienTai()
    );

    lamMoiBang();
});

card.add(
        img,
        BorderLayout.NORTH
);

card.add(
        info,
        BorderLayout.CENTER
);

card.add(
        btnAdd,
        BorderLayout.SOUTH
);

return card;


}

// =====================
// EVENT BIND
// =====================

private void bindEvent(
JButton btnSua,
JButton btnXoa,
JButton btnTT
) {


btnSua.addActionListener(
        e -> suaSoLuong()
);

btnXoa.addActionListener(
        e -> xoaMon()
);

btnTT.addActionListener(
        e -> main.xuLyThanhToan()
);

txtSearch.getDocument()
        .addDocumentListener(
                new javax.swing.event.DocumentListener() {

    public void insertUpdate(
            javax.swing.event.DocumentEvent e
    ) {
        loadMenuCards(
                txtSearch.getText()
        );
    }

    public void removeUpdate(
            javax.swing.event.DocumentEvent e
    ) {
        loadMenuCards(
                txtSearch.getText()
        );
    }

    public void changedUpdate(
            javax.swing.event.DocumentEvent e
    ) {
        loadMenuCards(
                txtSearch.getText()
        );
    }
});


}

// =====================
// XÓA
// =====================

private void xoaMon() {


int row =
        tableOrder.getSelectedRow();

if(row == -1) {

    JOptionPane.showMessageDialog(
            this,
            "Chọn món cần xóa!"
    );

    return;
}

main.getHoaDonHienTai()
        .xoaMon(
                row
        );

BaoMatFile.luuOrderHienTai(
        main.getHoaDonHienTai()
);

lamMoiBang();


}

// =====================
// SỬA
// =====================

private void suaSoLuong() {


int row =
        tableOrder.getSelectedRow();

if(row == -1) return;

String input =
        JOptionPane.showInputDialog(
                this,
                "Nhập số lượng mới:"
        );

try {

    int sl =
            Integer.parseInt(
                    input
            );

    main.getHoaDonHienTai()
            .capNhatSoLuong(
                    row,
                    sl
            );

    BaoMatFile.luuOrderHienTai(
            main.getHoaDonHienTai()
    );

    lamMoiBang();

} catch(Exception ex) {

    JOptionPane.showMessageDialog(
            this,
            "Dữ liệu không hợp lệ!"
    );
}


}

// =====================
// REFRESH
// =====================

public void lamMoiBang() {



modelOrder.setRowCount(0);

if(main.getHoaDonHienTai() == null) {

    lblTongTien.setText("0 VNĐ");
    return;
}

int stt = 1;

for(ChiTietHoaDon ct : main.getHoaDonHienTai().getDs()) { 

    modelOrder.addRow(
            new Object[] {

                    stt++,

                    ct.getDoUong()
                            .getTen(),

                    ct.getSoLuong(),

                    String.format(
                            "%,.0f",
                            ct.getDoUong()
                                    .getGia()
                    ),

                    String.format(
                            "%,.0f",
                            ct.thanhTien()
                    )
            }
    );
}

if(main.getHoaDonHienTai() != null) {

    lblTongTien.setText(
            String.format(
                    "%,.0f VNĐ",
                    main.getHoaDonHienTai()
                            .tongTien()
            )
    );
}

loadMenuCards("");

} 

}



