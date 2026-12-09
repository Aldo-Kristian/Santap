# SCRIPT VIDEO — Demo Santap (3–5 menit)

Naskah ini dibuat untuk demo durasi **±4 menit 30 detik**. Kalimat ditulis
santai agar mudah diucapkan. Kolom durasi adalah perkiraan.

| Waktu | Bagian | Yang ditampilkan | Kalimat yang diucapkan |
|---|---|---|---|
| 0:00–0:15 | Pembuka + splash | Buka aplikasi dari launcher; splash logo Santap muncul lalu masuk ke daftar. | “Halo, ini **Santap — Galeri Resep Nusantara**. Aplikasi ini berisi dua belas resep Indonesia yang tersimpan lokal, jadi bisa dibuka tanpa internet.” |
| 0:15–0:35 | Highlight aplikasi | Tampilkan toolbar oranye, search bar membulat, chip kategori, dan grid kartu. | “Di halaman utama ada toolbar terracotta, pencarian, filter kategori, dan daftar resep dengan staggered grid dua kolom. Tinggi fotonya sengaja berbeda-beda supaya terlihat dinamis.” |
| 0:35–0:55 | Scroll grid | Scroll pelan ke bawah, tunjukkan kartu dengan judul max dua baris, nama kontributor, dan tombol hati. | “Setiap kartu berisi foto, judul maksimal dua baris, dan nama kontributor. Tombol hati di pojok foto bisa langsung dipakai untuk menyimpan favorit.” |
| 0:55–1:20 | Search real-time | Ketik **“ayam”** perlahan; tunjukkan hasil menyempit. Hapus dengan tombol X. | “Pencarian berjalan real-time. Saya ketik ‘ayam’, dan daftar langsung difilter berdasarkan judul, penulis, atau kategori. Tombol silang mengosongkan pencarian.” |
| 1:20–1:45 | Chip filter | Pilih chip **Sup**, lalu **Dessert**, lalu **Favorit**. Tunjukkan hasil berubah. | “Selain pencarian, ada chip kategori: Semua, Nasi, Sup, Sate, Salad, Dessert, Lainnya, dan Favorit. Filter ini bisa dikombinasikan dengan kata kunci.” |
| 1:45–2:05 | Empty state + fade-in | Ketik kata yang tidak ada, misalnya **“sushi”**, tunggu empty state memudar masuk, lalu tekan **Reset pencarian**. | “Kalau hasilnya kosong, muncul empty state dengan animasi fade-in tiga ratus milidetik. Tombol ‘Reset pencarian’ mengosongkan kata kunci sekaligus memilih kembali chip Semua.” |
| 2:05–2:30 | Buka detail + shared element | Tekan kartu **Rendang Daging Sapi**; tunjukkan foto kartu membesar ke halaman detail. | “Saat kartu dibuka, foto melakukan shared element transition ke halaman detail. Di sini ada judul, penulis, kategori, durasi, porsi, kartu bahan, dan langkah bernomor.” |
| 2:30–2:55 | Pinch zoom + double-tap | Di foto detail: double-tap untuk zoom, pinch untuk memperbesar/memperkecil, geser foto. | “Fotonya bisa di-zoom. Double-tap untuk memperbesar, pinch dua jari untuk mengatur skala, lalu geser untuk melihat bagian lain.” |
| 2:55–3:15 | Favorit | Tekan ikon hati di toolbar detail (berubah penuh), kembali, buka chip **Favorit**, tunjukkan jumlah berubah. | “Hati di toolbar menyimpan resep ke Room. Perubahannya langsung terlihat di daftar. Kalau saya buka chip Favorit, resep yang tadi ditandai ikut muncul.” |
| 3:15–3:35 | Dark mode | Buka pengaturan sistem, aktifkan **Dark theme**, kembali ke Santap; tunjukkan daftar dan detail tetap rapi. | “Aplikasi mengikuti tema sistem. Di mode gelap, palet berubah ke cokelat hangat dengan aksen oranye yang lebih lembut, dan kontras teks tetap nyaman dibaca.” |
| 3:35–4:15 | Kode soal c, d, e | Buka Android Studio: `item_recipe.xml`, `MainActivity.setupRecyclerView()`, dan `checkEmptyState()`. Sorot bagian penting. | “Untuk soal c, kartu memakai MaterialCardView dengan foto rasio dinamis, judul dua baris, dan tombol favorit empat puluh delapan dp. Soal d ada di `setupRecyclerView`: StaggeredGridLayoutManager dua kolom vertikal, `GAP_HANDLING_NONE`, adapter dengan DiffUtil. Soal e ada di `checkEmptyState`: fade-in tiga ratus milidetik saat daftar kosong, dan langsung disembunyikan saat ada data. Method ini dipanggil dari observer LiveData, jadi selalu ikut berubah setelah pencarian, filter, atau favorit.” |
| 4:15–4:30 | Penutup | Kembali ke grid; tunjukkan nama Santap dan tagline. | “Semua data disimpan offline dengan Room, dan dokumentasi lengkap ada di README. Terima kasih, ini demo **Santap — Galeri Resep Nusantara**.” |

## Tips pengambilan video

- Rekam dalam **portrait** untuk daftar, lalu **rotate ke landscape** sekali di
  tengah video untuk memperlihatkan grid otomatis menjadi 3 kolom.
- Saat memperlihatkan empty state, tunggu animasi selesai (sekitar 300 ms)
  sebelum bicara agar fade-in terlihat.
- Untuk zoom, lakukan double-tap dulu, jeda 1 detik, baru pinch.
- Rekam bagian kode dengan ukuran font editor ±16–18 pt agar terbaca di video.
- Pastikan emulator/perangkat tidak menampilkan keyboard saat merekam detail.
