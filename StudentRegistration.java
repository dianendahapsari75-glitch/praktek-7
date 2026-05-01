public class StudentRegistration {

    // Method register dengan throws dua Custom Exception
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {

        // VALIDASI 1: Cek apakah nama kosong
        // Bom meledak di sini karena nama tidak boleh berupa string kosong ""
        if (nama.isEmpty()) {
            // throw ini memicu InvalidNameException — nama wajib diisi sebelum bisa mendaftar
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // VALIDASI 2: Cek apakah umur berada di luar rentang yang diizinkan (< 16 atau > 60)
        // Bom meledak di sini karena universitas hanya menerima mahasiswa berumur 16–60 tahun
        if (umur < 16 || umur > 60) {
            // throw ini memicu InvalidAgeException — umur tidak memenuhi syarat pendaftaran universitas
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Jika lolos semua validasi, cetak pesan keberhasilan
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}