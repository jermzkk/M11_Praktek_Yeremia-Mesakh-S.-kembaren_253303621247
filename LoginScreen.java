import javax.swing.*;
import java.awt.*;

public class LoginScreen {
    public static void main(String[] args) {
        // 1. Membuat JFrame (Jendela Utama)
        JFrame jendela = new JFrame("Sistem Login Rahasia");
        jendela.setSize(350, 200);
        jendela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 2. Membuat JPanel dengan GridLayout (3 Baris, 2 Kolom)
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(3, 2));

        // 3. Membuat Komponen GUI
        JLabel lblUsername = new JLabel("Username:");
        JTextField txtUsername = new JTextField();

        JLabel lblPassword = new JLabel("Password:");
        JTextField txtPassword = new JTextField(); // Menggunakan JTextField sesuai instruksi soal

        JLabel lblKosong = new JLabel(""); // Label kosong untuk penyeimbang grid
        JButton btnLogin = new JButton("Login");

        // 4. Menyusun Komponen ke dalam Panel (Berurutan sesuai Grid)
        // Baris 1
        panelForm.add(lblUsername);
        panelForm.add(txtUsername);
        
        // Baris 2
        panelForm.add(lblPassword);
        panelForm.add(txtPassword);
        
        // Baris 3
        panelForm.add(lblKosong);
        panelForm.add(btnLogin);

        // 5. Desain Controller (Listener Lambda pada tombol Login)
        btnLogin.addActionListener(e -> {
            // Mengambil (Get) teks dari kolom input
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            // SYARAT MUTLAK: Logika IF-ELSE untuk memeriksa keamanan data login
            // Memeriksa apakah username bernilai "admin" DAN password bernilai "12345"
            if (username.equals("admin") && password.equals("12345")) {
                // Jika benar, munculkan pop-up pesan Sukses
                JOptionPane.showMessageDialog(null, "Login Berhasil! Selamat Datang!");
            } else {
                // Jika salah, munculkan pop-up pesan Gagal
                JOptionPane.showMessageDialog(null, "Login Gagal! Periksa kembali data Anda!");
            }
        });

        // 6. Memasukkan panel ke dalam frame dan menampilkannya
        jendela.add(panelForm);
        jendela.setVisible(true); // Diletakkan di paling akhir agar komponen terender sempurna
    }
}