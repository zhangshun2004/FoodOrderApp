package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.databinding.ActivityMainBinding;
import com.example.foodorder.model.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private NavController navController;
    private long currentUserId = -1;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 检查登录状态
        checkLoginStatus();

        setSupportActionBar(binding.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        navController = navHostFragment.getNavController();

        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home,
                R.id.nav_menu,
                R.id.nav_cart,
                R.id.nav_profile
        ).build();

        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.bottomNavigationView, navController);

        binding.bottomNavigationView.setOnNavigationItemSelectedListener(
                new com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        int itemId = item.getItemId();
                        if (itemId == R.id.nav_home) {
                            binding.toolbar.setTitle("智慧订餐");
                        } else if (itemId == R.id.nav_menu) {
                            binding.toolbar.setTitle("点餐");
                        } else if (itemId == R.id.nav_cart) {
                            binding.toolbar.setTitle("购物车");
                        } else if (itemId == R.id.nav_profile) {
                            binding.toolbar.setTitle("我的");
                        }
                        NavigationUI.onNavDestinationSelected(item, navController);
                        return true;
                    }
                }
        );

        binding.toolbar.setOnMenuItemClickListener(
                new androidx.appcompat.widget.Toolbar.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        if (item.getItemId() == R.id.action_scan) {
                            startActivity(new Intent(MainActivity.this, ScanActivity.class));
                            return true;
                        }
                        return false;
                    }
                }
        );

        // 处理扫码跳转
        Intent intent = getIntent();
        String navigateTo = intent.getStringExtra("navigate_to");
        if ("menu".equals(navigateTo)) {
            String tableNumber = intent.getStringExtra("table_number");
            if (tableNumber != null) {
                Toast.makeText(this, "欢迎 " + tableNumber + " 号桌客人", Toast.LENGTH_SHORT).show();
                binding.bottomNavigationView.setSelectedItemId(R.id.nav_menu);
            }
        }
    }

    private void checkLoginStatus() {
        executor.execute(() -> {
            User currentUser = AppDatabase.getInstance(this).userDao().getCurrentLoggedInUser();
            if (currentUser == null) {
                // 未登录，跳转到登录页面
                runOnUiThread(() -> {
                    Intent intent = new Intent(this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                });
            } else {
                currentUserId = currentUser.getId();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        return navController.navigateUp() || super.onSupportNavigateUp();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}