# SCREENSHOTS — Santap

Screenshot yang sudah tersedia di folder ini (diambil pada perangkat Android 14,
mode gelap):

| File | Isi |
|---|---|
| `01_daftar_gelap.png` | Halaman daftar resep mode gelap: toolbar oranye, search bar membulat, chip kategori, staggered grid 2 kolom, dan tombol favorit. |
| `02_detail_gelap.png` | Halaman detail resep mode gelap: foto full-width, judul, penulis, kategori, kartu durasi & porsi, serta awal kartu bahan. |

## Screenshot tambahan yang disarankan

- `03_daftar_terang.png` — daftar resep mode terang.
- `04_search_ayam.png` — hasil pencarian “ayam”.
- `05_empty_state.png` — empty state “Resep tidak ditemukan”.
- `06_favorit.png` — chip Favorit aktif.
- `07_zoom.png` — foto detail sedang di-zoom.
- `08_landscape_3_kolom.png` — grid landscape 3 kolom.
- `09_kode_item_recipe.png` — potongan `item_recipe.xml`.
- `10_kode_setup_recycler.png` — potongan `setupRecyclerView()`.
- `11_kode_empty_state.png` — potongan `checkEmptyState()`.

## Cara mengambil lewat adb

```bash
adb exec-out screencap -p > screenshots/03_daftar_terang.png
adb shell cmd uimode night yes   # mode gelap
adb shell cmd uimode night no    # mode terang
```
