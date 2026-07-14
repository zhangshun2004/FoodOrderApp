package com.example.foodorder.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.foodorder.R;
import com.example.foodorder.databinding.FragmentHomeBinding;
import com.example.foodorder.model.Dish;
import com.example.foodorder.ui.activity.AiChatActivity;
import com.example.foodorder.ui.activity.DeliveryActivity;
import com.example.foodorder.ui.activity.DishDetailActivity;
import com.example.foodorder.ui.activity.MemberActivity;
import com.example.foodorder.ui.activity.MerchantSelectActivity;
import com.example.foodorder.ui.activity.ScanActivity;
import com.example.foodorder.ui.adapter.BannerAdapter;
import com.example.foodorder.ui.adapter.DishAdapter;
import com.example.foodorder.viewmodel.MenuViewModel;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private MenuViewModel viewModel;
    private DishAdapter recommendedAdapter;
    private DishAdapter specialAdapter;
    private DishAdapter searchResultAdapter;
    private BannerAdapter bannerAdapter;

    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable autoScrollRunnable;
    private int currentBannerPosition = 0;

    private Handler searchHandler = new Handler(Looper.getMainLooper());
    private Runnable searchRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(MenuViewModel.class);

        // ====== 初始化推荐菜品适配器 ======
        recommendedAdapter = new DishAdapter(dish -> {
            viewModel.addToCart(dish);
            Toast.makeText(getContext(), "已添加：" + dish.getName(), Toast.LENGTH_SHORT).show();
        });

        binding.rvRecommended.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false)
        );
        binding.rvRecommended.setAdapter(recommendedAdapter);

        // ====== 初始化特价菜品适配器 ======
        specialAdapter = new DishAdapter(dish -> viewModel.addToCart(dish));
        binding.rvSpecial.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvSpecial.setAdapter(specialAdapter);

        // ====== 初始化搜索结果适配器 ======
        searchResultAdapter = new DishAdapter(dish -> {
            viewModel.addToCart(dish);
            Toast.makeText(getContext(), "已添加：" + dish.getName(), Toast.LENGTH_SHORT).show();
        });

        // 注意：这里不设置 LayoutManager，在显示搜索结果时再设置

        // ====== 初始化轮播图适配器 ======
        bannerAdapter = new BannerAdapter(dish -> {
            Intent intent = new Intent(getActivity(), DishDetailActivity.class);
            intent.putExtra("dish", dish);
            startActivity(intent);
        });

        binding.viewPagerBanner.setAdapter(bannerAdapter);
        binding.viewPagerBanner.setOffscreenPageLimit(3);

        // ====== 观察数据 ======
        viewModel.getRecommendedDishes().observe(getViewLifecycleOwner(), dishes -> {
            recommendedAdapter.updateData(dishes);
            updateBanner(dishes);
        });

        viewModel.getSpecialDishes().observe(getViewLifecycleOwner(), dishes -> {
            specialAdapter.updateData(dishes);
        });

        // ====== 观察搜索结果 ======
        viewModel.getSearchResults().observe(getViewLifecycleOwner(), results -> {
            if (results == null || results.isEmpty()) {
                binding.tvNoResult.setVisibility(View.VISIBLE);
                binding.rvSearchResults.setVisibility(View.GONE);
            } else {
                // 设置搜索结果布局
                if (binding.rvSearchResults.getLayoutManager() == null) {
                    binding.rvSearchResults.setLayoutManager(new LinearLayoutManager(getContext()));
                }
                binding.rvSearchResults.setAdapter(searchResultAdapter);
                binding.tvNoResult.setVisibility(View.GONE);
                binding.rvSearchResults.setVisibility(View.VISIBLE);
                searchResultAdapter.updateData(results);
            }
        });

        viewModel.getIsSearching().observe(getViewLifecycleOwner(), isSearching -> {
            if (isSearching) {
                binding.tvNoResult.setVisibility(View.VISIBLE);
                binding.tvNoResult.setText("🔍 搜索中...");
                binding.rvSearchResults.setVisibility(View.GONE);
            }
        });

        // ====== 搜索功能 ======
        androidx.appcompat.widget.SearchView searchView = binding.searchView;

        searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                if (query != null && !query.trim().isEmpty()) {
                    performSearch(query.trim());
                } else {
                    clearSearch();
                }
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (searchRunnable != null) {
                    searchHandler.removeCallbacks(searchRunnable);
                }

                if (newText == null || newText.trim().isEmpty()) {
                    clearSearch();
                    return true;
                }

                final String keyword = newText.trim();
                searchRunnable = () -> performSearch(keyword);
                searchHandler.postDelayed(searchRunnable, 300);
                return true;
            }
        });

        searchView.setOnCloseListener(() -> {
            clearSearch();
            return false;
        });

        // ====== 快捷入口 ======
        View llScan = view.findViewById(R.id.llScan);
        if (llScan != null) {
            llScan.setOnClickListener(v -> {
                startActivity(new Intent(getActivity(), ScanActivity.class));
            });
        }

        View llBooking = view.findViewById(R.id.llBooking);
        if (llBooking != null) {
            llBooking.setOnClickListener(v -> {
                startActivity(new Intent(getActivity(), MerchantSelectActivity.class));
            });
        }

        View llDelivery = view.findViewById(R.id.llDelivery);
        if (llDelivery != null) {
            llDelivery.setOnClickListener(v -> {
                startActivity(new Intent(getActivity(), DeliveryActivity.class));
            });
        }

        View llVip = view.findViewById(R.id.llVip);
        if (llVip != null) {
            llVip.setOnClickListener(v -> {
                startActivity(new Intent(getActivity(), MemberActivity.class));
            });
        }

        // ====== AI智能助手入口 ======
        View llAiAssistant = view.findViewById(R.id.llAiAssistant);
        if (llAiAssistant != null) {
            llAiAssistant.setOnClickListener(v -> {
                startActivity(new Intent(getActivity(), AiChatActivity.class));
            });
        }
    }

    // ====== 执行搜索 ======
    private void performSearch(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            clearSearch();
            return;
        }
        showSearchResults(true);
        viewModel.searchDishesByPinyin(keyword);
    }

    private void clearSearch() {
        viewModel.clearSearch();
        showSearchResults(false);
    }

    private void showSearchResults(boolean show) {
        if (show) {
            // 搜索模式：隐藏首页内容，显示搜索结果
            binding.viewPagerBanner.setVisibility(View.GONE);
            binding.llBannerDots.setVisibility(View.GONE);
            binding.llShortcut.setVisibility(View.GONE);
            binding.tvRecommendedTitle.setVisibility(View.GONE);
            binding.rvRecommended.setVisibility(View.GONE);
            binding.tvSpecialTitle.setVisibility(View.GONE);
            binding.rvSpecial.setVisibility(View.GONE);
            binding.llAiAssistant.setVisibility(View.GONE);

            binding.llSearchResults.setVisibility(View.VISIBLE);
        } else {
            // 正常模式：显示首页内容
            binding.viewPagerBanner.setVisibility(View.VISIBLE);
            binding.llBannerDots.setVisibility(View.VISIBLE);
            binding.llShortcut.setVisibility(View.VISIBLE);
            binding.tvRecommendedTitle.setVisibility(View.VISIBLE);
            binding.rvRecommended.setVisibility(View.VISIBLE);
            binding.tvSpecialTitle.setVisibility(View.VISIBLE);
            binding.rvSpecial.setVisibility(View.VISIBLE);
            binding.llAiAssistant.setVisibility(View.VISIBLE);

            binding.llSearchResults.setVisibility(View.GONE);
            binding.rvSearchResults.setVisibility(View.GONE);
            binding.tvNoResult.setVisibility(View.GONE);
        }
    }

    // ====== 轮播图 ======
    private void updateBanner(List<Dish> dishes) {
        if (dishes == null || dishes.isEmpty()) {
            List<Dish> fallback = new ArrayList<>();
            fallback.add(createFallbackDish("招牌牛肉面", "精选牛腱子肉", 38.0, R.drawable.dish_beef_noodle));
            fallback.add(createFallbackDish("宫保鸡丁饭", "经典川菜", 32.0, R.drawable.dish_chicken));
            fallback.add(createFallbackDish("清蒸鲈鱼", "鲜活鲈鱼", 58.0, R.drawable.dish_fish));
            bannerAdapter.updateData(fallback);
            setupDots(fallback.size());
            startAutoScroll(fallback.size());
            return;
        }

        List<Dish> bannerDishes = new ArrayList<>();
        int count = Math.min(dishes.size(), 3);
        for (int i = 0; i < count; i++) {
            bannerDishes.add(dishes.get(i));
        }
        bannerAdapter.updateData(bannerDishes);
        setupDots(bannerDishes.size());
        startAutoScroll(bannerDishes.size());
    }

    private Dish createFallbackDish(String name, String desc, double price, int img) {
        Dish d = new Dish();
        d.setName(name);
        d.setDescription(desc);
        d.setPrice(price);
        d.setLocalImageResId(img);
        d.setRecommended(true);
        return d;
    }

    private void setupDots(int count) {
        binding.llBannerDots.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(getContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.ic_dot_selected : R.drawable.ic_dot_unselected);
            binding.llBannerDots.addView(dot);
        }

        binding.viewPagerBanner.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateDots(position);
                currentBannerPosition = position;
            }
        });
    }

    private void updateDots(int pos) {
        int count = binding.llBannerDots.getChildCount();
        for (int i = 0; i < count; i++) {
            ImageView dot = (ImageView) binding.llBannerDots.getChildAt(i);
            dot.setImageResource(i == pos ? R.drawable.ic_dot_selected : R.drawable.ic_dot_unselected);
        }
    }

    private void startAutoScroll(int count) {
        if (count <= 1) return;
        stopAutoScroll();
        autoScrollRunnable = () -> {
            int total = bannerAdapter.getItemCount();
            if (total > 0) {
                int next = (currentBannerPosition + 1) % total;
                binding.viewPagerBanner.setCurrentItem(next, true);
                currentBannerPosition = next;
            }
            handler.postDelayed(autoScrollRunnable, 3000);
        };
        handler.postDelayed(autoScrollRunnable, 3000);
    }

    private void stopAutoScroll() {
        if (autoScrollRunnable != null) {
            handler.removeCallbacks(autoScrollRunnable);
            autoScrollRunnable = null;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        int count = bannerAdapter.getItemCount();
        if (count > 1) startAutoScroll(count);
    }

    @Override
    public void onPause() {
        super.onPause();
        stopAutoScroll();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopAutoScroll();
        handler.removeCallbacksAndMessages(null);
        searchHandler.removeCallbacksAndMessages(null);
        binding = null;
    }
}