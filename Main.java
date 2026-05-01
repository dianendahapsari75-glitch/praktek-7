public class Main {

    public static void main(String[] args) {

        StudentRegistration registrasi = new StudentRegistration();

        // ============================================================
        // UJI COBA 1: Data valid → seharusnya berhasil
        // ============================================================
        System.out.println("--- Uji Coba 1: Data Valid ---");
        try {
            registrasi.register("Budi Santoso", 20);

        // Catch pertama: menangkap InvalidNameException (nama kosong)
        } catch (InvalidNameException e) {
            System.out.println("ERROR Nama: " + e.getMessage());

        // Catch kedua: menangkap InvalidAgeException (umur tidak valid)
        } catch (InvalidAgeException e) {
            System.out.println("ERROR Umur: " + e.getMessage());
        }

        // ============================================================
        // UJI COBA 2: Nama kosong → harus memicu InvalidNameException
        // ============================================================
        System.out.println("\n--- Uji Coba 2: Nama Kosong ---");
        try {
            registrasi.register("", 22);

        // Catch pertama: menangkap InvalidNameException
        // Bom meledak di sini karena nama dikirim sebagai string kosong ""
        } catch (InvalidNameException e) {
            System.out.println("ERROR Nama: " + e.getMessage());

        // Catch kedua: menangkap InvalidAgeException (tidak akan terpicu di uji ini)
        } catch (InvalidAgeException e) {
            System.out.println("ERROR Umur: " + e.getMessage());
        }

        // ============================================================
        // UJI COBA 3: Umur di bawah 16 → harus memicu InvalidAgeException
        // ============================================================
        System.out.println("\n--- Uji Coba 3: Umur Tidak Valid ---");
        try {
            registrasi.register("Siti Rahayu", 14);

        // Catch pertama: menangkap InvalidNameException (tidak akan terpicu di uji ini)
        } catch (InvalidNameException e) {
            System.out.println("ERROR Nama: " + e.getMessage());

        // Catch kedua: menangkap InvalidAgeException
        // Bom meledak di sini karena umur 14 < 16, tidak memenuhi syarat universitas
        } catch (InvalidAgeException e) {
            System.out.println("ERROR Umur: " + e.getMessage());
        }
    }
}