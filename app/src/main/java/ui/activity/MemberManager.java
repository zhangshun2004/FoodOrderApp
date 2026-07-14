package com.example.foodorder.utils;

import android.content.Context;
import android.widget.Toast;
import com.example.foodorder.dao.UserDao;  // ← 添加这一行
import com.example.foodorder.database.AppDatabase;
import com.example.foodorder.model.MemberLevel;
import com.example.foodorder.model.User;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MemberManager {

    private static ExecutorService executor = Executors.newSingleThreadExecutor();

    /**
     * 检查并更新用户等级
     */
    public static void checkAndUpdateLevel(Context context, long userId, LevelUpCallback callback) {
        executor.execute(() -> {
            UserDao userDao = AppDatabase.getInstance(context).userDao();
            User user = userDao.getUserById(userId);

            if (user == null) {
                return;
            }

            int points = user.getPoints();
            String currentLevel = user.getLevel();
            String newLevel = MemberLevel.getLevelByPoints(points);

            // 如果等级发生变化
            if (!currentLevel.equals(newLevel)) {
                // 更新等级
                userDao.updateLevel(userId, newLevel);

                // 记录晋升历史
                String history = user.getLevelHistory();
                String time = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA).format(new Date());
                String record = time + " 晋升为 " + newLevel + "\n";
                if (history == null) {
                    history = record;
                } else {
                    history = record + history;
                }

                // 更新用户信息
                user.setLevel(newLevel);
                user.setLevelHistory(history);
                userDao.updateUser(user);

                // 回调通知晋升
                if (callback != null) {
                    callback.onLevelUp(currentLevel, newLevel, points);
                }
            } else {
                if (callback != null) {
                    callback.onLevelUnchanged(currentLevel);
                }
            }
        });
    }

    /**
     * 获取用户等级进度
     */
    public static LevelProgress getLevelProgress(int points) {
        String currentLevel = MemberLevel.getLevelByPoints(points);
        int nextLevelPoints = MemberLevel.getNextLevelPoints(points);
        String nextLevelName = MemberLevel.getNextLevelName(points);

        int progress;
        if (points >= MemberLevel.POINTS_BLACK) {
            progress = 100;
        } else {
            int currentLevelPoints = 0;
            if (points >= MemberLevel.POINTS_GOLD) {
                currentLevelPoints = MemberLevel.POINTS_GOLD;
            } else if (points >= MemberLevel.POINTS_SILVER) {
                currentLevelPoints = MemberLevel.POINTS_SILVER;
            } else {
                currentLevelPoints = 0;
            }
            int range = nextLevelPoints - currentLevelPoints;
            if (range <= 0) range = 1;
            progress = (int) (((points - currentLevelPoints) / (double) range) * 100);
            if (progress > 100) progress = 100;
        }

        return new LevelProgress(currentLevel, nextLevelName, nextLevelPoints, progress);
    }

    public interface LevelUpCallback {
        void onLevelUp(String oldLevel, String newLevel, int points);
        void onLevelUnchanged(String currentLevel);
    }

    public static class LevelProgress {
        public String currentLevel;
        public String nextLevel;
        public int nextLevelPoints;
        public int progress;

        public LevelProgress(String currentLevel, String nextLevel, int nextLevelPoints, int progress) {
            this.currentLevel = currentLevel;
            this.nextLevel = nextLevel;
            this.nextLevelPoints = nextLevelPoints;
            this.progress = progress;
        }
    }
}