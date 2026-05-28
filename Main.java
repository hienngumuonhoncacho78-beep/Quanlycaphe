package Main;

import View.FormDangNhap;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        // Thiết lập giao diện Nimbus
        try {

            for (UIManager.LookAndFeelInfo info
                    : UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(
                            info.getClassName()
                    );
                    break;
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Không thể tải giao diện Nimbus."
            );
        }

        // Khởi động chương trình
        SwingUtilities.invokeLater(() -> {

            FormDangNhap frm =
                    new FormDangNhap();

            frm.setVisible(true);
        });
    }
    
}