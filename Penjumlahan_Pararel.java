import java.util.Random;
import java.util.concurrent.*;

public class ParallelArraySum {
    
    // Membuat tugas (task) menggunakan kelas Callable untuk menghitung jumlah pada setiap bagian array
    static class SumTask implements Callable<Long> {
        private final int[] data;
        private final int start;
        private final int end;
        
        public SumTask(int[] data, int start, int end) {
            this.data = data;
            this.start = start;
            this.end = end;
        }
        
        @Override
        public Long call() {
            long sum = 0;
            // Menjumlahkan elemen array sesuai batas bagian potongan yang ditugaskan
            for (int i = start; i < end; i++) {
                sum += data[i];
            }
            return sum;
        }
    }
    
    public static void main(String[] args) throws Exception {
        // Menentukan ukuran array sebanyak 100.000.000 elemen
        int size = 100_000_000;
        int[] data = new int[size];
        
        // Mengisi array dengan angka acak dari 1 sampai 100
        Random random = new Random(123);
        for (int i = 0; i < size; i++) {
            data[i] = random.nextInt(100) + 1;
        }
        
        // Menentukan jumlah thread berdasarkan jumlah inti prosesor yang tersedia
        int numberOfThreads = Runtime.getRuntime().availableProcessors();
        
        // Membuat thread pool menggunakan ExecutorService
        ExecutorService executor = Executors.newFixedThreadPool(numberOfThreads);
        
        // Mencatat waktu mulai sebelum proses paralel dijalankan
        long startTime = System.nanoTime();
        
        // Membuat wadah array Future untuk mengambil hasil perhitungan dari setiap thread
        Future<Long>[] futures = new Future[numberOfThreads];
        
        // Membagi total ukuran array menjadi beberapa bagian yang sama besar
        int chunkSize = size / numberOfThreads;
        
        // Mengirimkan seluruh task ke ExecutorService untuk dijalankan secara paralel
        for (int i = 0; i < numberOfThreads; i++) {
            int start = i * chunkSize;
            // Menangani sisa pembagian data untuk potongan thread terakhir
            int end = (i == numberOfThreads - 1) ? size : start + chunkSize;
            
            futures[i] = executor.submit(new SumTask(data, start, end));
        }
        
        // Menjumlahkan seluruh hasil parsial dari semua thread menjadi satu nilai total akhir
        long total = 0;
        for (Future<Long> future : futures) {
            total += future.get();
        }
        
        // Mencatat waktu selesai setelah proses penggabungan nilai rampung
        long endTime = System.nanoTime();
        
        // Mematikan layanan executor agar program berhenti dengan bersih dari memori
        executor.shutdown();
        
        // Menghitung durasi total waktu eksekusi dalam satuan milidetik
        double duration = (endTime - startTime) / 1_000_000.0;
        
        // Menampilkan jumlah thread, hasil penjumlahan, dan waktu eksekusi pada layar
        System.out.println("== PENJUMLAHAN PARALEL ==");
        System.out.println("Jumlah Thread: " + numberOfThreads);
        System.out.println("Jumlah Total: " + total);
        System.out.println("Waktu Eksekusi : " + duration + " ms");
    }
}