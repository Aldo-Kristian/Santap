package id.santap.app.ui;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;

import id.santap.app.R;
import id.santap.app.databinding.ActivityDetailBinding;
import id.santap.app.databinding.ItemStepBinding;
import id.santap.app.model.Recipe;

/**
 * Halaman detail: foto zoomable (PhotoView), durasi & porsi, bahan, dan langkah.
 */
public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_RECIPE_ID = "extra_recipe_id";

    private ActivityDetailBinding binding;
    private RecipeViewModel viewModel;
    private Recipe currentRecipe;
    private int recipeId;
    private boolean contentBound = false;
    private boolean transitionStarted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        supportPostponeEnterTransition();

        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        recipeId = getIntent().getIntExtra(EXTRA_RECIPE_ID, -1);
        if (recipeId <= 0) {
            finish();
            return;
        }

        viewModel = new ViewModelProvider(this).get(RecipeViewModel.class);

        configureSystemBars();
        setupWindowInsets();
        setupToolbar();
        ViewCompat.setTransitionName(binding.imgRecipe, "photo_" + recipeId);

        observeRecipe();

        // Jaring pengaman: jangan biarkan transisi tertahan bila Glide gagal total.
        binding.getRoot().postDelayed(this::startPostponedTransition, 700);
    }

    private void configureSystemBars() {
        boolean nightMode = (getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        controller.setAppearanceLightStatusBars(nightMode);
        controller.setAppearanceLightNavigationBars(!nightMode);
    }

    private void setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            binding.appBarDetail.setPadding(0, bars.top, 0, 0);
            binding.scrollDetail.setPadding(0, 0, 0, bars.bottom);
            return windowInsets;
        });
        ViewCompat.requestApplyInsets(binding.getRoot());
    }

    private void setupToolbar() {
        binding.toolbarDetail.setNavigationOnClickListener(
                v -> getOnBackPressedDispatcher().onBackPressed());

        // Kembali dengan shared element transition (bukan sekadar finish()).
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                supportFinishAfterTransition();
            }
        });

        binding.toolbarDetail.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_favorite) {
                if (currentRecipe != null) {
                    viewModel.toggleFavorite(currentRecipe);
                }
                return true;
            }
            return false;
        });
    }

    private void observeRecipe() {        viewModel.getRecipe(recipeId).observe(this, recipe -> {
            if (recipe == null) return;

            currentRecipe = recipe;
            if (!contentBound) {
                contentBound = true;
                bindRecipe(recipe);
            }
            updateFavoriteIcon(recipe.isFavorite());
        });
    }

    private void bindRecipe(Recipe recipe) {
        binding.tvTitle.setText(recipe.getTitle());
        binding.tvAuthor.setText(getString(R.string.by_author, recipe.getAuthor()));
        binding.tvCategory.setText(recipe.getCategory());
        binding.tvCookTime.setText(getString(
                R.string.format_minutes, recipe.getCookTimeMinutes()));
        binding.tvServings.setText(getString(
                R.string.format_servings, recipe.getServings()));
        binding.imgRecipe.setContentDescription("Foto " + recipe.getTitle());

        bindIngredients(recipe.getIngredients());
        bindSteps(recipe.getSteps());

        Glide.with(this)
                .load(resolvePhoto(recipe))
                .placeholder(R.drawable.placeholder_food)
                .error(R.drawable.error_food)
                .centerCrop()
                .listener(new RequestListener<Drawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model,
                                                @NonNull Target<Drawable> target,
                                                boolean isFirstResource) {
                        startPostponedTransition();
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(@NonNull Drawable resource, @NonNull Object model,
                                                   Target<Drawable> target,
                                                   @NonNull DataSource dataSource,
                                                   boolean isFirstResource) {
                        startPostponedTransition();
                        return false;
                    }
                })
                .into(binding.imgRecipe);
    }

    private void bindIngredients(String ingredients) {
        LinearLayout container = binding.containerIngredients;
        container.removeAllViews();

        for (String raw : ingredients.split("\n")) {
            String item = raw.trim();
            if (item.isEmpty()) continue;

            TextView row = new TextView(this);
            row.setText("•  " + item);
            row.setTextColor(ContextCompat.getColor(this, R.color.santap_text_primary));
            row.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            row.setLineSpacing(dp(3), 1f);
            row.setPadding(0, 0, 0, dp(8));
            container.addView(row);
        }
    }

    private void bindSteps(String steps) {
        LinearLayout container = binding.containerSteps;
        container.removeAllViews();

        String[] lines = steps.split("\n");
        int number = 0;
        for (String raw : lines) {
            String step = raw.trim();
            if (step.isEmpty()) continue;
            number++;

            ItemStepBinding item = ItemStepBinding.inflate(
                    getLayoutInflater(), container, false);
            item.tvStepNumber.setText(String.valueOf(number));
            item.tvStepNumber.setContentDescription(
                    getString(R.string.step_number_description, number));
            item.tvStepText.setText(step);
            container.addView(item.getRoot());
        }
    }

    private void updateFavoriteIcon(boolean favorite) {
        MenuItem item = binding.toolbarDetail.getMenu().findItem(R.id.action_favorite);
        if (item == null) return;

        Drawable icon = AppCompatResources.getDrawable(
                this, favorite ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
        if (icon != null) {
            icon = icon.mutate();
            DrawableCompat.setTint(icon,
                    ContextCompat.getColor(this, R.color.santap_on_primary));
            item.setIcon(icon);
        }
        item.setTitle(favorite ? R.string.cd_favorite_remove : R.string.cd_favorite_add);
    }

    private void startPostponedTransition() {
        if (transitionStarted) return;
        transitionStarted = true;
        if (!isFinishing() && !isDestroyed()) {
            supportStartPostponedEnterTransition();
        }
    }

    /** Utamakan drawable lokal; photoUrl hanya cadangan. */
    private Object resolvePhoto(Recipe recipe) {
        int resId = getResources().getIdentifier(
                recipe.getPhotoRes(), "drawable", getPackageName());
        if (resId != 0) {
            return resId;
        }
        return recipe.getPhotoUrl();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
