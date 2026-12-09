package id.santap.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

import id.santap.app.model.Recipe;

public class RecipeTest {

    @Test
    public void recipeEqualityUsesAllDisplayedFields() {
        Recipe a = new Recipe();
        a.setId(1);
        a.setTitle("Nasi Goreng");
        a.setAuthor("Dewi");
        a.setCategory("Nasi");
        a.setPhotoRes("food_01");

        Recipe b = new Recipe();
        b.setId(1);
        b.setTitle("Nasi Goreng");
        b.setAuthor("Dewi");
        b.setCategory("Nasi");
        b.setPhotoRes("food_01");

        assertEquals(a, b);
        b.setFavorite(true);
        assertNotEquals(a, b);
    }
}
