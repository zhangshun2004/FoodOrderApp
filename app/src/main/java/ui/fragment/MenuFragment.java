package com.example.foodorder.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.foodorder.databinding.FragmentMenuBinding;
import com.example.foodorder.model.Dish;
import com.example.foodorder.ui.adapter.DishAdapter;
import com.example.foodorder.viewmodel.MenuViewModel;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MenuFragment extends Fragment {

    private FragmentMenuBinding binding;
    private MenuViewModel viewModel;
    private DishAdapter dishAdapter;

    private List<String> categories = Arrays.asList("全部", "主食", "配菜", "饮品", "汤品");

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentMenuBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(MenuViewModel.class);

        dishAdapter = new DishAdapter(new DishAdapter.OnAddToCartListener() {
            @Override
            public void onAddToCart(Dish dish) {
                viewModel.addToCart(dish);
            }
        });

        binding.rvDishes.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvDishes.setAdapter(dishAdapter);

        // 添加分类标签
        for (String category : categories) {
            binding.tabLayout.addTab(binding.tabLayout.newTab().setText(category));
        }

        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                String category = tab.getText().toString();
                if ("全部".equals(category)) {
                    viewModel.getAllDishes().observe(getViewLifecycleOwner(), dishes -> {
                        dishAdapter.updateData(dishes);
                    });
                } else {
                    viewModel.getAllDishes().observe(getViewLifecycleOwner(), dishes -> {
                        // 使用 for 循环过滤（Java 7 兼容）
                        List<Dish> filtered = new ArrayList<>();
                        for (Dish d : dishes) {
                            if (category.equals(d.getCategory())) {
                                filtered.add(d);
                            }
                        }
                        dishAdapter.updateData(filtered);
                    });
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // 默认加载全部菜品
        viewModel.getAllDishes().observe(getViewLifecycleOwner(), dishes -> {
            dishAdapter.updateData(dishes);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}