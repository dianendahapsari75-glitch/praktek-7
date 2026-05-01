// Custom Exception untuk validasi nama mahasiswa
// Kelas ini memperluas (extends) Exception agar bisa digunakan sebagai Checked Exception
public class InvalidNameException extends Exception {

    // Constructor menerima pesan error dan meneruskannya ke parent class (Exception)
    public InvalidNameException(String message) {
        super(message);
    }
}