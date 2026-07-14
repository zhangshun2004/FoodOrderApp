package com.example.foodorder.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.model.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserViewModel extends AndroidViewModel {

    private AppDatabase database;
    private ExecutorService executor = Executors.newSingleThreadExecutor();

    private MutableLiveData<User> currentUser = new MutableLiveData<>();

    public UserViewModel(Application application) {
        super(application);
        database = AppDatabase.getInstance(application);
    }

    public LiveData<User> getCurrentUser() { return currentUser; }

    public void loadUser(long userId) {
        executor.execute(() -> {
            User user = database.userDao().getUserById(userId);
            currentUser.postValue(user);
        });
    }

    public void updateUser(User user) {
        executor.execute(() -> {
            database.userDao().updateUser(user);
            currentUser.postValue(user);
        });
    }

    public void addPoints(long userId, int points) {
        executor.execute(() -> {
            database.userDao().addPoints(userId, points);
            loadUser(userId);
        });
    }

    public void loadDefaultUser() {
        executor.execute(() -> {
            User user = database.userDao().getUserById(1);
            currentUser.postValue(user);
        });
    }
}