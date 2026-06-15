import java.util.Random;

public class SerialArraySum {
    public static void main(String[] args) {
        // Menentukan ukuran array sebanyak 100.000.000 elemen
        int size = 100_000_000;
        int[] data = new int[size];
        
        // Mengisi array dengan angka acak dari 1 sampai 100 menggunakan nilai seed 123
        Random random = new Random(123);
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(100) + 1;
        }
        
        // Mencatat waktu mulai sebelum proses penjumlahan
        long startTime = System.nanoTime();
        long total = 0;
        
        // Menjumlahkan seluruh elemen array secara berurutan menggunakan satu thread
        for (int value : data) {
            total += value;
        }
        
        // Mencatat waktu selesai setelah proses penjumlahan selesai
        long endTime = System.nanoTime();
        
        // Menghitung durasi waktu eksekusi (konversi nanodetik ke milidetik)
        double duration = (endTime - startTime) / 1_000_000.0;
        
        // Menampilkan hasil penjumlahan dan waktu eksekusi pada layar
        System.out.println("== PENJUMLAHAN SERIAL ==");
        System.out.println("Jumlah Total: " + total);
        System.out.println("Waktu Eksekusi : " + duration + " ms");
    }
}