package id.santap.app.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import id.santap.app.model.Recipe;

/**
 * Database lokal Santap. Instance tunggal agar koneksi tidak dibuka berulang.
 */
@Database(entities = {Recipe.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instance;

    /** Membuat seluruh operasi database berjalan di satu background thread. */
    private static final ExecutorService DATABASE_EXECUTOR = Executors.newSingleThreadExecutor();

    public abstract RecipeDao recipeDao();

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "santap.db")
                            .setQueryExecutor(DATABASE_EXECUTOR)
                            .addCallback(RecipeSeed.createCallback())
                            .build();
                }
            }
        }
        return instance;
    }
}
