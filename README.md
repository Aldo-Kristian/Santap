# Santap - Galeri Resep Nusantara

Aplikasi Android **Java** untuk menjelajahi resep Nusantara secara **offline**: daftar resep berbentuk staggered grid dan halaman detail dengan foto yang dapat di-zoom.

| Identitas | Keterangan |
|---|---|
| **Nama** | Aldo Kristian |
| **NIM** | 2532015 |
| **Kelas** | 3TIMA |
| **Mata Kuliah** | Pemrograman Mobile (3 sks) |
| **Program / Semester** | Teknologi Informatika / 3 |
| **Dosen Penguji** | Syaeful Anas Aklani, M.Kom |
| **Ujian** | UAS Ganjil, Tahun Akademik 2026/2027 |

## Daftar Isi

- [Tentang Aplikasi](#tentang-aplikasi)
- [Screenshot](#screenshot)
- [Video Demo](#video-demo)
- [Fitur](#fitur)
- [Jawaban UAS](#jawaban-uas)
  - [a. 2 Prinsip UI dan 2 Prinsip UX (20 poin)](#a-2-prinsip-ui-dan-2-prinsip-ux-20-poin)
  - [b. Palet Warna (20 poin)](#b-palet-warna-20-poin)
  - [c. XML Layout Item Card (20 poin)](#c-xml-layout-item-card-20-poin)
  - [d. Inisialisasi RecyclerView dan StaggeredGridLayoutManager (20 poin)](#d-inisialisasi-recyclerview-dan-staggeredgridlayoutmanager-20-poin)
  - [e. Method checkEmptyState() (20 poin)](#e-method-checkemptystate-20-poin)
- [Cara Menjalankan](#cara-menjalankan)
- [Struktur Folder](#struktur-folder)
- [Teknologi & Library](#teknologi--library)
- [Catatan Keputusan](#catatan-keputusan)

## Tentang Aplikasi

**Santap** adalah aplikasi galeri resep berbasis Android yang menampilkan **12 resep Indonesia/populer** dari database lokal **Room**, sehingga seluruh konten tetap dapat dibuka tanpa koneksi internet. Aplikasi memiliki dua halaman utama: halaman **daftar resep** dengan **staggered grid** (2 kolom portrait, 3 kolom landscape), pencarian real-time, dan filter kategori; serta halaman **detail resep** dengan foto full-width yang mendukung **pinch-to-zoom** dan **double-tap**, kartu durasi & porsi, daftar bahan, dan langkah memasak bernomor.

Nama **“Santap”** dipilih karena merupakan kata Indonesia yang berarti makan atau menikmati hidangan. Kata ini pendek, mudah diingat, dan langsung memberi kesan kuliner yang hangat tanpa terasa terlalu formal.

[Versi PDF jawaban](docs/JAWABAN_UAS_Santap.pdf)

## Screenshot

Screenshot berikut diambil dari aplikasi pada perangkat Android 14 (API 34) dalam mode gelap.

| Daftar resep — mode gelap | Detail resep — mode gelap |
|---|---|
| ![Daftar resep Santap mode gelap](screenshots/01_daftar_gelap.png) | ![Detail resep Santap mode gelap](screenshots/02_detail_gelap.png) |

<!-- TODO: tambahkan screenshot mode terang, hasil pencarian, empty state, landscape, dan potongan kode bila diperlukan. -->

## Video Demo

Link video: (isi setelah upload)

## Fitur

### Fitur inti
- **Daftar resep berbentuk staggered grid** dengan 2 kolom di portrait dan 3 kolom di landscape (resource integer `grid_span_count`).
- **Search real-time** yang memfilter judul, penulis, dan kategori tanpa membedakan huruf besar/kecil.
- **Toolbar oranye** dengan nama **Santap** dan tagline **Galeri Resep Nusantara**, dilengkapi search bar membulat.
- **Kartu resep** berisi foto, judul maksimal 2 baris, dan nama kontributor.
- **Detail resep** dengan foto full-width yang mendukung **pinch-to-zoom** dan **double-tap** (PhotoView).
- **Data lokal Room** berisi **12 resep** Indonesia/populer, diisi melalui `RoomDatabase.Callback.onCreate`; aplikasi berjalan offline.
- **Glide** memuat foto lokal dengan `placeholder_food` dan `error_food`.

### Fitur ekstra
- **Chip filter kategori**: Semua, Nasi, Sup, Sate, Salad, Dessert, Lainnya, dan **Favorit**; dapat dikombinasikan dengan pencarian.
- **Empty state** `emptyStateView` dengan ilustrasi vector, teks “Resep tidak ditemukan”, tombol **Reset pencarian**, dan animasi **fade-in 300 ms**.
- **Favorit tersimpan di Room**; ikon hati tersedia di kartu dan toolbar detail, dengan animasi scale/bounce saat ditekan.
- **Shared element transition** dari foto kartu ke foto detail (`transitionName = "photo_" + id`).
- **Skeleton/shimmer** berbasis animasi alpha saat data pertama kali dimuat.
- **Dark mode** mengikuti tema sistem dengan palet `values-night`.
- **Splash screen** `core-splashscreen` dengan logo Santap.
- **Ikon launcher adaptif** (termasuk `monochrome` untuk Material You) dan ikon PNG fallback untuk API 24–25.
- **Pull-to-refresh** dengan `SwipeRefreshLayout` serta **animasi item masuk** di RecyclerView.
- **Aksesibilitas**: `contentDescription` pada gambar/tombol, target sentuh minimal 48dp, dan kontras teks WCAG AA.
- **State rotasi** untuk query, kategori, dan posisi scroll tidak hilang.
- **12 foto offline** di `res/drawable-nodpi/` dengan rasio bervariasi.

## Jawaban UAS

### a. 2 Prinsip UI dan 2 Prinsip UX (20 poin)

#### UI 1 — Visual Hierarchy

| Aspek | Penjelasan |
|---|---|
| **Definisi** | Pengaturan ukuran, warna, dan posisi elemen agar mata pengguna tertuju ke hal terpenting lebih dulu. |
| **Alasan** | Aplikasi makanan dinilai pertama lewat mata; foto harus menjadi fokus, sedangkan teks menjadi pendukung. |
| **Penerapan di Santap** | Foto besar di bagian atas kartu dengan tinggi bervariasi (staggered), judul tebal 14sp maksimal 2 baris, dan nama penulis berukuran lebih kecil serta lebih redup. Di halaman detail, foto zoomable full-width muncul lebih dulu, lalu kartu durasi/porsi, bahan, dan langkah. |

#### UI 2 — Consistency

| Aspek | Penjelasan |
|---|---|
| **Definisi** | Elemen yang sama selalu tampil dan berperilaku sama di seluruh aplikasi. |
| **Alasan** | Tampilan menjadi profesional dan mengurangi beban berpikir pengguna karena tidak perlu mempelajari pola baru di setiap halaman. |
| **Penerapan di Santap** | Semua kartu memakai sudut 16dp dan elevasi yang sama, jarak antar kartu seragam melalui `GridSpacingDecoration`, warna hanya berasal dari palet Santap, komponen Material yang sama dipakai di daftar dan detail, serta mode terang dan gelap memakai struktur yang konsisten. |

#### UX 1 — Feedback & Visibility of System Status

| Aspek | Penjelasan |
|---|---|
| **Definisi** | Sistem memberi tahu apa yang sedang terjadi dan hasil tindakan pengguna secara cepat dan jelas. |
| **Alasan** | Tanpa umpan balik, pengguna bingung apakah aplikasi bekerja, macet, atau datanya memang kosong. |
| **Penerapan di Santap** | Ripple saat kartu disentuh, skeleton/shimmer saat memuat data, animasi ikon hati saat favorit diubah, serta empty state “Resep tidak ditemukan” dengan fade-in 300 ms dan tombol “Reset pencarian”. |

#### UX 2 — Simplicity & Learnability

| Aspek | Penjelasan |
|---|---|
| **Definisi** | Antarmuka ringkas dengan pola yang sudah dikenal sehingga pengguna baru langsung paham. |
| **Alasan** | Komunitas kuliner beragam usia dan latar belakang; aplikasi harus bisa dipakai tanpa tutorial. |
| **Penerapan di Santap** | Hanya ada dua halaman, satu kolom pencarian “Cari makanan...”, chip kategori satu ketukan, serta gestur yang familiar: pinch-to-zoom dan double-tap pada foto detail. |

### b. Palet Warna (20 poin)

Palet Santap dirancang **hangat dan menggugah selera**. Terracotta/oranye dipakai sebagai *primary* — seperti toolbar pada sampel soal, tetapi dibuat sedikit lebih dalam agar teks putih tetap terbaca. Aksen hijau daun memberi kesan segar, latar krem hangat menyerupai kertas buku resep, dan teks memakai charcoal (bukan hitam murni).

Nilai di bawah ini **diverifikasi langsung dari** `app/src/main/res/values/colors.xml` dan `app/src/main/res/values-night/colors.xml`.

#### Mode Terang

| Peran | Nama resource | Hex | Swatch |
|---|---|---|---|
| Primary | `santap_primary` | `#C2410C` | ![#C2410C](https://img.shields.io/badge/-%20%20%20%20%20-C2410C?style=flat-square) |
| Secondary | `santap_secondary` | `#2F7D32` | ![#2F7D32](https://img.shields.io/badge/-%20%20%20%20%20-2F7D32?style=flat-square) |
| Accent | `santap_accent` | `#E0A526` | ![#E0A526](https://img.shields.io/badge/-%20%20%20%20%20-E0A526?style=flat-square) |
| Background | `santap_background` | `#FFF8F0` | ![#FFF8F0](https://img.shields.io/badge/-%20%20%20%20%20-FFF8F0?style=flat-square) |
| Surface | `santap_surface` | `#FFFFFF` | ![#FFFFFF](https://img.shields.io/badge/-%20%20%20%20%20-FFFFFF?style=flat-square) |
| Teks utama | `santap_text_primary` | `#2B2420` | ![#2B2420](https://img.shields.io/badge/-%20%20%20%20%20-2B2420?style=flat-square) |
| Teks sekunder | `santap_text_secondary` | `#6B5E55` | ![#6B5E55](https://img.shields.io/badge/-%20%20%20%20%20-6B5E55?style=flat-square) |

#### Mode Gelap

| Peran | Nama resource | Hex | Swatch |
|---|---|---|---|
| Primary | `santap_primary` | `#FF9B5E` | ![#FF9B5E](https://img.shields.io/badge/-%20%20%20%20%20-FF9B5E?style=flat-square) |
| Secondary | `santap_secondary` | `#7FD083` | ![#7FD083](https://img.shields.io/badge/-%20%20%20%20%20-7FD083?style=flat-square) |
| Accent | `santap_accent` | `#F2B84B` | ![#F2B84B](https://img.shields.io/badge/-%20%20%20%20%20-F2B84B?style=flat-square) |
| Background | `santap_background` | `#1C1714` | ![#1C1714](https://img.shields.io/badge/-%20%20%20%20%20-1C1714?style=flat-square) |
| Surface | `santap_surface` | `#2A231F` | ![#2A231F](https://img.shields.io/badge/-%20%20%20%20%20-2A231F?style=flat-square) |
| Teks utama | `santap_text_primary` | `#F4EBE2` | ![#F4EBE2](https://img.shields.io/badge/-%20%20%20%20%20-F4EBE2?style=flat-square) |
| Teks sekunder | `santap_text_secondary` | `#BFB2A7` | ![#BFB2A7](https://img.shields.io/badge/-%20%20%20%20%20-BFB2A7?style=flat-square) |

**Psikologi warna:** oranye/terracotta melambangkan energi, kehangatan, dan dapat meningkatkan nafsu makan; hijau daun terasa segar, alami, dan sehat; krem memberi kesan hangat dan bersih seperti kertas buku resep; kuning kunyit menjadi aksen ceria. Biru dominan sengaja dihindari karena jarang muncul pada makanan alami dan cenderung menekan nafsu makan.

#### Rasio kontras WCAG (standar AA minimal 4,5:1)

| Pasangan | Rasio |
|---|---|
| Teks utama `#2B2420` di background `#FFF8F0` | **14,49 : 1** |
| Teks utama `#2B2420` di kartu `#FFFFFF` | **15,26 : 1** |
| Teks sekunder `#6B5E55` di background `#FFF8F0` | **5,94 : 1** |
| Teks putih di toolbar/tombol `#C2410C` | **5,18 : 1** |
| Gelap: teks `#F4EBE2` di `#1C1714` | **15,08 : 1** |
| Gelap: teks `#F4EBE2` di kartu `#2A231F` | **13,12 : 1** |
| Gelap: teks sekunder `#BFB2A7` di kartu `#2A231F` | **7,46 : 1** |

Seluruh pasangan teks utama memenuhi WCAG AA (≥ 4,5:1).

#### `res/values/colors.xml` (mode terang)

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Palet terang "Santap" — final dari project lead. -->
    <color name="santap_primary">#C2410C</color>
    <color name="santap_on_primary">#FFFFFF</color>
    <color name="santap_primary_container">#FFDDC9</color>
    <color name="santap_secondary">#2F7D32</color>
    <color name="santap_accent">#E0A526</color>
    <color name="santap_background">#FFF8F0</color>
    <color name="santap_surface">#FFFFFF</color>
    <color name="santap_text_primary">#2B2420</color>
    <color name="santap_text_secondary">#6B5E55</color>
    <color name="santap_placeholder">#EFE3D6</color>
    <color name="santap_ripple">#33C2410C</color>

    <!-- Turunan palet untuk komponen kecil (tetap satu keluarga warna). -->
    <color name="santap_on_secondary">#FFFFFF</color>
    <color name="santap_fav_scrim">#E6FFFFFF</color>
    <color name="santap_divider">#1FC2410C</color>
    <color name="santap_shadow">#332B2420</color>
    <color name="santap_toolbar_subtitle">#F2FFFFFF</color>
    <color name="ic_launcher_background">#FFF8F0</color>
</resources>
```

#### `res/values-night/colors.xml` (mode gelap)

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Palet gelap "Santap" — final dari project lead. -->
    <color name="santap_primary">#FF9B5E</color>
    <color name="santap_on_primary">#3A1500</color>
    <color name="santap_primary_container">#5C2200</color>
    <color name="santap_secondary">#7FD083</color>
    <color name="santap_accent">#F2B84B</color>
    <color name="santap_background">#1C1714</color>
    <color name="santap_surface">#2A231F</color>
    <color name="santap_text_primary">#F4EBE2</color>
    <color name="santap_text_secondary">#BFB2A7</color>
    <color name="santap_placeholder">#3A322C</color>
    <color name="santap_ripple">#33FF9B5E</color>

    <color name="santap_on_secondary">#08210B</color>
    <color name="santap_fav_scrim">#CC2A231F</color>
    <color name="santap_divider">#33FF9B5E</color>
    <color name="santap_shadow">#66000000</color>
    <color name="santap_toolbar_subtitle">#E63A1500</color>
    <color name="ic_launcher_background">#1C1714</color>
</resources>
```

### c. XML Layout Item Card (20 poin)

Path file: `app/src/main/res/layout/item_recipe.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- app/src/main/res/layout/item_recipe.xml : satu kartu resep -->
<com.google.android.material.card.MaterialCardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/cardRecipe"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:clickable="true"
    android:focusable="true"
    app:cardBackgroundColor="@color/santap_surface"
    app:cardCornerRadius="16dp"
    app:cardElevation="2dp"
    app:rippleColor="@color/santap_ripple"
    app:strokeWidth="0dp">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content">

        <!-- Tinggi foto beda-beda: rasio diatur per item dari adapter
             (lp.dimensionRatio) -> efek staggered -->
        <ImageView
            android:id="@+id/imgRecipe"
            android:layout_width="0dp"
            android:layout_height="0dp"
            android:background="@color/santap_placeholder"
            android:contentDescription="@string/cd_recipe_photo"
            android:scaleType="centerCrop"
            app:layout_constraintDimensionRatio="1:1"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />

        <!-- Tombol favorit, target sentuh 48dp -->
        <ImageButton
            android:id="@+id/btnFavorite"
            android:layout_width="48dp"
            android:layout_height="48dp"
            android:layout_margin="4dp"
            android:background="@drawable/bg_fav_circle"
            android:contentDescription="@string/cd_favorite_add"
            android:padding="12dp"
            android:src="@drawable/ic_favorite_border"
            app:tint="@color/santap_primary"
            app:layout_constraintEnd_toEndOf="@id/imgRecipe"
            app:layout_constraintTop_toTopOf="@id/imgRecipe" />

        <!-- Judul maksimal 2 baris, dipotong dengan ellipsis -->
        <TextView
            android:id="@+id/tvTitle"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="12dp"
            android:layout_marginTop="10dp"
            android:layout_marginEnd="12dp"
            android:ellipsize="end"
            android:maxLines="2"
            android:textColor="@color/santap_text_primary"
            android:textSize="14sp"
            android:textStyle="bold"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/imgRecipe"
            tools:ignore="HardcodedText" />

        <!-- Baris kecil: ikon + nama penulis -->
        <TextView
            android:id="@+id/tvAuthor"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginStart="12dp"
            android:layout_marginTop="4dp"
            android:layout_marginEnd="12dp"
            android:layout_marginBottom="12dp"
            android:drawableStart="@drawable/ic_person_small"
            android:drawablePadding="6dp"
            android:drawableTint="@color/santap_text_secondary"
            android:ellipsize="end"
            android:gravity="center_vertical"
            android:maxLines="1"
            android:textColor="@color/santap_text_secondary"
            android:textSize="12sp"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tvTitle" />
    </androidx.constraintlayout.widget.ConstraintLayout>
</com.google.android.material.card.MaterialCardView>
```

Kartu memakai **MaterialCardView** (turunan CardView) dengan `cardCornerRadius="16dp"`, elevasi 2dp, dan ripple dari palet Santap. Foto berada di atas dengan `layout_constraintDimensionRatio="1:1"` yang diubah per item dari adapter melalui `ConstraintLayout.LayoutParams.dimensionRatio`, sehingga tinggi kartu bervariasi dan efek staggered terlihat. Judul memakai `maxLines="2"` dan `ellipsize="end"`, baris penulis memakai `drawableStart` ikon orang, dan tombol favorit berukuran 48dp. Semua gambar dan tombol memiliki `contentDescription` agar ramah pembaca layar.

### d. Inisialisasi RecyclerView dan StaggeredGridLayoutManager (20 poin)

Path: `app/src/main/java/id/santap/app/ui/MainActivity.java` (method `setupRecyclerView()` dan `observeData()`) serta `app/src/main/java/id/santap/app/adapter/RecipeAdapter.java`.

```java
    private void setupRecyclerView() {
        // 2 kolom di portrait (3 di landscape lewat resource integer), arah VERTICAL
        int spanCount = getResources().getInteger(R.integer.grid_span_count);
        layoutManager = new StaggeredGridLayoutManager(
                spanCount, StaggeredGridLayoutManager.VERTICAL);

        // Tinggi tiap item sudah pasti (aspect ratio), jadi item tidak perlu
        // berpindah kolom saat scroll -> tidak "lompat-lompat"
        layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);

        // Adapter dengan listener klik kartu dan klik favorit
        adapter = new RecipeAdapter(
                (recipe, sharedImage) -> openDetail(recipe, sharedImage),
                recipe -> viewModel.toggleFavorite(recipe));

        binding.rvRecipes.setLayoutManager(layoutManager);
        binding.rvRecipes.setHasFixedSize(true);            // ukuran RecyclerView tidak berubah
        binding.rvRecipes.addItemDecoration(new GridSpacingDecoration(dp(6)));  // spasi seragam
        binding.rvRecipes.setAdapter(adapter);              // hubungkan ke adapter
    }

    private void observeData() {
        viewModel.getRecipes().observe(this, recipes -> {
            recipeList.clear();
            recipeList.addAll(recipes);
            adapter.submitList(new ArrayList<>(recipeList), () -> {
                if (pendingScrollPosition != RecyclerView.NO_POSITION) {
                    layoutManager.scrollToPositionWithOffset(
                            pendingScrollPosition, pendingScrollOffset);
                    pendingScrollPosition = RecyclerView.NO_POSITION;
                    pendingScrollOffset = 0;
                }
            });
            checkEmptyState();                              // wajib dipanggil setelah data berubah

            if (!initialLoadDone) {
                initialLoadDone = true;
                hideSkeleton();
            }
        });
    }
```

Bagian inti `RecipeAdapter`:

```java
public class RecipeAdapter extends ListAdapter<Recipe, RecipeAdapter.RecipeViewHolder> {

    public interface OnRecipeClickListener {
        void onRecipeClick(Recipe recipe, View sharedImage);
    }

    public interface OnFavoriteClickListener {
        void onFavoriteClick(Recipe recipe);
    }

    public static final DiffUtil.ItemCallback<Recipe> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<Recipe>() {
                @Override
                public boolean areItemsTheSame(@NonNull Recipe a, @NonNull Recipe b) {
                    return a.getId() == b.getId();
                }

                @Override
                public boolean areContentsTheSame(@NonNull Recipe a, @NonNull Recipe b) {
                    return a.equals(b);
                }
            };

    private final OnRecipeClickListener clickListener;
    private final OnFavoriteClickListener favoriteListener;
    private int lastAnimatedPosition = -1;

    public RecipeAdapter(OnRecipeClickListener clickListener,
                         OnFavoriteClickListener favoriteListener) {
        super(DIFF_CALLBACK);
        this.clickListener = clickListener;
        this.favoriteListener = favoriteListener;
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemRecipeBinding binding = ItemRecipeBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new RecipeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = getItem(position);
        ItemRecipeBinding b = holder.b;

        // Rasio foto berbeda-beda -> tinggi kartu bervariasi (efek staggered)
        ConstraintLayout.LayoutParams lp =
                (ConstraintLayout.LayoutParams) b.imgRecipe.getLayoutParams();
        lp.dimensionRatio = String.valueOf(recipe.getPhotoRatio());
        b.imgRecipe.setLayoutParams(lp);

        b.tvTitle.setText(recipe.getTitle());
        b.tvAuthor.setText(recipe.getAuthor());
        b.imgRecipe.setContentDescription("Foto " + recipe.getTitle());
        ViewCompat.setTransitionName(b.imgRecipe, "photo_" + recipe.getId());

        b.btnFavorite.setImageResource(recipe.isFavorite()
                ? R.drawable.ic_favorite
                : R.drawable.ic_favorite_border);
        b.btnFavorite.setContentDescription(b.getRoot().getContext().getString(
                recipe.isFavorite() ? R.string.cd_favorite_remove : R.string.cd_favorite_add));

        Glide.with(b.imgRecipe)
                .load(holder.resolvePhoto(recipe))
                .placeholder(R.drawable.placeholder_food)
                .error(R.drawable.error_food)
                .centerCrop()
                .into(b.imgRecipe);

        b.cardRecipe.setOnClickListener(v -> clickListener.onRecipeClick(recipe, b.imgRecipe));
        b.btnFavorite.setOnClickListener(v -> {
            animateFavorite(v);
            favoriteListener.onFavoriteClick(recipe);
        });

        animateItemEntry(holder.itemView, position);
    }
```

Alur inisialisasi dan penyajian data:

1. **`StaggeredGridLayoutManager(spanCount, VERTICAL)`** dipasang pada RecyclerView. `spanCount` dibaca dari `R.integer.grid_span_count`: 2 untuk portrait dan 3 untuk landscape.
2. **`GAP_HANDLING_NONE`** dipakai karena tinggi tiap item sudah pasti dari aspek rasio foto; item tidak perlu berpindah kolom saat scroll sehingga grid tidak “melompat-lompat”.
3. **`setHasFixedSize(true)`** menandai bahwa ukuran RecyclerView tidak berubah karena perubahan isi.
4. **`GridSpacingDecoration(dp(6))`** memberi jarak yang seragam antar kartu.
5. **`setAdapter(adapter)`** menghubungkan RecyclerView dengan `RecipeAdapter`.
6. Adapter meng-inflate `item_recipe.xml`, mengatur rasio foto, memuat gambar dengan **Glide** (placeholder + error), memasang listener klik kartu/favorit, dan mengatur shared element transition.
7. Data dari `LiveData` dikirim ke adapter melalui **`submitList()`**; setelah itu **`checkEmptyState()`** dipanggil agar empty state ikut diperbarui.

`RecipeAdapter` memakai `ListAdapter` + `DiffUtil.ItemCallback` (`DIFF_CALLBACK`) sehingga hanya item yang berubah yang digambar ulang. `RecipeViewHolder.resolvePhoto()` mengutamakan drawable lokal (`getIdentifier(photoRes, "drawable", packageName)`) dan memakai `photoUrl` hanya sebagai cadangan.

### e. Method checkEmptyState() (20 poin)

Path: `app/src/main/java/id/santap/app/ui/MainActivity.java`.

Field yang dipakai:

```java
    private ActivityMainBinding binding;
    private RecipeAdapter adapter;
    private final List<Recipe> recipeList = new ArrayList<>();   // data yang sedang tampil
    private RecipeViewModel viewModel;
    private View emptyStateView;
```

Method `checkEmptyState()`:

```java
    /**
     * Menampilkan emptyStateView dengan fade-in 300 ms saat recipeList kosong,
     * dan menyembunyikannya saat ada data.
     * Dipanggil setelah: load data, search/filter, dan hapus favorit.
     */
    private void checkEmptyState() {
        if (recipeList.isEmpty()) {
            // Sudah tampil/sedang beranimasi -> jangan diulang agar tidak berkedip
            if (emptyStateView.getVisibility() == View.VISIBLE) return;

            emptyStateView.setAlpha(0f);                 // mulai dari transparan
            emptyStateView.setVisibility(View.VISIBLE);
            emptyStateView.animate()
                    .alpha(1f)                           // menuju tampil penuh (fade-in)
                    .setDuration(300)                    // 300 ms sesuai soal
                    .setInterpolator(new DecelerateInterpolator())
                    .start();
        } else {
            // Ada data: batalkan animasi yang masih berjalan, lalu sembunyikan
            emptyStateView.animate().cancel();
            emptyStateView.setVisibility(View.GONE);
        }
    }
```

Penjelasan alur:

- Jika `recipeList` kosong dan `emptyStateView` belum tampil, alpha diset **0f**, visibility menjadi **VISIBLE**, lalu `animate().alpha(1f).setDuration(300)` menjalankan fade-in **300 ms** dengan `DecelerateInterpolator`.
- Pengecekan `emptyStateView.getVisibility() == View.VISIBLE` mencegah animasi diulang saat observer terpanggil lagi, sehingga tampilan tidak berkedip.
- Jika ada data, animasi yang berjalan dibatalkan (`animate().cancel()`) lalu view disembunyikan dengan **GONE**.
- `emptyStateView` diisi di `onCreate()` melalui `emptyStateView = binding.emptyStateView;` (baris 65 pada file saat ini).
- `checkEmptyState()` dipanggil di dalam observer LiveData pada `observeData()` (**baris 138**). Karena observer yang sama berjalan setelah load data awal, pencarian, pergantian chip kategori, toggle favorit (termasuk saat filter Favorit aktif), dan reset pencarian, empty state selalu mengikuti daftar `recipeList` yang sedang tampil.

## Cara Menjalankan

### Prasyarat
- **Android Studio** versi terbaru (mendukung AGP 9.5.3).
- **JDK 17 atau lebih baru** untuk Gradle; source code aplikasi memakai kompatibilitas Java 11.
- **Android SDK API 37** terpasang (compileSdk/targetSdk 37).
- Perangkat/emulator dengan **Android 7.0 (API 24)** atau lebih baru.

### Lewat Android Studio
1. Buka folder project ini di Android Studio.
2. Tunggu **Gradle Sync** selesai.
3. Pilih emulator/perangkat, lalu klik **Run ▶**.
4. `local.properties` akan dibuat otomatis oleh Android Studio dan tidak boleh di-commit.

### Lewat terminal
```bash
./gradlew assembleDebug
./gradlew installDebug
```

APK debug juga tersedia di [`release/Santap-debug.apk`](release/Santap-debug.apk). Aplikasi tidak membutuhkan internet saat dijalankan karena seluruh resep dan foto disimpan lokal.

**Status build:** `./gradlew assembleDebug` sukses dan `./gradlew lintDebug` sukses tanpa error.

## Struktur Folder

Struktur berikut diambil dari project yang ada (folder build, `.gradle`, dan `.idea` tidak ditampilkan).

```text
.
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java
│   │   │   │   └── id
│   │   │   │       └── santap
│   │   │   │           └── app
│   │   │   │               ├── adapter
│   │   │   │               │   └── RecipeAdapter.java
│   │   │   │               ├── data
│   │   │   │               │   └── db
│   │   │   │               │       ├── AppDatabase.java
│   │   │   │               │       ├── RecipeDao.java
│   │   │   │               │       └── RecipeSeed.java
│   │   │   │               ├── model
│   │   │   │               │   └── Recipe.java
│   │   │   │               └── ui
│   │   │   │                   ├── DetailActivity.java
│   │   │   │                   ├── GridSpacingDecoration.java
│   │   │   │                   ├── MainActivity.java
│   │   │   │                   └── RecipeViewModel.java
│   │   │   ├── res
│   │   │   │   ├── drawable
│   │   │   │   │   ├── bg_category_chip.xml
│   │   │   │   │   ├── bg_fav_circle.xml
│   │   │   │   │   ├── bg_skeleton.xml
│   │   │   │   │   ├── bg_step_number.xml
│   │   │   │   │   ├── error_food.xml
│   │   │   │   │   ├── ic_arrow_back.xml
│   │   │   │   │   ├── ic_close.xml
│   │   │   │   │   ├── ic_favorite_border.xml
│   │   │   │   │   ├── ic_favorite.xml
│   │   │   │   │   ├── ic_launcher_foreground.xml
│   │   │   │   │   ├── ic_launcher_monochrome.xml
│   │   │   │   │   ├── ic_person_small.xml
│   │   │   │   │   ├── ic_refresh.xml
│   │   │   │   │   ├── ic_search.xml
│   │   │   │   │   ├── ic_servings.xml
│   │   │   │   │   ├── ic_splash_logo.xml
│   │   │   │   │   ├── ic_time.xml
│   │   │   │   │   ├── il_empty_state.xml
│   │   │   │   │   └── placeholder_food.xml
│   │   │   │   ├── drawable-nodpi
│   │   │   │   │   ├── food_01.jpg
│   │   │   │   │   ├── food_02.jpg
│   │   │   │   │   ├── food_03.jpg
│   │   │   │   │   ├── food_04.jpg
│   │   │   │   │   ├── food_05.jpg
│   │   │   │   │   ├── food_06.jpg
│   │   │   │   │   ├── food_07.jpg
│   │   │   │   │   ├── food_08.jpg
│   │   │   │   │   ├── food_09.jpg
│   │   │   │   │   ├── food_10.jpg
│   │   │   │   │   ├── food_11.jpg
│   │   │   │   │   └── food_12.jpg
│   │   │   │   ├── layout
│   │   │   │   │   ├── activity_detail.xml
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── item_recipe.xml
│   │   │   │   │   ├── item_step.xml
│   │   │   │   │   └── layout_skeleton_card.xml
│   │   │   │   ├── menu
│   │   │   │   │   └── menu_detail.xml
│   │   │   │   ├── mipmap-anydpi-v26
│   │   │   │   │   ├── ic_launcher_round.xml
│   │   │   │   │   └── ic_launcher.xml
│   │   │   │   ├── mipmap-anydpi-v33
│   │   │   │   │   ├── ic_launcher_round.xml
│   │   │   │   │   └── ic_launcher.xml
│   │   │   │   ├── mipmap-hdpi
│   │   │   │   │   ├── ic_launcher.png
│   │   │   │   │   └── ic_launcher_round.png
│   │   │   │   ├── mipmap-mdpi
│   │   │   │   │   ├── ic_launcher.png
│   │   │   │   │   └── ic_launcher_round.png
│   │   │   │   ├── mipmap-xhdpi
│   │   │   │   │   ├── ic_launcher.png
│   │   │   │   │   └── ic_launcher_round.png
│   │   │   │   ├── mipmap-xxhdpi
│   │   │   │   │   ├── ic_launcher.png
│   │   │   │   │   └── ic_launcher_round.png
│   │   │   │   ├── mipmap-xxxhdpi
│   │   │   │   │   ├── ic_launcher.png
│   │   │   │   │   └── ic_launcher_round.png
│   │   │   │   ├── values
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   ├── dimens.xml
│   │   │   │   │   ├── integers.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   ├── values-land
│   │   │   │   │   └── integers.xml
│   │   │   │   ├── values-night
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   └── xml
│   │   │   │       ├── backup_rules.xml
│   │   │   │       └── data_extraction_rules.xml
│   │   │   └── AndroidManifest.xml
│   │   └── test
│   │       └── java
│   │           └── id
│   │               └── santap
│   │                   └── app
│   │                       └── RecipeTest.java
│   ├── build.gradle.kts
│   └── .gitignore
├── docs
│   └── JAWABAN_UAS_Santap.pdf
├── gradle
│   ├── wrapper
│   │   ├── gradle-wrapper.jar
│   │   └── gradle-wrapper.properties
│   ├── gradle-daemon-jvm.properties
│   └── libs.versions.toml
├── release
│   └── Santap-debug.apk
├── screenshots
│   ├── 01_daftar_gelap.png
│   └── 02_detail_gelap.png
├── build.gradle.kts
├── .gitignore
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
├── SCREENSHOTS.md
├── SCRIPT_VIDEO.md
└── settings.gradle.kts

39 directories, 91 files
```

Keterangan singkat:

| Path | Isi |
|---|---|
| `app/src/main/java/id/santap/app/model/` | Entity `Recipe` untuk Room. |
| `app/src/main/java/id/santap/app/data/db/` | DAO, database singleton, dan seed 12 resep. |
| `app/src/main/java/id/santap/app/adapter/` | `RecipeAdapter` + `DiffUtil` + pemuatan Glide. |
| `app/src/main/java/id/santap/app/ui/` | MainActivity, DetailActivity, ViewModel, dan dekorasi grid. |
| `app/src/main/res/layout/` | Layout daftar, detail, kartu resep, langkah, dan skeleton. |
| `app/src/main/res/drawable-nodpi/` | 12 foto makanan offline (`food_01.jpg`–`food_12.jpg`). |
| `app/src/main/res/values/` + `values-night/` | Palet, string, tema, dan dimensi terang/gelap. |
| `app/src/main/res/values-land/` | Override jumlah kolom grid menjadi 3 saat landscape. |
| `screenshots/` | Screenshot aplikasi untuk lampiran. |
| `docs/JAWABAN_UAS_Santap.pdf` | Versi PDF jawaban UAS. |
| `release/Santap-debug.apk` | APK debug siap dipasang. |

## Teknologi & Library

| Teknologi / Library | Versi | Kegunaan |
|---|---|---|
| Java | 11 (source compatibility) | Bahasa utama aplikasi. |
| Android Gradle Plugin | 9.5.3 | Build system. |
| Gradle | 9.6.0 | Wrapper build. |
| Android SDK | compileSdk/targetSdk 37, minSdk 24 | Target perangkat. |
| Material Components | 1.14.0 | Material 3, toolbar, card, chip, button. |
| ViewBinding | — | Mengikat view tanpa `findViewById`. |
| RecyclerView | 1.4.0 | Staggered grid + ListAdapter. |
| SwipeRefreshLayout | 1.1.0 | Pull-to-refresh. |
| Room | 2.8.5 | Database lokal + LiveData. |
| Lifecycle ViewModel & LiveData | 2.9.4 | State dan data reaktif. |
| Glide | 4.16.0 | Memuat foto lokal + placeholder/error. |
| PhotoView | 2.3.0 (JitPack) | Pinch-to-zoom dan double-tap. |
| core-splashscreen | 1.2.0 | Splash screen kompatibel Android 12+. |
| ConstraintLayout | 2.2.2 | Layout kartu dan halaman detail. |

## Catatan Keputusan

- **Foto offline:** 12 foto makanan diunduh dari **Unsplash** (lisensi bebas pakai), lalu dipotong sesuai `photoRatio`, diperkecil (sisi terpanjang ≤ 900 px), dan dikompres JPEG kualitas ±80 hingga < 200 KB per file. File disimpan di `drawable-nodpi` dengan nama `food_01.jpg`–`food_12.jpg`.
- **Placeholder/error:** `placeholder_food` dan `error_food` dibuat sebagai vector agar aplikasi tetap rapi jika gambar belum/gagal dimuat.
- **PhotoView:** dipakai dari JitPack karena repo dapat diakses dan menghasilkan pinch/double-tap yang halus. Tidak ada implementasi `ZoomableImageView` buatan sendiri.
- **Favorit:** disimpan sebagai kolom `isFavorite` pada tabel `recipes`, bukan tabel terpisah. Toggle cukup satu `UPDATE` dan UI tetap reaktif melalui LiveData.
- **Seed:** 12 resep dimasukkan dengan SQL langsung di dalam `RoomDatabase.Callback.onCreate` agar data sudah ada sebelum query LiveData pertama dijalankan (tidak ada kedipan data kosong).
- **Pull-to-refresh:** menghitung ulang hasil filter dari data Room terbaru dengan jeda singkat 600 ms agar indikator terlihat; data tetap lokal.
- **Empty state:** dipakai untuk semua kondisi kosong (search, kategori, atau favorit habis) dengan teks utama “Resep tidak ditemukan” sesuai soal.
- **Toolbar:** memakai `colorOnPrimary` agar teks tetap kontras di mode gelap; palet night memiliki primary oranye terang dengan on-primary cokelat gelap.
- **Status/navigation bar:** transparan dengan padding inset; ikon system bar menyesuaikan mode terang/gelap secara programatik.
- **Screenshot:** yang tersedia saat ini adalah mode gelap; screenshot mode terang dan kondisi lain dapat ditambahkan kemudian tanpa mengubah kode.
- **Keamanan repo:** `local.properties`, `.gradle/`, `build/`, dan `.idea/` diabaikan oleh `.gitignore`; APK debug sengaja disertakan di `release/`.

---

Dokumen ini disusun untuk UAS Pemrograman Mobile — **Santap, Galeri Resep Nusantara**.
