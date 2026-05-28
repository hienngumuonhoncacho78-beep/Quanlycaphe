/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package View;

import Model.HoaDon;
import Model.ChiTietHoaDon;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;



public class ThongKePanel extends JPanel {

    private MainGUI main;

    private JLabel lblDoanhThu;
    private JLabel lblSoHD;
    private JLabel lblBanChay;

    public ThongKePanel(MainGUI main) {

        this.main = main;

        setLayout(new BorderLayout(20,20));
        setBackground(main.getKEM());
        setBorder(new EmptyBorder(25,35,25,35));

        taoUI();
        capNhatThongKe();
    }

    // =====================
    // UI
    // =====================
    private void taoUI() {

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout(15,10));
        header.setBackground(main.getKEM());

        JLabel icon = new JLabel("☕");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));

        JPanel txtHeader = new JPanel();
        txtHeader.setLayout(new BoxLayout(txtHeader, BoxLayout.Y_AXIS));
        txtHeader.setBackground(main.getKEM());

        JLabel lblTitle = new JLabel("THỐNG KÊ DOANH THU");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(main.getNAU_DAM());

        JLabel lblSub = new JLabel("Dashboard doanh thu quán cafe");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(new Color(100,80,70));

        txtHeader.add(lblTitle);
        txtHeader.add(Box.createVerticalStrut(5));
        txtHeader.add(lblSub);

        header.add(icon, BorderLayout.WEST);
        header.add(txtHeader, BorderLayout.CENTER);

        // ===== DASHBOARD =====
        JPanel dashboard = new JPanel();
        dashboard.setLayout(new BoxLayout(dashboard, BoxLayout.Y_AXIS));
        dashboard.setBackground(main.getKEM());

        lblDoanhThu = new JLabel("0 VNĐ");
        lblSoHD = new JLabel("0");
        lblBanChay = new JLabel("Chưa có");

        JPanel card1 = taoCard(
                "💰",
                "Doanh thu tổng",
                lblDoanhThu
        );

        JPanel card2 = taoCard(
                "🧾",
                "Tổng số hóa đơn",
                lblSoHD
        );

        JPanel card3 = taoCard(
                "☕",
                "Món bán chạy",
                lblBanChay
        );

        dashboard.add(card1);
        dashboard.add(Box.createVerticalStrut(20));
        dashboard.add(card2);
        dashboard.add(Box.createVerticalStrut(20));
        dashboard.add(card3);

        add(header, BorderLayout.NORTH);
        add(dashboard, BorderLayout.CENTER);
     
                }
    // =====================
    // CARD
    // =====================
    private JPanel taoCard(
            String emoji,
            String title,
            JLabel valueLabel
    ) {

        JPanel card = new JPanel(new BorderLayout(15,10));

        card.setBackground(new Color(255,248,235));

        card.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                main.getNAU_DAM(),
                                2,
                                true
                        ),

                        BorderFactory.createEmptyBorder(
                                18,
                                18,
                                18,
                                18
                        )
                )
        );

        JLabel icon = new JLabel(emoji);
        icon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        34
                )
        );

        JPanel textPanel = new JPanel();
        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        textPanel.setBackground(
                card.getBackground()
        );

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        15
                )
        );

        lblTitle.setForeground(
                main.getNAU_DAM()
        );

        valueLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        valueLabel.setForeground(
                main.getNAU()
        );

        textPanel.add(lblTitle);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(valueLabel);

        card.add(icon, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    // =====================
    // UPDATE THỐNG KÊ
    // =====================
    public void capNhatThongKe() {

        double doanhThu = 0;
        int soHD = main.getLichSuHoaDon().size();

        java.util.Map<String,Integer> map =
                new java.util.HashMap<>();

        for(HoaDon hd : main.getLichSuHoaDon()) {

            doanhThu += hd.tongTien();

            for(ChiTietHoaDon ct : hd.getDs()) {

                String ten =
                        ct.getDoUong().getTen();

                map.put(
                        ten,
                        map.getOrDefault(ten,0)
                                + ct.getSoLuong()
                );
            }
        }

        String best = "Chưa có";
        int max = 0;

        for(String s : map.keySet()) {

            if(map.get(s) > max) {

                max = map.get(s);
                best = s;
            }
        }

        lblDoanhThu.setText(
                String.format(
                        "%,.0f VNĐ",
                        doanhThu
                )
        );

        lblSoHD.setText(
                String.valueOf(soHD)
        );

        lblBanChay.setText(best);
    }
}


    


