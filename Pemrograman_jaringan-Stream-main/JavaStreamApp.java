import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class JavaStreamApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("        MINI FILE WRITER APPLICATION     ");
        System.out.println("=========================================");

        System.out.print("Masukkan nama file (tanpa .txt) : ");
        String namaFile = input.nextLine();

        // Simpan di folder project (lebih aman)
        String path = namaFile + ".txt";

        try {

            File file = new File(path);

            // Jika file belum ada → buat otomatis
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File baru berhasil dibuat.\n");
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));

            while (true) {

                System.out.println("\nKetik pesan (ketik 'exit' untuk keluar)");
                System.out.print("Input : ");
                String pesan = input.nextLine();

                if (pesan.equalsIgnoreCase("exit")) {
                    break;
                }

                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
                String waktu = now.format(format);

                writer.write("[" + waktu + "] " + pesan);
                writer.newLine();
                writer.flush();

                System.out.println("✔ Data berhasil ditambahkan!");
            }

            writer.close();

            System.out.println("\n=========================================");
            System.out.println("Program selesai tanpa error.");
            System.out.println("Lokasi file : " + file.getAbsolutePath());
            System.out.println("=========================================");

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        input.close();
    }
}