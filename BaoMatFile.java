package Service;

import Model.HoaDon;
import Model.DoUong;

import javax.crypto.Cipher;
import javax.crypto.SealedObject;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BaoMatFile {

    private static final String ALGORITHM = "AES";

    // KHÔNG đổi key sau khi đã có dữ liệu
    private static final byte[] KEY =
            "MySecretKey@2026".getBytes();

    private static final String FILE_HOADON =
            "Data.txt";

    private static final String FILE_MENU =
            "Menu.txt";
    private static final String ORDER_FILE =
        "orderHienTai.bin";

    // ===== Tao Cipher =====
    private static Cipher taoCipher(int mode)
            throws Exception {

        SecretKeySpec keySpec =
                new SecretKeySpec(
                        KEY,
                        ALGORITHM
                );

        Cipher cipher =
                Cipher.getInstance(ALGORITHM);

        cipher.init(mode, keySpec);

        return cipher;
    }

    // =========================
    // HOA DON
    // =========================
    public static void luuDanhSachHoaDon(
            List<HoaDon> ds) {

        try {

            Cipher cipher =
                    taoCipher(
                            Cipher.ENCRYPT_MODE
                    );

            SealedObject sealed =
                    new SealedObject(
                            (Serializable) ds,
                            cipher
                    );

            try (
                    ObjectOutputStream oos =
                            new ObjectOutputStream(
                                    new FileOutputStream(
                                            FILE_HOADON
                                    )
                            )
            ) {

                oos.writeObject(sealed);
            }

        } catch (Exception e) {

            System.out.println(
                    "Lỗi lưu hóa đơn!"
            );
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<HoaDon>
    docDanhSachHoaDon() {

        File file =
                new File(FILE_HOADON);

        if (!file.exists()) {

            return new ArrayList<>();
        }

        try (
                ObjectInputStream ois =
                        new ObjectInputStream(
                                new FileInputStream(
                                        file
                                )
                        )
        ) {

            SealedObject sealed =
                    (SealedObject)
                            ois.readObject();

            Cipher cipher =
                    taoCipher(
                            Cipher.DECRYPT_MODE
                    );

            return (List<HoaDon>)
                    sealed.getObject(cipher);

        } catch (Exception e) {

            System.out.println(
                    "Lỗi đọc hóa đơn!"
            );

            return new ArrayList<>();
        }
    }

    // =========================
    // MENU
    // =========================
    public static void luuMenu(
            List<DoUong> ds) {

        try {

            Cipher cipher =
                    taoCipher(
                            Cipher.ENCRYPT_MODE
                    );

            SealedObject sealed =
                    new SealedObject(
                            (Serializable) ds,
                            cipher
                    );

            try (
                    ObjectOutputStream oos =
                            new ObjectOutputStream(
                                    new FileOutputStream(
                                            FILE_MENU
                                    )
                            )
            ) {

                oos.writeObject(sealed);
            }

        } catch (Exception e) {

            System.out.println(
                    "Lỗi lưu menu!"
            );
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<DoUong>
    docMenu() {

        File file =
                new File(FILE_MENU);

        if (!file.exists()) {

            return new ArrayList<>();
        }

        try (
                ObjectInputStream ois =
                        new ObjectInputStream(
                                new FileInputStream(
                                        file
                                )
                        )
        ) {

            SealedObject sealed =
                    (SealedObject)
                            ois.readObject();

            Cipher cipher =
                    taoCipher(
                            Cipher.DECRYPT_MODE
                    );

            return (List<DoUong>)
                    sealed.getObject(cipher);

        } catch (Exception e) {

            System.out.println(
                    "Lỗi đọc menu!"
            );

            return new ArrayList<>();
        }
    }
    
        // ===== Lưu Order hiện tại =====
public static void luuOrderHienTai(
        HoaDon hd){

    try(
        ObjectOutputStream oos =
            new ObjectOutputStream(
                new FileOutputStream(
                    ORDER_FILE
                )
            )
    ){

        oos.writeObject(hd);

    }catch(Exception e){

        System.out.println(
                "Lỗi lưu order!"
        );
    }
}

// ===== Đọc Order hiện tại =====
public static HoaDon docOrderHienTai(){

    try(
        ObjectInputStream ois =
            new ObjectInputStream(
                new FileInputStream(
                    ORDER_FILE
                )
            )
    ){

        return (HoaDon)
                ois.readObject();

    }catch(Exception e){

        return null;
    }
}
}