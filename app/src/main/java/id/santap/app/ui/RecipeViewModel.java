package id.santap.app.ui;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import id.santap.app.data.db.AppDatabase;
import id.santap.app.data.db.RecipeDao;
import id.santap.app.model.Recipe;

/**
 * Menyimpan seluruh data resep dan state filter (query + kategori).
 * State tetap hidup saat rotasi karena ViewModel dipertahankan.
 */
public class RecipeViewModel extends AndroidViewModel {

    public static final String CATEGORY_ALL = "Semua";
    public static final String CATEGORY_FAVORITE = "Favorit";

    private final RecipeDao recipeDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final LiveData<List<Recipe>> allRecipes;
    private final MutableLiveData<String> query = new MutableLiveData<>("");
    private final MutableLiveData<String> category = new MutableLiveData<>(CATEGORY_ALL);
    private final MediatorLiveData<List<Recipe>> recipes = new MediatorLiveData<>();

    public RecipeViewModel(@NonNull Application application) {
        super(application);
        recipeDao = AppDatabase.getInstance(application).recipeDao();
        allRecipes = recipeDao.getAllRecipes();

        // Gabungkan sumber data + filter, lalu hitung ulang daftar.
        recipes.addSource(allRecipes, list -> combineFilters());
        recipes.addSource(query, value -> combineFilters());
        recipes.addSource(category, value -> combineFilters());
    }

    /** LiveData daftar yang sudah difilter; null saat data belum siap. */
    public LiveData<List<Recipe>> getRecipes() {
        return recipes;
    }

    public LiveData<Recipe> getRecipe(int id) {
        return recipeDao.getRecipeById(id);
    }

    public String getQuery() {
        String value = query.getValue();
        return value == null ? "" : value;
    }

    public String getCategory() {
        String value = category.getValue();
        return value == null ? CATEGORY_ALL : value;
    }

    public void setQuery(String value) {
        String next = value == null ? "" : value.trim();
        if (!next.equals(getQuery())) {
            query.setValue(next);
        }
    }

    public void setCategory(String value) {
        String next = value == null ? CATEGORY_ALL : value;
        if (!next.equals(getCategory())) {
            category.setValue(next);
        }
    }

    /** Dipakai pull-to-refresh: hitung ulang hasil dari data Room terbaru. */
    public void refresh() {
        combineFilters();
    }

    /** Simpan favorit ke Room di background thread. */
    public void toggleFavorite(Recipe recipe) {
        if (recipe == null) return;
        final int id = recipe.getId();
        executor.execute(() -> {
            Recipe latest = recipeDao.findById(id);
            if (latest == null) return;
            latest.setFavorite(!latest.isFavorite());
            recipeDao.update(latest);
        });
    }

    private void combineFilters() {
        List<Recipe> list = allRecipes.getValue();
        if (list == null) return;

        String activeQuery = getQuery().toLowerCase(Locale.ROOT);
        String activeCategory = getCategory();
        List<Recipe> filtered = new ArrayList<>();

        for (Recipe recipe : list) {
            if (CATEGORY_FAVORITE.equals(activeCategory)) {
                if (!recipe.isFavorite()) continue;
            } else if (!CATEGORY_ALL.equals(activeCategory)
                    && !activeCategory.equals(recipe.getCategory())) {
                continue;
            }

            if (!activeQuery.isEmpty()) {
                String haystack = (recipe.getTitle() + " "
                        + recipe.getAuthor() + " "
                        + recipe.getCategory()).toLowerCase(Locale.ROOT);
                if (!haystack.contains(activeQuery)) continue;
            }
            filtered.add(recipe);
        }
        recipes.setValue(filtered);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        executor.shutdown();
    }
}
