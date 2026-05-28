/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.*;
import Service.BaoMatFile;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MenuPanel extends JPanel {

    private MainGUI main;

    private JTable tableMenu;
    private DefaultTableModel modelMenu;

    private JTextField txtMa;
    private JTextField txtTen;
    private JTextField txtGia;

    public MenuPanel(MainGUI main) {

        this.main = main;

        setLayout(new BorderLayout(15,15));
        setBackground(main.getKEM());
        setBorder(new EmptyBorder(15,15,15,15));

        taoUI();
        lamMoiBang();
    }

    // =====================
    // UI
    // =====================
    private void taoUI() {

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(main.getNAU_DAM());
        header.setBorder(new EmptyBorder(15,20,15,20));

        JLabel lblTitle = new JLabel("🍹 QUẢN LÝ THỰC ĐƠN");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));

        JLabel lblSub = new JLabel("Thêm / Xóa món đồ uống");
        lblSub.setForeground(new Color(240,230,220));
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        titlePanel.add(lblTitle);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(lblSub);

        header.add(titlePanel, BorderLayout.WEST);

        // ===== FORM =====
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT,12,12));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,210,200),1,true),
                new EmptyBorder(10,10,10,10)
        ));

        txtMa = new JTextField(6);
        txtTen = new JTextField(12);
        txtGia = new JTextField(8);

        JButton btnThem = new JButton("THÊM");
        JButton btnXoa = new JButton("XÓA");

        main.styleButton(btnThem, main.getNAU());
        main.styleButton(btnXoa, main.getNAU_DAM());

        form.add(new JLabel("Mã:"));
        form.add(txtMa);

        form.add(new JLabel("Tên:"));
        form.add(txtTen);

        form.add(new JLabel("Giá:"));
        form.add(txtGia);

        form.add(btnThem);
        form.add(btnXoa);

        // ===== NORTH =====
        JPanel north = new JPanel(new BorderLayout(0,12));
        north.setBackground(main.getKEM());

        north.add(header, BorderLayout.NORTH);
        north.add(form, BorderLayout.SOUTH);

        // ===== TABLE =====
        String[] cols = {"Mã", "Tên món", "Giá"};

        modelMenu = new DefaultTableModel(cols,0) {

            @Override
            public boolean isCellEditable(int row,int col) {
                return false;
            }
        };

        tableMenu = new JTable(modelMenu);
        tableMenu.setRowHeight(32);

        tableMenu.getTableHeader().setBackground(main.getNAU_DAM());
        tableMenu.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tableMenu);

        add(north, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // ===== EVENT =====
        btnThem.addActionListener(e -> themMon());
        btnXoa.addActionListener(e -> xoaMon());
    }
            // =====================
    // THÊM MÓN
    // =====================
    private void themMon() {

        try {

            String ma = txtMa.getText().trim();
            String ten = txtTen.getText().trim();
            double gia = Double.parseDouble(txtGia.getText());

            if(ma.isEmpty() || ten.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Không được để trống!"
                );
                return;
            }
        
            String loai = "Cafe";
            DoUong d = new DoUong(ma, ten, gia,loai);

            main.getDsMon().add(d);
            main.getComboModel().addElement(d);

            BaoMatFile.luuMenu(main.getDsMon());
            
            lamMoiBang();
            main.lamMoiBangOrder(); 
            txtMa.setText("");
            txtTen.setText("");
            txtGia.setText("");

        } catch(Exception ex) {

    ex.printStackTrace();

    JOptionPane.showMessageDialog(
            this,
            ex.getMessage()
    );
}
    }

    // =====================
    // XÓA MÓN
    // =====================
    private void xoaMon() {

        int row = tableMenu.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Chọn món cần xóa!"
            );
            return;
        }

        DoUong d = main.getDsMon().get(row);

        main.getDsMon().remove(row);
        main.getComboModel().removeElement(d);

        BaoMatFile.luuMenu(main.getDsMon());

        lamMoiBang();
        main.lamMoiBangOrder();
    }

    // =====================
    // REFRESH TABLE
    // =====================
    public void lamMoiBang() {

        modelMenu.setRowCount(0);

        for(DoUong d : main.getDsMon()) {

            modelMenu.addRow(new Object[] {
                    d.getMa(),
                    d.getTen(),
                    String.format("%,.0f", d.getGia())
            });
        }
    }
}
    