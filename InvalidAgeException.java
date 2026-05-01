// Custom Exception untuk validasi umur mahasiswa
// Kelas ini memperluas (extends) Exception agar bisa digunakan sebagai Checked Exception
public class InvalidAgeException extends Exception {

    // Constructor menerima pesan error dan meneruskannya ke parent class (Exception)
    public InvalidAgeException(String message) {
        super(message);
    }
}