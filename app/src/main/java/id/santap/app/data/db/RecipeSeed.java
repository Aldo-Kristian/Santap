package id.santap.app.data.db;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

/**
 * Seed 12 resep Nusantara.
 *
 * Room memanggil {@link RoomDatabase.Callback#onCreate(SupportSQLiteDatabase)}
 * di background thread saat database pertama kali dibuat, jadi proses insert
 * tidak membebani main thread. Insert memakai SQL langsung agar seluruh data
 * pasti sudah ada sebelum query LiveData pertama dijalankan.
 */
public final class RecipeSeed {

    private static final String INSERT_SQL =
            "INSERT INTO recipes (title, author, category, photoRes, photoUrl, photoRatio, "
                    + "cookTimeMinutes, servings, ingredients, steps, isFavorite) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private RecipeSeed() {
    }

    public static RoomDatabase.Callback createCallback() {
        return new RoomDatabase.Callback() {
            @Override
            public void onCreate(@NonNull SupportSQLiteDatabase db) {
                super.onCreate(db);
                seed(db);
            }
        };
    }

    private static void seed(SupportSQLiteDatabase db) {
        insert(db, "Nasi Goreng Kampung", "Dewi Ratnasari", "Nasi", "food_01", 0.80f, 25, 4,
                "2 piring nasi putih dingin\n"
                        + "3 siung bawang merah\n"
                        + "2 siung bawang putih\n"
                        + "2 buah cabai merah keriting\n"
                        + "1 sdm kecap manis\n"
                        + "1 butir telur ayam\n"
                        + "1 batang daun bawang, iris halus\n"
                        + "1/2 sdt garam dan 1/4 sdt merica bubuk\n"
                        + "2 sdm minyak goreng",
                "Haluskan bawang merah, bawang putih, cabai, garam, dan merica.\n"
                        + "Panaskan minyak, tumis bumbu halus hingga harum dan matang.\n"
                        + "Masukkan telur, buat orak-arik, lalu tambahkan nasi putih dan aduk rata.\n"
                        + "Tuang kecap manis, masukkan daun bawang, dan aduk hingga merata.\n"
                        + "Masak 2-3 menit dengan api besar, cicipi, lalu sajikan hangat.",
                false);

        insert(db, "Rendang Daging Sapi", "Chef Aditya Pratama", "Lainnya", "food_02", 1.00f, 120, 6,
                "500 gram daging sapi sengkel, potong kotak\n"
                        + "400 ml santan kental\n"
                        + "2 batang serai, memarkan\n"
                        + "3 lembar daun jeruk\n"
                        + "2 lembar daun salam\n"
                        + "100 gram bumbu rendang halus\n"
                        + "1 sdt garam\n"
                        + "1 sdm gula merah sisir",
                "Lumuri daging dengan garam dan diamkan 15 menit agar bumbu meresap.\n"
                        + "Didihkan santan bersama serai, daun jeruk, daun salam, dan bumbu halus.\n"
                        + "Masukkan daging, masak dengan api kecil sambil sesekali diaduk.\n"
                        + "Masak 90-120 menit hingga kuah menyusut, daging empuk, dan berwarna cokelat gelap.\n"
                        + "Koreksi rasa dengan gula merah dan garam, lalu sajikan.",
                true);

        insert(db, "Soto Ayam Lamongan", "Nur Aisyah", "Sup", "food_03", 0.75f, 45, 4,
                "500 gram ayam dengan tulang\n"
                        + "1,5 liter air\n"
                        + "2 batang serai, memarkan\n"
                        + "3 lembar daun jeruk\n"
                        + "2 lembar daun salam\n"
                        + "100 gram bumbu kuning (kunyit, bawang, kemiri)\n"
                        + "1 sdt garam dan 1 sdt kaldu ayam bubuk\n"
                        + "100 gram kol, iris halus\n"
                        + "1 bungkus soun, rendam air hangat\n"
                        + "2 butir telur rebus dan 1 buah jeruk nipis",
                "Rebus ayam dengan air, serai, daun jeruk, dan daun salam hingga empuk.\n"
                        + "Angkat ayam, suwir dagingnya, lalu saring kaldu ke panci bersih.\n"
                        + "Tumis bumbu kuning hingga harum, kemudian masukkan ke dalam kaldu.\n"
                        + "Tambahkan garam dan kaldu bubuk, lalu didihkan kembali.\n"
                        + "Tata kol, soun, telur, dan ayam suwir di dalam mangkuk.\n"
                        + "Siram dengan kuah panas, beri perasan jeruk nipis, dan taburi bawang goreng.",
                false);

        insert(db, "Gado-Gado Betawi", "Rina Kartika", "Salad", "food_04", 1.25f, 30, 3,
                "200 gram kacang tanah goreng\n"
                        + "2 siung bawang putih\n"
                        + "3 buah cabai merah\n"
                        + "2 sdm gula merah\n"
                        + "1 sdt garam dan 1 sdm air asam jawa\n"
                        + "150 gram tempe, goreng\n"
                        + "100 gram tahu, goreng\n"
                        + "150 gram kangkung, rebus\n"
                        + "100 gram tauge, seduh air panas\n"
                        + "1 buah kentang rebus dan 2 butir telur rebus\n"
                        + "2 sdm bawang goreng",
                "Haluskan kacang tanah, bawang putih, cabai, gula merah, dan garam.\n"
                        + "Tambahkan air asam jawa dan sedikit air, aduk hingga saus kacang kental.\n"
                        + "Siapkan sayuran, tempe, tahu, kentang, dan telur di piring saji.\n"
                        + "Siram dengan saus kacang dan aduk perlahan sebelum disantap.\n"
                        + "Taburi bawang goreng dan sajikan bersama kerupuk.",
                false);

        insert(db, "Sate Ayam Madura", "H. Suryadi", "Sate", "food_05", 0.90f, 40, 4,
                "500 gram fillet ayam, potong dadu\n"
                        + "3 sdm kecap manis\n"
                        + "2 sdm minyak goreng\n"
                        + "100 gram kacang tanah goreng\n"
                        + "3 siung bawang putih\n"
                        + "5 buah cabai rawit\n"
                        + "1 sdt gula merah dan 1/2 sdt garam\n"
                        + "1 buah jeruk limau\n"
                        + "Tusuk sate secukupnya",
                "Rendam ayam dalam kecap manis dan minyak goreng selama 20 menit.\n"
                        + "Haluskan kacang tanah, bawang putih, cabai rawit, gula merah, dan garam.\n"
                        + "Tambahkan air ke bumbu kacang, lalu masak hingga mengental.\n"
                        + "Tusuk ayam dan bakar di atas bara sambil diolesi bumbu kecap.\n"
                        + "Bakar hingga matang, sajikan dengan saus kacang dan perasan jeruk limau.",
                false);

        insert(db, "Pizza Ayam Hawaiian", "Kevin Wijaya", "Lainnya", "food_06", 1.10f, 50, 4,
                "1 adonan pizza siap pakai (250 gram)\n"
                        + "100 gram saus tomat\n"
                        + "150 gram keju mozzarella parut\n"
                        + "150 gram fillet ayam, panggang dan suwir\n"
                        + "3 potong nanas, potong kecil\n"
                        + "50 gram paprika merah, iris\n"
                        + "1/2 buah bawang bombai, iris\n"
                        + "1 sdt oregano kering",
                "Panaskan oven pada suhu 200 derajat Celsius.\n"
                        + "Gilas adonan pizza dan olesi permukaannya dengan saus tomat.\n"
                        + "Taburi sebagian keju, lalu susun ayam, nanas, paprika, dan bawang bombai.\n"
                        + "Tambahkan sisa keju dan oregano di atasnya.\n"
                        + "Panggang 15-18 menit hingga keju meleleh dan pinggiran renyah.",
                false);

        insert(db, "Avocado Toast Telur", "Maya Anggraini", "Salad", "food_07", 1.33f, 15, 2,
                "2 lembar roti gandum\n"
                        + "1 buah alpukat matang\n"
                        + "2 butir telur\n"
                        + "1 sdt air jeruk lemon\n"
                        + "1/4 sdt garam dan 1/4 sdt merica hitam bubuk\n"
                        + "1 sdt biji chia (opsional)\n"
                        + "1 sdm daun ketumbar cincang",
                "Panggang roti gandum hingga kecokelatan dan renyah.\n"
                        + "Haluskan alpukat dengan air lemon, garam, dan merica.\n"
                        + "Rebus atau panggang telur sesuai selera hingga setengah matang.\n"
                        + "Olesi alpukat di atas roti, letakkan telur, lalu taburi biji chia dan ketumbar.",
                false);

        insert(db, "Nasi Kuning Tumpeng Mini", "Ratih Puspita", "Nasi", "food_08", 0.85f, 60, 5,
                "500 gram beras\n"
                        + "650 ml santan\n"
                        + "1 batang serai, memarkan\n"
                        + "2 lembar daun salam dan 2 lembar daun jeruk\n"
                        + "2 cm kunyit, haluskan\n"
                        + "1 sdt garam dan 1 sdt kaldu ayam bubuk\n"
                        + "1 buah timun, iris\n"
                        + "1 batang daun kemangi\n"
                        + "50 gram ikan teri goreng",
                "Cuci beras hingga bersih, lalu tiriskan.\n"
                        + "Didihkan santan bersama serai, daun salam, daun jeruk, kunyit, garam, dan kaldu.\n"
                        + "Masak beras bersama campuran santan menggunakan rice cooker atau kukusan.\n"
                        + "Aduk nasi kuning setelah matang agar bumbu merata dan pulen.\n"
                        + "Cetak nasi di cetakan kerucut, sajikan dengan timun, kemangi, dan teri.",
                false);

        insert(db, "Bakso Kuah Sapi", "Budi Santoso", "Sup", "food_09", 1.00f, 50, 4,
                "300 gram daging sapi giling\n"
                        + "100 gram tepung tapioka\n"
                        + "3 siung bawang putih, goreng\n"
                        + "1/2 sdt merica bubuk dan 1 sdt garam\n"
                        + "1 batang daun bawang, iris\n"
                        + "1,5 liter kaldu sapi\n"
                        + "200 gram mi kuning dan 100 gram sawi hijau\n"
                        + "2 sdm kecap manis dan 2 sdm sambal",
                "Haluskan daging sapi, bawang putih, merica, dan garam hingga lengket.\n"
                        + "Campur dengan tepung tapioka dan sedikit air, uleni hingga bisa dibentuk.\n"
                        + "Didihkan air, bentuk adonan menjadi bola-bola, lalu masukkan ke air.\n"
                        + "Rebus bakso hingga mengapung dan matang, kemudian angkat.\n"
                        + "Didihkan kaldu sapi, masukkan bakso, mi, dan sawi hijau.\n"
                        + "Sajikan dengan kecap manis, sambal, dan irisan daun bawang.",
                false);

        insert(db, "Pisang Goreng Madu", "Lestari Wulandari", "Dessert", "food_10", 0.72f, 20, 4,
                "6 buah pisang kepok matang\n"
                        + "100 gram tepung terigu serbaguna\n"
                        + "30 gram tepung beras\n"
                        + "150 ml air\n"
                        + "1 sdm madu\n"
                        + "1/4 sdt garam dan 1/2 sdt baking powder\n"
                        + "300 ml minyak goreng\n"
                        + "2 sdm gula halus untuk taburan",
                "Campur tepung terigu, tepung beras, garam, dan baking powder.\n"
                        + "Tuang air sedikit demi sedikit, tambahkan madu, aduk hingga adonan licin.\n"
                        + "Celupkan pisang ke adonan, lalu goreng dalam minyak panas hingga keemasan.\n"
                        + "Angkat, tiriskan, taburi gula halus, dan sajikan selagi hangat.",
                false);

        insert(db, "Es Cendol Durian", "Ayu Maharani", "Dessert", "food_11", 1.20f, 30, 3,
                "200 gram cendol siap pakai\n"
                        + "200 gram daging durian, haluskan\n"
                        + "400 ml santan\n"
                        + "100 gram gula jawa, sisir\n"
                        + "100 ml air\n"
                        + "1/2 sdt garam\n"
                        + "1 lembar daun pandan\n"
                        + "200 gram es serut",
                "Rebus gula jawa dengan air dan daun pandan hingga larut, lalu saring.\n"
                        + "Masak santan dengan garam hingga hangat, jangan sampai mendidih.\n"
                        + "Campur durian dengan sedikit santan hingga menjadi saus halus.\n"
                        + "Siapkan gelas, susun cendol, saus durian, dan es serut.\n"
                        + "Siram dengan sirup gula jawa dan santan, lalu sajikan dingin.",
                true);

        insert(db, "Mie Goreng Jawa", "Joko Susilo", "Lainnya", "food_12", 0.95f, 25, 3,
                "200 gram mi telur\n"
                        + "2 siung bawang putih dan 3 siung bawang merah\n"
                        + "2 buah cabai merah\n"
                        + "1 sdm kecap manis dan 1 sdt saus tiram\n"
                        + "100 gram kol, iris\n"
                        + "1 batang sawi hijau\n"
                        + "1 butir telur\n"
                        + "2 sdm minyak goreng\n"
                        + "1 batang daun bawang",
                "Rebus mi hingga setengah matang, angkat, dan tiriskan.\n"
                        + "Haluskan bawang merah, bawang putih, dan cabai.\n"
                        + "Tumis bumbu halus hingga harum, masukkan telur dan buat orak-arik.\n"
                        + "Masukkan mi, kol, sawi, kecap manis, dan saus tiram, lalu aduk rata.\n"
                        + "Tambahkan daun bawang, masak hingga bumbu meresap, dan sajikan.",
                false);
    }

    private static void insert(SupportSQLiteDatabase db, String title, String author,
                               String category, String photoRes, float photoRatio,
                               int cookTimeMinutes, int servings, String ingredients,
                               String steps, boolean favorite) {
        db.execSQL(INSERT_SQL, new Object[]{
                title, author, category, photoRes, null, photoRatio,
                cookTimeMinutes, servings, ingredients, steps, favorite ? 1 : 0
        });
    }
}
