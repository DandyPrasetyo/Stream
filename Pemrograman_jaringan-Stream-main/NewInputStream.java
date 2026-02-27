import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;

public class NewInputStream {

    public static void main(String[] args) {

        String path = "praktek1.txt";

        System.out.println("=========================================");
        System.out.println("        PROGRAM PEMBACA FILE STREAM      ");
        System.out.println("=========================================");

        try {

            File file = new File(path);

            // Jika file belum ada → buat otomatis
            if (!file.exists()) {
                file.createNewFile();
                FileWriter writer = new FileWriter(file);
                writer.write("File baru dibuat otomatis.\n");
                writer.write("Silakan isi data terlebih dahulu.\n");
                writer.close();
                System.out.println("File belum ada, file baru berhasil dibuat.\n");
            }

            InputStream ia = new FileInputStream(file);

            int data;
            StringBuilder isi = new StringBuilder();

            while ((data = ia.read()) != -1) {
                isi.append((char) data);
            }

            ia.close();

            System.out.println("Isi File:\n");
            System.out.println(isi.toString());

            System.out.println("=========================================");
            System.out.println("Pembacaan selesai tanpa error.");
            System.out.println("=========================================");

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}