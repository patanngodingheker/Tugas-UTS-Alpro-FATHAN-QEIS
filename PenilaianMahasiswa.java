import java.io.*;
import java.util.*;

public class PenilaianMahasiswa {

    static class MataKuliah {
        String nama;
        int sks;
        double tugas, uts, uas;

        MataKuliah(String nama, int sks, double tugas, double uts, double uas) {
            this.nama = nama;
            this.sks = sks;
            this.tugas = tugas;
            this.uts = uts;
            this.uas = uas;
        }

        double nilaiAkhir() {
            return tugas * 0.3 + uts * 0.3 + uas * 0.4;
        }

        String huruf() {
            double n = nilaiAkhir();
            if (n >= 85) return "A";
            if (n >= 75) return "B";
            if (n >= 65) return "C";
            if (n >= 50) return "D";
            return "E";
        }

        double bobot() {
            String h = huruf();
            return h.equals("A") ? 4 : h.equals("B") ? 3 : h.equals("C") ? 2 : h.equals("D") ? 1 : 0;
        }
    }

    static class Mahasiswa {
        String nim, nama, prodi;
        List<MataKuliah> daftarMk = new ArrayList<>();

        Mahasiswa(String nim, String nama, String prodi) {
            this.nim = nim;
            this.nama = nama;
            this.prodi = prodi;
        }

        int totalSks() {
            int total = 0;
            for (MataKuliah mk : daftarMk) total += mk.sks;
            return total;
        }

        double ipk() {
            double mutu = 0;
            int sks = totalSks();
            for (MataKuliah mk : daftarMk) mutu += mk.bobot() * mk.sks;
            return sks == 0 ? 0 : mutu / sks;
        }

        String predikat() {
            double ipk = ipk();
            if (ipk >= 3.5) return "Cum Laude";
            if (ipk >= 3.0) return "Sangat Memuaskan";
            if (ipk >= 2.5) return "Memuaskan";
            return "Cukup";
        }
    }

    static List<Mahasiswa> data = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE = "data_mahasiswa.txt";

    public static void main(String[] args) {
        muatData();
        int pilih;
        do {
            System.out.println("\n===== SISTEM PENILAIAN MAHASISWA =====");
            System.out.println("1. Tambah mahasiswa");
            System.out.println("2. Lihat daftar mahasiswa");
            System.out.println("3. Input nilai mata kuliah");
            System.out.println("4. Transkrip nilai");
            System.out.println("5. Ranking IPK");
            System.out.println("6. Statistik");
            System.out.println("7. Hapus mahasiswa");
            System.out.println("0. Simpan & keluar");
            pilih = bacaInt("Pilih menu", 0, 7);
            System.out.println();

            switch (pilih) {
                case 1 -> tambahMahasiswa();
                case 2 -> lihatDaftar();
                case 3 -> inputNilai();
                case 4 -> transkrip();
                case 5 -> ranking();
                case 6 -> statistik();
                case 7 -> hapus();
                case 0 -> {
                    simpanData();
                    System.out.println("Data tersimpan. Sampai jumpa!");
                }
            }
        } while (pilih != 0);
    }

    static void tambahMahasiswa() {
        String nim = bacaString("NIM");
        if (cariNim(nim) != null) { System.out.println("NIM sudah terdaftar!"); return; }
        String nama = bacaString("Nama");
        String prodi = bacaString("Prodi");
        data.add(new Mahasiswa(nim, nama, prodi));
        System.out.println("Mahasiswa berhasil ditambahkan.");
    }

    static void lihatDaftar() {
        if (data.isEmpty()) { System.out.println("Belum ada data."); return; }
        System.out.printf("%-4s %-12s %-22s %-18s %5s%n", "No", "NIM", "Nama", "Prodi", "IPK");
        System.out.println("-".repeat(65));
        int no = 1;
        for (Mahasiswa m : data) {
            System.out.printf("%-4d %-12s %-22s %-18s %5.2f%n", no++, m.nim, m.nama, m.prodi, m.ipk());
        }
    }

    static void inputNilai() {
        Mahasiswa m = pilihMahasiswa();
        if (m == null) return;

        String namaMk = bacaString("Nama mata kuliah");
        int sks = bacaInt("SKS (1-6)", 1, 6);
        double tugas = bacaDouble("Nilai tugas (0-100)");
        double uts = bacaDouble("Nilai UTS   (0-100)");
        double uas = bacaDouble("Nilai UAS   (0-100)");

        MataKuliah mk = new MataKuliah(namaMk, sks, tugas, uts, uas);
        m.daftarMk.add(mk);
        System.out.printf("Nilai akhir: %.2f | Huruf: %s%n", mk.nilaiAkhir(), mk.huruf());
    }

    static void transkrip() {
        Mahasiswa m = pilihMahasiswa();
        if (m == null) return;

        System.out.println("NIM   : " + m.nim);
        System.out.println("Nama  : " + m.nama);
        System.out.println("Prodi : " + m.prodi);
        if (m.daftarMk.isEmpty()) {
            System.out.println("Belum ada nilai.");
            return;
        }
        System.out.printf("%n%-4s %-22s %4s %8s %6s %6s%n", "No", "Mata Kuliah", "SKS", "Akhir", "Huruf", "Bobot");
        System.out.println("-".repeat(56));
        int no = 1;
        for (MataKuliah mk : m.daftarMk) {
            System.out.printf("%-4d %-22s %4d %8.2f %6s %6.1f%n",
                    no++, mk.nama, mk.sks, mk.nilaiAkhir(), mk.huruf(), mk.bobot());
        }
        System.out.println("-".repeat(56));
        System.out.println("Total SKS : " + m.totalSks());
        System.out.printf("IPK       : %.2f%n", m.ipk());
        System.out.println("Predikat  : " + m.predikat());
    }

    static void ranking() {
        if (data.isEmpty()) { System.out.println("Belum ada data."); return; }
        List<Mahasiswa> urut = new ArrayList<>(data);
        urut.sort((a, b) -> Double.compare(b.ipk(), a.ipk()));

        System.out.printf("%-6s %-12s %-22s %5s%n", "Rank", "NIM", "Nama", "IPK");
        System.out.println("-".repeat(50));
        int rank = 1;
        for (Mahasiswa m : urut) {
            System.out.printf("%-6d %-12s %-22s %5.2f%n", rank++, m.nim, m.nama, m.ipk());
        }
    }

    static void statistik() {
        if (data.isEmpty()) { System.out.println("Belum ada data."); return; }
        double total = 0, max = -1, min = 5;
        String terbaik = "", terendah = "";
        for (Mahasiswa m : data) {
            double ipk = m.ipk();
            total += ipk;
            if (ipk > max) { max = ipk; terbaik = m.nama; }
            if (ipk < min) { min = ipk; terendah = m.nama; }
        }

        System.out.println("Jumlah mahasiswa : " + data.size());
        System.out.printf("Rata-rata IPK    : %.2f%n", total / data.size());
        System.out.printf("IPK tertinggi    : %.2f (%s)%n", max, terbaik);
        System.out.printf("IPK terendah     : %.2f (%s)%n", min, terendah);

        // Distribusi nilai huruf dari semua mata kuliah
        Map<String, Integer> distribusi = new TreeMap<>();
        for (Mahasiswa m : data) {
            for (MataKuliah mk : m.daftarMk) {
                distribusi.merge(mk.huruf(), 1, Integer::sum);
            }
        }
        System.out.println("\nDistribusi nilai huruf:");
        for (Map.Entry<String, Integer> e : distribusi.entrySet()) {
            System.out.printf("  %s | %-15s %d%n", e.getKey(), "#".repeat(e.getValue()), e.getValue());
        }
    }

    static void hapus() {
        Mahasiswa m = pilihMahasiswa();
        if (m == null) return;
        System.out.print("Yakin hapus " + m.nama + "? (y/n): ");
        if (sc.nextLine().trim().equalsIgnoreCase("y")) { data.remove(m); System.out.println("Data dihapus."); }
    }

    static void simpanData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Mahasiswa m : data) {
                pw.println("M;" + m.nim + ";" + m.nama + ";" + m.prodi);
                for (MataKuliah mk : m.daftarMk) {
                    pw.println("K;" + m.nim + ";" + mk.nama + ";" + mk.sks + ";"
                            + mk.tugas + ";" + mk.uts + ";" + mk.uas);
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan: " + e.getMessage());
        }
    }

    static void muatData() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] p = baris.split(";");
                if (p[0].equals("M")) {
                    data.add(new Mahasiswa(p[1], p[2], p[3]));
                } else if (p[0].equals("K")) {
                    Mahasiswa m = cariNim(p[1]);
                    if (m != null) {
                        m.daftarMk.add(new MataKuliah(p[2], Integer.parseInt(p[3]),
                                Double.parseDouble(p[4]), Double.parseDouble(p[5]),
                                Double.parseDouble(p[6])));
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }

    static Mahasiswa cariNim(String nim) {
        for (Mahasiswa m : data) {
            if (m.nim.equals(nim)) return m;
        }
        return null;
    }

    static Mahasiswa pilihMahasiswa() {
        if (data.isEmpty()) {
            System.out.println("Belum ada data mahasiswa.");
            return null;
        }
        Mahasiswa m = cariNim(bacaString("Masukkan NIM"));
        if (m == null) System.out.println("NIM tidak ditemukan!");
        return m;
    }

    static String bacaString(String label) {
        while (true) {
            System.out.print(label + ": ");
            String s = sc.nextLine().trim();
            if (!s.isEmpty() && !s.contains(";")) return s;
            System.out.println("  Input tidak boleh kosong / mengandung ';'.");
        }
    }

    static int bacaInt(String label, int min, int max) {
        while (true) {
            System.out.print(label + ": ");
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) { }
            System.out.println("  Masukkan angka " + min + " - " + max + ".");
        }
    }

    static double bacaDouble(String label) {
        while (true) {
            System.out.print(label + ": ");
            try {
                double v = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
                if (v >= 0 && v <= 100) return v;
            } catch (NumberFormatException ignored) { }
            System.out.println("  Masukkan angka 0 - 100.");
        }
    }
}
