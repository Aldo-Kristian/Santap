package id.santap.app.data.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import id.santap.app.model.Recipe;

@Dao
public interface RecipeDao {

    @Query("SELECT * FROM recipes ORDER BY id ASC")
    LiveData<List<Recipe>> getAllRecipes();

    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    LiveData<Recipe> getRecipeById(int id);

    /** Dipakai untuk toggle favorit di background executor. */
    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    Recipe findById(int id);

    @Update
    void update(Recipe recipe);

    @Insert
    long insert(Recipe recipe);
}
