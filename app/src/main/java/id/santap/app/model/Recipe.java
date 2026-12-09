package id.santap.app.model;

import androidx.annotation.Nullable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.Objects;

/**
 * Entity resep. Semua data disimpan lokal lewat Room agar aplikasi tetap
 * berjalan offline.
 */
@Entity(tableName = "recipes")
public class Recipe {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @NonNull
    private String title = "";

    @NonNull
    private String author = "";

    @NonNull
    private String category = "";

    /** Nama drawable lokal, mis. "food_01". */
    @NonNull
    private String photoRes = "";

    /** Cadangan bila suatu saat foto diambil dari jaringan. */
    @Nullable
    private String photoUrl;

    /** Lebar / tinggi foto. Dipakai untuk tinggi kartu staggered. */
    private float photoRatio = 1f;

    private int cookTimeMinutes;
    private int servings;

    /** Satu bahan per baris. */
    @NonNull
    private String ingredients = "";

    /** Satu langkah per baris. */
    @NonNull
    private String steps = "";

    private boolean isFavorite;

    public Recipe() {
        // Diperlukan oleh Room.
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    @NonNull
    public String getAuthor() {
        return author;
    }

    public void setAuthor(@NonNull String author) {
        this.author = author;
    }

    @NonNull
    public String getCategory() {
        return category;
    }

    public void setCategory(@NonNull String category) {
        this.category = category;
    }

    @NonNull
    public String getPhotoRes() {
        return photoRes;
    }

    public void setPhotoRes(@NonNull String photoRes) {
        this.photoRes = photoRes;
    }

    @Nullable
    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(@Nullable String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public float getPhotoRatio() {
        return photoRatio;
    }

    public void setPhotoRatio(float photoRatio) {
        this.photoRatio = photoRatio;
    }

    public int getCookTimeMinutes() {
        return cookTimeMinutes;
    }

    public void setCookTimeMinutes(int cookTimeMinutes) {
        this.cookTimeMinutes = cookTimeMinutes;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    @NonNull
    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(@NonNull String ingredients) {
        this.ingredients = ingredients;
    }

    @NonNull
    public String getSteps() {
        return steps;
    }

    public void setSteps(@NonNull String steps) {
        this.steps = steps;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Recipe)) return false;
        Recipe recipe = (Recipe) o;
        return id == recipe.id
                && Float.compare(recipe.photoRatio, photoRatio) == 0
                && cookTimeMinutes == recipe.cookTimeMinutes
                && servings == recipe.servings
                && isFavorite == recipe.isFavorite
                && title.equals(recipe.title)
                && author.equals(recipe.author)
                && category.equals(recipe.category)
                && photoRes.equals(recipe.photoRes)
                && Objects.equals(photoUrl, recipe.photoUrl)
                && ingredients.equals(recipe.ingredients)
                && steps.equals(recipe.steps);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, category, photoRes, photoUrl,
                photoRatio, cookTimeMinutes, servings, ingredients, steps, isFavorite);
    }
}
