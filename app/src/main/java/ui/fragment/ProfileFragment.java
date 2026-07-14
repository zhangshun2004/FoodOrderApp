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
import com.bumptech.glide.Glide;
import com.example.foodorder.R;
import com.example.foodorder.databinding.FragmentProfileBinding;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.model.MemberLevel;
import com.example.foodorder.model.User;
import com.example.foodorder.ui.activity.AddressActivity;
import com.example.foodorder.ui.activity.CouponActivity;
import com.example.foodorder.ui.activity.ExchangeActivity;
import com.example.foodorder.ui.activity.LoginActivity;
import com.example.foodorder.ui.activity.MemberActivity;
import com.example.foodorder.ui.activity.OrderListActivity;
import com.example.foodorder.ui.activity.SettingsActivity;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;
    private User currentUser;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        loadUserData();

        binding.llMyOrders.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), OrderListActivity.class));
        });

        binding.llAddress.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), AddressActivity.class));
        });

        binding.llCoupons.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), CouponActivity.class));
        });

        binding.llSettings.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), SettingsActivity.class));
        });

        binding.ivAvatar.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), MemberActivity.class));
        });

        binding.tvUserName.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), MemberActivity.class));
        });

        binding.tvPoints.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), MemberActivity.class));
        });

        // 点击等级进入会员中心
        binding.tvUserLevel.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), MemberActivity.class));
        });
    }

    private void loadUserData() {
        executor.execute(() -> {
            User user = AppDatabase.getInstance(requireContext()).userDao().getCurrentLoggedInUser();
            requireActivity().runOnUiThread(() -> {
                if (user != null) {
                    currentUser = user;
                    binding.tvUserName.setText(user.getName());

                    // 显示等级图标 + 等级名称
                    String icon = MemberLevel.getLevelIcon(user.getLevel());
                    binding.tvUserLevel.setText(icon + " " + user.getLevel());
                    binding.tvUserLevel.setTextColor(MemberLevel.getLevelColor(user.getLevel()));

                    binding.tvPoints.setText("积分: " + user.getPoints());

                    if (user.getAvatar() != null && !user.getAvatar().isEmpty()) {
                        Glide.with(binding.ivAvatar.getContext())
                                .load(user.getAvatar())
                                .placeholder(R.drawable.ic_person)
                                .circleCrop()
                                .into(binding.ivAvatar);
                    }
                }
            });
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        loadUserData();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
        executor.shutdown();
    }
}