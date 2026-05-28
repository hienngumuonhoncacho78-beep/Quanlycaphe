package View;

import javax.swing.*;
import java.awt.*;

public class FormDangNhap extends JFrame {

    private JTextField txtTaiKhoan;
    private JPasswordField txtMatKhau;
    private JButton btnDangNhap;

    // Theme cafe
    private final Color NAU_DAM = new Color(93, 64, 55);
    private final Color NAU = new Color(121, 85, 72);
    private final Color KEM = new Color(245, 245, 220);

    public FormDangNhap() {

        setTitle("☕ Đăng nhập hệ thống Cafe");
        setSize(450, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(KEM);

        // ===== Header =====
        JLabel lblTitle = new JLabel(
                "☕ QUẢN LÝ QUÁN CAFE",
                SwingConstants.CENTER
        );

        lblTitle.setFont(
                new Font("Segoe UI", Font.BOLD, 24)
        );
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setOpaque(true);
        lblTitle.setBackground(NAU_DAM);
        lblTitle.setPreferredSize(
                new Dimension(450, 70)
        );

        // ===== Form =====
        JPanel formPanel = new JPanel(
                new GridBagLayout()
        );
        formPanel.setBackground(KEM);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser =
                new JLabel("Tài khoản:");

        JLabel lblPass =
                new JLabel("Mật khẩu:");

        lblUser.setFont(
                new Font("Segoe UI",Font.BOLD,14)
        );

        lblPass.setFont(
                new Font("Segoe UI",Font.BOLD,14)
        );

        txtTaiKhoan = new JTextField(15);
        txtMatKhau = new JPasswordField(15);

        txtTaiKhoan.setFont(
                new Font("Segoe UI",Font.PLAIN,14)
        );

        txtMatKhau.setFont(
                new Font("Segoe UI",Font.PLAIN,14)
        );

        txtTaiKhoan.setBorder(
                BorderFactory.createLineBorder(NAU)
        );

        txtMatKhau.setBorder(
                BorderFactory.createLineBorder(NAU)
        );

        // User
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblUser, gbc);

        gbc.gridx = 1;
        formPanel.add(txtTaiKhoan, gbc);

        // Pass
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblPass, gbc);

        gbc.gridx = 1;
        formPanel.add(txtMatKhau, gbc);

        // ===== Button =====
        btnDangNhap =
                new JButton("ĐĂNG NHẬP");

        btnDangNhap.setFont(
                new Font("Segoe UI",Font.BOLD,14)
        );

        btnDangNhap.setBackground(NAU_DAM);
        btnDangNhap.setForeground(Color.WHITE);
        btnDangNhap.setFocusPainted(false);

        btnDangNhap.addActionListener(
                e -> xuLyDangNhap()
        );

        JPanel pnlBtn = new JPanel();
        pnlBtn.setBackground(KEM);
        pnlBtn.add(btnDangNhap);

        mainPanel.add(lblTitle,
                BorderLayout.NORTH);

        mainPanel.add(formPanel,
                BorderLayout.CENTER);

        mainPanel.add(pnlBtn,
                BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void xuLyDangNhap() {

        String tk =
                txtTaiKhoan.getText().trim();

        String mk =
                new String(
                        txtMatKhau.getPassword()
                );

        // ===== Admin =====
        if(tk.equalsIgnoreCase("admin")
                && mk.equals("123")){

            JOptionPane.showMessageDialog(
                    this,
                    "Đăng nhập quản lý thành công!"
            );

            new MainGUI("Quản lý")
                    .setVisible(true);

            dispose();
        }

        // ===== Nhan vien =====
        else if(tk.equalsIgnoreCase("nv")
                && mk.equals("123")){

            JOptionPane.showMessageDialog(
                    this,
                    "Đăng nhập nhân viên thành công!"
            );

            new MainGUI("Nhân viên")
                    .setVisible(true);

            dispose();
        }

        else{

            JOptionPane.showMessageDialog(
                    this,
                    "Sai tài khoản hoặc mật khẩu!",
                    "Lỗi đăng nhập",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}