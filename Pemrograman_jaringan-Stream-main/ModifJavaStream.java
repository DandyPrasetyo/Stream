import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ModifJavaStream {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String path = "praktek2.txt"; // Lebih aman (file di folder project)

        System.out.println("========================================");
        System.out.println("     PROGRAM PENAMBAHAN DATA KE FILE    ");
        System.out.println("========================================");

        try {

            File file = new File(path);

            // Jika file belum ada → buat otomatis
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File baru berhasil dibuat.\n");
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));

            System.out.print("Masukkan teks yang ingin ditambahkan : ");
            String teks = input.nextLine();

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            String waktu = now.format(format);

            writer.write("[" + waktu + "] " + teks);
            writer.newLine();
            writer.close();

            System.out.println("----------------------------------------");
            System.out.println("✔ Data berhasil ditambahkan!");
            System.out.println("Lokasi file : " + file.getAbsolutePath());
            System.out.println("Jumlah karakter : " + teks.length());
            System.out.println("========================================");

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        input.close();
    }
}