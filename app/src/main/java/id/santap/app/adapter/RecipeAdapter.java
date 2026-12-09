package id.santap.app.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import id.santap.app.R;
import id.santap.app.databinding.ItemRecipeBinding;
import id.santap.app.model.Recipe;

/**
 * Adapter daftar resep dengan DiffUtil. Tinggi foto diatur dari photoRatio
 * supaya efek staggered terlihat alami.
 */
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

    /** Animasi masuk singkat saat item pertama kali tampil. */
    private void animateItemEntry(View itemView, int position) {
        itemView.animate().cancel();
        if (position > lastAnimatedPosition) {
            lastAnimatedPosition = position;
            float start = 24f * itemView.getResources().getDisplayMetrics().density;
            itemView.setAlpha(0f);
            itemView.setTranslationY(start);
            itemView.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(260)
                    .setStartDelay(Math.min(position, 8) * 25L)
                    .start();
        } else {
            itemView.setAlpha(1f);
            itemView.setTranslationY(0f);
        }
    }

    /** Animasi kecil saat ikon hati ditekan (scale/bounce). */
    private void animateFavorite(View view) {
        view.animate().cancel();
        view.setScaleX(0.85f);
        view.setScaleY(0.85f);
        view.animate()
                .scaleX(1.18f)
                .scaleY(1.18f)
                .setDuration(120)
                .withEndAction(() -> view.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(120)
                        .start())
                .start();
    }

    public static class RecipeViewHolder extends RecyclerView.ViewHolder {

        public final ItemRecipeBinding b;

        public RecipeViewHolder(ItemRecipeBinding binding) {
            super(binding.getRoot());
            this.b = binding;
        }

        /** Utamakan drawable lokal; photoUrl hanya cadangan. */
        Object resolvePhoto(Recipe recipe) {
            int resId = b.imgRecipe.getResources().getIdentifier(
                    recipe.getPhotoRes(), "drawable",
                    b.imgRecipe.getContext().getPackageName());
            if (resId != 0) {
                return resId;
            }
            return recipe.getPhotoUrl();
        }
    }
}
