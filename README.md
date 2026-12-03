# Tugas-UTS-Alpro-FATHAN-QEIS
Program Sistem Penilaian Mahasiswa, menggunakan bahasa java, oleh M Fathan Qeis 2609076025

# Latar belakang
  Di kampus, nilai mahasiswa tidak datang dari satu ujian saja. Biasanya ada nilai tugas, UTS, dan UAS yang bobotnya beda-beda, lalu semuanya dihitung dulu jadi nilai akhir sebelum diubah ke huruf. Setelah itu masih ada hitungan IPK, yang ternyata bukan sekadar rata-rata biasa karena tiap mata kuliah punya jumlah SKS yang berbeda. Kalau semua itu dihitung satu per satu pakai kalkulator, apalagi untuk satu kelas yang isinya puluhan orang, prosesnya lama dan gampang keliru. Salah pencet satu angka saja, nilai huruf seseorang bisa ikut berubah.

  Dari situ muncul ide untuk membuat program sederhana dengan Java yang mengerjakan hitungan tersebut secara otomatis. Pengguna cukup memasukkan data mahasiswa beserta nilai tiap komponen, lalu program yang menentukan nilai akhir, nilai huruf, dan IPK-nya. Program juga bisa menampilkan transkrip, ranking IPK, dan sedikit statistik seperti rata-rata dan sebaran nilai huruf, supaya kondisi satu kelas bisa dilihat sekilas. Datanya disimpan ke file teks, jadi waktu program ditutup lalu dibuka lagi, data yang tadi sudah dimasukkan tidak hilang.

  Dalam pembuatannya saya memakai konsep yang dipelajari di mata kuliah Algoritma dan Pemrograman, yaitu percabangan, perulangan, ArrayList, dan class (Mahasiswa dan MataKuliah). Programnya masih berbasis teks di konsol dan belum memakai tampilan grafis. Tapi untuk ukuran tugas ini, menurut saya sudah cukup untuk menunjukkan bagaimana aturan penilaian bisa diubah menjadi kode yang benar-benar jalan.

# Algoritma
1. Mulai.
2. Siapkan Scanner dan list untuk menyimpan data mahasiswa.
3. Cek apakah file data_mahasiswa.txt ada.
   3.1 Jika ada, baca file baris per baris. Baris berawalan M dijadikan objek mahasiswa, dan baris berawalan K dijadikan mata kuliah milik mahasiswa yang NIM-nya          sesuai.
   3.2 Jika tidak ada, lanjut dengan data kosong.
4. Tampilkan menu utama (1 sampai 7, dan 0 untuk simpan dan keluar).
5. Baca pilihan menu. Ulangi sampai yang dimasukkan angka bulat antara 0 dan 7.
6. Cek pilihan:
   6.1 Pilihan 1, tambah mahasiswa:
   
       6.1.1 Baca NIM.
       6.1.2 Jika NIM sudah ada di list, tampilkan pesan gagal lalu kembali ke menu.
       6.1.3 Jika belum, baca nama dan prodi, lalu tambahkan objek mahasiswa baru ke list.
   6.2 Pilihan 2, lihat daftar:
   
       6.2.1 Jika list kosong, tampilkan pesan "belum ada data".
       6.2.2 Jika tidak, tampilkan NIM, nama, prodi, dan IPK tiap mahasiswa.
   6.3 Pilihan 3, input nilai:
   
       6.3.1 Baca NIM lalu cari mahasiswanya. Jika tidak ketemu, tampilkan pesan dan kembali ke menu.
       6.3.2 Baca nama mata kuliah, SKS (1 sampai 6), nilai tugas, nilai UTS, dan nilai UAS (masing-masing 0 sampai 100).
       6.3.3 Hitung nilai akhir = (0,3 × tugas) + (0,3 × UTS) + (0,4 × UAS).
       6.3.4 Tentukan nilai huruf: A jika ≥ 85, B jika ≥ 75, C jika ≥ 65, D jika ≥ 50, selain itu E. Bobotnya berturut-turut 4, 3, 2, 1, 0.
       6.3.5 Simpan mata kuliah itu ke daftar milik mahasiswa dan tampilkan nilai akhirnya.
   6.4 Pilihan 4, transkrip:
   
       6.4.1 Baca NIM lalu cari mahasiswanya.
       6.4.2 Tampilkan nilai akhir, huruf, dan bobot tiap mata kuliah.
       6.4.3 Hitung total SKS dan IPK = Σ(bobot × SKS) / Σ SKS.
       6.4.4 Tentukan predikat: Cum Laude jika IPK ≥ 3,5, Sangat Memuaskan jika ≥ 3,0, Memuaskan jika ≥ 2,5, selain itu Cukup.
   6.5 Pilihan 5, ranking:
   
       6.5.1 Salin list mahasiswa.
       6.5.2 Urutkan dari IPK tertinggi ke terendah.
       6.5.3 Tampilkan nomor urut, NIM, nama, dan IPK.
   6.6 Pilihan 6, statistik:
   
       6.6.1 Jumlahkan seluruh IPK dan catat IPK tertinggi serta terendah beserta namanya.
       6.6.2 Tampilkan jumlah mahasiswa dan rata-rata IPK.
       6.6.3 Hitung berapa kali tiap nilai huruf muncul di semua mata kuliah, lalu tampilkan sebagai grafik batang sederhana.
   6.7 Pilihan 7, hapus mahasiswa:
   
       6.7.1 Baca NIM lalu cari mahasiswanya.
       6.7.2 Minta konfirmasi (y/n).
       6.7.3 Jika y, hapus dari list. Jika n, batalkan.
   6.8 Pilihan 0, keluar: tulis seluruh data ke file data_mahasiswa.txt, lalu tampilkan pesan perpisahan.
8. Jika pilihan bukan 0, kembali ke langkah 4.
9. Selesai.

# Flowchart

<img width="520" height="1272" alt="utsalpro drawio" src="https://github.com/user-attachments/assets/260a58a3-5c7b-41b4-b0e6-b9eb9c8c2e47" />
