package id.santap.app.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.graphics.Insets;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import id.santap.app.R;
import id.santap.app.adapter.RecipeAdapter;
import id.santap.app.databinding.ActivityMainBinding;
import id.santap.app.model.Recipe;
import android.view.animation.DecelerateInterpolator;

public class MainActivity extends AppCompatActivity {

    private static final String STATE_QUERY = "state_query";
    private static final String STATE_CATEGORY = "state_category";
    private static final String STATE_SCROLL = "state_scroll";
    private static final String STATE_SCROLL_OFFSET = "state_scroll_offset";

    private ActivityMainBinding binding;
    private RecipeAdapter adapter;
    private final List<Recipe> recipeList = new ArrayList<>();   // data yang sedang tampil
    private RecipeViewModel viewModel;
    private View emptyStateView;

    private StaggeredGridLayoutManager layoutManager;
    private ObjectAnimator skeletonAnimator;
    private boolean initialLoadDone = false;
    private int pendingScrollPosition = RecyclerView.NO_POSITION;
    private int pendingScrollOffset = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        emptyStateView = binding.emptyStateView;
        viewModel = new ViewModelProvider(this).get(RecipeViewModel.class);

        restoreState(savedInstanceState);
        configureSystemBars();
        setupWindowInsets();
        setupRecyclerView();
        setupSearch();
        setupChips();
        setupPullToRefresh();
        setupEmptyStateButton();
        observeData();
        showSkeleton();
    }

    private void configureSystemBars() {
        boolean nightMode = (getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        // Toolbar gelap di mode terang -> ikon terang; toolbar terang di mode gelap -> ikon gelap.
        controller.setAppearanceLightStatusBars(nightMode);
        controller.setAppearanceLightNavigationBars(!nightMode);
    }

    private void setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            binding.appBar.setPadding(0, bars.top, 0, 0);

            int horizontal = dp(10);
            binding.rvRecipes.setPadding(horizontal, dp(6), horizontal, dp(12) + bars.bottom);
            binding.skeletonContainer.setPadding(horizontal, dp(6), horizontal, dp(12) + bars.bottom);
            binding.emptyStateView.setPadding(dp(32), dp(24), dp(32), dp(24) + bars.bottom);
            return windowInsets;
        });
        ViewCompat.requestApplyInsets(binding.getRoot());
    }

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

    // ---------------------------------------------------------------- Search

    private void setupSearch() {
        binding.etSearch.setText(viewModel.getQuery());
        binding.etSearch.setSelection(binding.etSearch.getText().length());
        updateClearButton(viewModel.getQuery());

        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                viewModel.setQuery(query);
                updateClearButton(query);
            }
        });

        binding.btnClearSearch.setOnClickListener(v -> {
            binding.etSearch.setText("");
            binding.etSearch.requestFocus();
            showKeyboard(binding.etSearch);
        });

        binding.etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                hideKeyboard();
                binding.etSearch.clearFocus();
                return true;
            }
            return false;
        });
    }

    private void updateClearButton(String query) {
        binding.btnClearSearch.setVisibility(query.isEmpty() ? View.GONE : View.VISIBLE);
    }

    // ----------------------------------------------------------------- Chips

    private void setupChips() {
        // Pasang posisi chip dari ViewModel dulu, baru listener (agar tidak memicu filter ganda).
        checkChipForCategory(viewModel.getCategory());

        binding.chipGroupCategory.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;
            viewModel.setCategory(categoryForChip(checkedIds.get(0)));
        });
    }

    private void checkChipForCategory(String category) {
        int chipId = chipIdForCategory(category);
        if (binding.chipGroupCategory.getCheckedChipId() != chipId) {
            binding.chipGroupCategory.check(chipId);
        }
    }

    private int chipIdForCategory(String category) {
        if (RecipeViewModel.CATEGORY_FAVORITE.equals(category)) return R.id.chipFavorite;
        if ("Nasi".equals(category)) return R.id.chipNasi;
        if ("Sup".equals(category)) return R.id.chipSup;
        if ("Sate".equals(category)) return R.id.chipSate;
        if ("Salad".equals(category)) return R.id.chipSalad;
        if ("Dessert".equals(category)) return R.id.chipDessert;
        if ("Lainnya".equals(category)) return R.id.chipOther;
        return R.id.chipAll;
    }

    private String categoryForChip(int chipId) {
        if (chipId == R.id.chipNasi) return "Nasi";
        if (chipId == R.id.chipSup) return "Sup";
        if (chipId == R.id.chipSate) return "Sate";
        if (chipId == R.id.chipSalad) return "Salad";
        if (chipId == R.id.chipDessert) return "Dessert";
        if (chipId == R.id.chipOther) return "Lainnya";
        if (chipId == R.id.chipFavorite) return RecipeViewModel.CATEGORY_FAVORITE;
        return RecipeViewModel.CATEGORY_ALL;
    }

    // ------------------------------------------------------------ Refresh dll

    private void setupPullToRefresh() {
        binding.swipeRefresh.setColorSchemeResources(
                R.color.santap_primary,
                R.color.santap_secondary,
                R.color.santap_accent);
        binding.swipeRefresh.setOnRefreshListener(() ->
                binding.getRoot().postDelayed(() -> {
                    if (isFinishing() || isDestroyed()) return;
                    binding.swipeRefresh.setRefreshing(false);
                    viewModel.refresh();
                }, 600));
    }

    private void setupEmptyStateButton() {
        binding.btnResetSearch.setOnClickListener(v -> {
            binding.etSearch.setText("");
            binding.etSearch.clearFocus();
            hideKeyboard();
            checkChipForCategory(RecipeViewModel.CATEGORY_ALL);
            viewModel.setCategory(RecipeViewModel.CATEGORY_ALL);
            // Observer LiveData akan memanggil checkEmptyState() setelah filter berubah.
        });
    }

    // ------------------------------------------------------------ Empty state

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

    // ---------------------------------------------------------------- Skeleton

    private void showSkeleton() {
        binding.skeletonContainer.setAlpha(1f);
        binding.skeletonContainer.setVisibility(View.VISIBLE);
        skeletonAnimator = ObjectAnimator.ofFloat(
                binding.skeletonContainer, View.ALPHA, 1f, 0.45f);
        skeletonAnimator.setDuration(700);
        skeletonAnimator.setRepeatMode(ValueAnimator.REVERSE);
        skeletonAnimator.setRepeatCount(ValueAnimator.INFINITE);
        skeletonAnimator.start();
    }

    private void hideSkeleton() {
        if (skeletonAnimator != null) {
            skeletonAnimator.cancel();
            skeletonAnimator = null;
        }
        binding.skeletonContainer.animate()
                .alpha(1f)
                .setDuration(150)
                .withEndAction(() -> binding.skeletonContainer.setVisibility(View.GONE))
                .start();
    }

    // ---------------------------------------------------------------- Detail

    private void openDetail(Recipe recipe, View sharedImage) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_RECIPE_ID, recipe.getId());

        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(
                this, sharedImage, "photo_" + recipe.getId());
        startActivity(intent, options.toBundle());
    }

    // ----------------------------------------------------------------- State

    private void restoreState(Bundle savedInstanceState) {
        if (savedInstanceState == null) return;

        String query = savedInstanceState.getString(STATE_QUERY, "");
        String category = savedInstanceState.getString(
                STATE_CATEGORY, RecipeViewModel.CATEGORY_ALL);
        viewModel.setQuery(query);
        viewModel.setCategory(category);

        pendingScrollPosition = savedInstanceState.getInt(
                STATE_SCROLL, RecyclerView.NO_POSITION);
        pendingScrollOffset = savedInstanceState.getInt(STATE_SCROLL_OFFSET, 0);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (binding == null || viewModel == null) return;

        outState.putString(STATE_QUERY, viewModel.getQuery());
        outState.putString(STATE_CATEGORY, viewModel.getCategory());

        int position = RecyclerView.NO_POSITION;
        int offset = 0;
        if (layoutManager != null) {
            int[] positions = layoutManager.findFirstVisibleItemPositions(null);
            for (int p : positions) {
                if (p != RecyclerView.NO_POSITION && (position == RecyclerView.NO_POSITION
                        || p < position)) {
                    position = p;
                }
            }
            if (position != RecyclerView.NO_POSITION) {
                View first = layoutManager.findViewByPosition(position);
                if (first != null) {
                    offset = first.getTop() - binding.rvRecipes.getPaddingTop();
                }
            }
        }
        outState.putInt(STATE_SCROLL, position);
        outState.putInt(STATE_SCROLL_OFFSET, offset);
    }

    @Override
    protected void onDestroy() {
        if (skeletonAnimator != null) {
            skeletonAnimator.cancel();
            skeletonAnimator = null;
        }
        super.onDestroy();
    }

    // ---------------------------------------------------------------- Helper

    private void hideKeyboard() {
        InputMethodManager imm = getSystemService(InputMethodManager.class);
        if (imm != null && getCurrentFocus() != null) {
            imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
        }
    }

    private void showKeyboard(View view) {
        InputMethodManager imm = getSystemService(InputMethodManager.class);
        if (imm != null) {
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
