package com.example.foodorder.viewmodel;

import android.app.Application;
import android.util.Log;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.foodorder.R;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.model.CartItem;
import com.example.foodorder.model.Dish;
import com.example.foodorder.model.User;
import com.example.foodorder.utils.PinyinUtils;
import com.example.foodorder.utils.ShoppingCartManager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MenuViewModel extends AndroidViewModel {

    private AppDatabase database;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    private LiveData<List<Dish>> allDishes;
    private LiveData<List<Dish>> recommendedDishes;
    private LiveData<List<Dish>> specialDishes;

    private List<Dish> allDishList = new ArrayList<>();

    private MutableLiveData<List<Dish>> searchResults = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<Boolean> isSearching = new MutableLiveData<>(false);

    // 购物车数据（从单例同步）
    private MutableLiveData<List<CartItem>> cartItems = new MutableLiveData<>(new ArrayList<>());
    private MutableLiveData<String> totalPrice = new MutableLiveData<>("¥0.00");
    private MutableLiveData<Integer> itemCount = new MutableLiveData<>(0);

    private boolean isDataLoaded = false;

    public MenuViewModel(Application application) {
        super(application);
        database = AppDatabase.getInstance(application);
        allDishes = database.dishDao().getAllDishes();
        recommendedDishes = database.dishDao().getRecommendedDishes();
        specialDishes = database.dishDao().getSpecialDishes();

        // 监听单例变化，自动更新 LiveData
        ShoppingCartManager.getInstance().addListener(() -> {
            refreshCartFromManager();
        });

        refreshCartFromManager();

        loadAllDishList();
        loadSampleData();
        createSampleUser();
    }

    // ===== 从单例刷新购物车 =====
    private void refreshCartFromManager() {
        ShoppingCartManager manager = ShoppingCartManager.getInstance();
        List<CartItem> items = manager.getCartItems();
        cartItems.postValue(items);
        totalPrice.postValue(String.format("¥%.2f", manager.getTotalPrice()));
        itemCount.postValue(manager.getItemCount());
        Log.d("MenuViewModel", "购物车刷新：商品数=" + manager.getItemCount());
    }

    public LiveData<List<Dish>> getAllDishes() { return allDishes; }
    public LiveData<List<Dish>> getRecommendedDishes() { return recommendedDishes; }
    public LiveData<List<Dish>> getSpecialDishes() { return specialDishes; }
    public LiveData<List<CartItem>> getCartItems() { return cartItems; }
    public LiveData<String> getTotalPrice() { return totalPrice; }
    public LiveData<Integer> getItemCount() { return itemCount; }
    public LiveData<List<Dish>> getSearchResults() { return searchResults; }
    public LiveData<Boolean> getIsSearching() { return isSearching; }

    // ===== 购物车操作（委托给单例） =====
    public void addToCart(Dish dish) {
        ShoppingCartManager.getInstance().addToCart(dish);
        refreshCartFromManager();
    }

    public void removeFromCart(long dishId) {
        ShoppingCartManager.getInstance().removeFromCart(dishId);
        refreshCartFromManager();
    }

    public void updateQuantity(long dishId, int quantity) {
        ShoppingCartManager.getInstance().updateQuantity(dishId, quantity);
        refreshCartFromManager();
    }

    public void clearCart() {
        ShoppingCartManager.getInstance().clearCart();
        refreshCartFromManager();
    }

    // ===== 搜索 =====
    public void searchDishesByPinyin(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            searchResults.setValue(new ArrayList<>());
            isSearching.setValue(false);
            return;
        }

        isSearching.setValue(true);
        final String kw = keyword.trim();

        executor.execute(() -> {
            try {
                if (allDishList == null || allDishList.isEmpty()) {
                    List<Dish> dishes = database.dishDao().getAllDishesSync();
                    allDishList = (dishes != null && !dishes.isEmpty()) ? dishes : createSampleDishes();
                }

                List<Dish> results = PinyinUtils.filterByPinyin(allDishList, kw,
                        dish -> dish.getName());

                searchResults.postValue(results != null ? results : new ArrayList<>());
                isSearching.postValue(false);
            } catch (Exception e) {
                e.printStackTrace();
                searchResults.postValue(new ArrayList<>());
                isSearching.postValue(false);
            }
        });
    }

    public void clearSearch() {
        searchResults.setValue(new ArrayList<>());
        isSearching.setValue(false);
    }

    private void loadAllDishList() {
        executor.execute(() -> {
            try {
                List<Dish> dishes = database.dishDao().getAllDishesSync();
                if (dishes != null && !dishes.isEmpty()) {
                    allDishList = dishes;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private void loadSampleData() {
        if (isDataLoaded) return;

        executor.execute(() -> {
            try {
                List<Dish> existing = database.dishDao().getAllDishes().getValue();
                if (existing != null && !existing.isEmpty()) {
                    isDataLoaded = true;
                    return;
                }

                List<Dish> sampleDishes = createSampleDishes();
                for (Dish dish : sampleDishes) {
                    database.dishDao().insertDish(dish);
                }
                isDataLoaded = true;
                loadAllDishList();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private List<Dish> createSampleDishes() {
        List<Dish> list = new ArrayList<>();
        list.add(new Dish(1001, "招牌牛肉面", "精选牛腱子肉，慢火炖煮6小时", 38.0, "", "主食", true, false, 4.8, 256, R.drawable.dish_beef_noodle));
        list.add(new Dish(1002, "宫保鸡丁饭", "经典川菜，鸡肉嫩滑，花生酥脆", 32.0, "", "主食", true, false, 4.6, 189, R.drawable.dish_chicken));
        list.add(new Dish(1003, "清蒸鲈鱼", "鲜活鲈鱼，清蒸原汁原味", 58.0, "", "主食", false, true, 4.9, 98, R.drawable.dish_fish));
        list.add(new Dish(1004, "麻婆豆腐", "麻辣鲜香，豆腐嫩滑", 28.0, "", "主食", false, false, 4.7, 210, R.drawable.dish_tofu));
        list.add(new Dish(1005, "回锅肉", "肥而不腻，蒜苗飘香", 36.0, "", "主食", false, false, 4.6, 167, R.drawable.dish_pork));
        list.add(new Dish(1006, "铁板鱿鱼须", "铁板现烤，鱿鱼Q弹", 42.0, "", "主食", true, false, 4.8, 145, R.drawable.dish_squid));
        list.add(new Dish(1007, "红烧肉饭", "五花肉肥而不腻，入口即化", 45.0, "", "主食", false, false, 4.7, 198, R.drawable.dish_pork));
        list.add(new Dish(2001, "蔬菜沙拉", "新鲜时蔬，清爽开胃", 18.0, "", "配菜", false, false, 4.3, 145, R.drawable.dish_salad));
        list.add(new Dish(2002, "酸辣土豆丝", "酸辣爽口，家常美味", 16.0, "", "配菜", false, false, 4.4, 203, R.drawable.dish_potato));
        list.add(new Dish(3001, "鲜榨橙汁", "新鲜橙子，现榨无添加", 15.0, "", "饮品", true, false, 4.5, 312, R.drawable.dish_juice));
        list.add(new Dish(3002, "芒果布丁", "香甜软滑，饭后甜点", 22.0, "", "饮品", false, false, 4.5, 89, R.drawable.dish_mango));
        list.add(new Dish(3003, "西瓜汁", "夏日清凉，冰爽解渴", 18.0, "", "饮品", false, false, 4.6, 156, R.drawable.dish_juice));
        list.add(new Dish(4001, "番茄蛋花汤", "家常口味，营养丰富", 12.0, "", "汤品", false, false, 4.2, 78, R.drawable.dish_soup));
        return list;
    }

    private void createSampleUser() {
        executor.execute(() -> {
            try {
                User existing = database.userDao().getUserByPhone("13800138000");
                if (existing == null) {
                    User u = new User();
                    u.setName("张三");
                    u.setPhone("13800138000");
                    u.setPassword("123456");
                    u.setAvatar("https://picsum.photos/200/200?random=100");
                    u.setPoints(100);
                    u.setLevel("黄金会员");
                    u.setAddress("北京市朝阳区望京SOHO");
                    u.setCreateTime(new Date());
                    u.setLoggedIn(false);
                    database.userDao().insertUser(u);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}