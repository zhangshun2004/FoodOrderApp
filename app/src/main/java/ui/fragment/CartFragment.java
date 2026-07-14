package com.example.foodorder.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.foodorder.R;
import com.example.foodorder.databinding.FragmentCartBinding;
import com.example.foodorder.model.CartItem;
import com.example.foodorder.ui.activity.CheckoutActivity;
import com.example.foodorder.ui.adapter.CartAdapter;
import com.example.foodorder.viewmodel.MenuViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    private FragmentCartBinding binding;
    private MenuViewModel menuViewModel;
    private CartAdapter cartAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentCartBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        menuViewModel = new ViewModelProvider(requireActivity()).get(MenuViewModel.class);

        cartAdapter = new CartAdapter(new CartAdapter.OnCartActionListener() {
            @Override
            public void onQuantityChanged(long dishId, int quantity) {
                menuViewModel.updateQuantity(dishId, quantity);
            }

            @Override
            public void onItemRemoved(long dishId) {
                menuViewModel.removeFromCart(dishId);
            }
        });

        binding.rvCartItems.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCartItems.setAdapter(cartAdapter);

        // ====== 观察购物车数据（自动刷新） ======
        menuViewModel.getCartItems().observe(getViewLifecycleOwner(), items -> {
            if (items == null || items.isEmpty()) {
                binding.llEmptyCart.setVisibility(View.VISIBLE);
                binding.rvCartItems.setVisibility(View.GONE);
                binding.llCheckout.setVisibility(View.GONE);
            } else {
                binding.llEmptyCart.setVisibility(View.GONE);
                binding.rvCartItems.setVisibility(View.VISIBLE);
                binding.llCheckout.setVisibility(View.VISIBLE);
                cartAdapter.updateData(items);
            }
        });

        menuViewModel.getTotalPrice().observe(getViewLifecycleOwner(), price -> {
            binding.tvTotalPrice.setText("合计：" + price);
        });

        binding.btnCheckout.setOnClickListener(v -> {
            List<CartItem> cartItems = menuViewModel.getCartItems().getValue();
            if (cartItems == null || cartItems.isEmpty()) {
                Toast.makeText(getContext(), "购物车为空", Toast.LENGTH_SHORT).show();
                return;
            }

            double total = 0;
            for (CartItem item : cartItems) {
                total += item.getTotalPrice();
            }

            Intent intent = new Intent(getActivity(), CheckoutActivity.class);
            intent.putExtra("cart_items", new ArrayList<>(cartItems));
            intent.putExtra("total_price", total);
            startActivityForResult(intent, 1001);
        });

        binding.btnGoShopping.setOnClickListener(v -> {
            BottomNavigationView navView = requireActivity().findViewById(R.id.bottomNavigationView);
            if (navView != null) {
                navView.setSelectedItemId(R.id.nav_menu);
            }
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == getActivity().RESULT_OK) {
            menuViewModel.clearCart();
            Toast.makeText(getContext(), "订单已提交，可在「我的订单」中查看", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}