package com.example.foodorder.utils;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class AiService {

    private static final String TAG = "AiService";
    private static AiService instance;
    private OkHttpClient client;
    private Gson gson;

    // ====== 模式切换：false=真实API，true=模拟回复 ======
    private boolean useMockMode = false;  // 改为 false 使用真实API

    private AiService() {
        client = new OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .build();
        gson = new Gson();
    }

    public static synchronized AiService getInstance() {
        if (instance == null) {
            instance = new AiService();
        }
        return instance;
    }

    public void chat(String userMessage, AiCallback callback) {
        // ====== 模拟模式 ======
        if (useMockMode) {
            Log.d(TAG, "使用模拟回复模式");
            mockResponse(userMessage, callback);
            return;
        }

        // ====== 真实API调用（硅基流动） ======
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("model", AiConfig.MODEL);

        JsonArray messages = new JsonArray();

        JsonObject systemMsg = new JsonObject();
        systemMsg.addProperty("role", "system");
        systemMsg.addProperty("content", AiConfig.SYSTEM_PROMPT);
        messages.add(systemMsg);

        JsonObject userMsg = new JsonObject();
        userMsg.addProperty("role", "user");
        userMsg.addProperty("content", userMessage);
        messages.add(userMsg);

        requestBody.add("messages", messages);
        requestBody.addProperty("temperature", 0.7);
        requestBody.addProperty("max_tokens", 500);

        String jsonBody = gson.toJson(requestBody);

        Log.d(TAG, "请求: " + jsonBody);

        Request request = new Request.Builder()
                .url(AiConfig.API_URL)
                .addHeader("Authorization", "Bearer " + AiConfig.API_KEY)
                .addHeader("Content-Type", "application/json")
                .post(RequestBody.create(jsonBody, MediaType.parse("application/json")))
                .build();

        new Thread(() -> {
            try {
                Response response = client.newCall(request).execute();
                if (response.isSuccessful() && response.body() != null) {
                    String result = response.body().string();
                    Log.d(TAG, "AI响应: " + result);
                    parseResponse(result, callback);
                } else {
                    String errorBody = response.body() != null ? response.body().string() : "";
                    Log.e(TAG, "请求失败: " + response.code() + " - " + errorBody);
                    // API失败时自动降级到模拟回复
                    mockResponse(userMessage, callback);
                }
                response.close();
            } catch (IOException e) {
                e.printStackTrace();
                Log.e(TAG, "请求异常: " + e.getMessage());
                mockResponse(userMessage, callback);
            }
        }).start();
    }

    private void parseResponse(String json, AiCallback callback) {
        try {
            JsonObject response = gson.fromJson(json, JsonObject.class);
            JsonArray choices = response.getAsJsonArray("choices");
            if (choices != null && choices.size() > 0) {
                JsonObject choice = choices.get(0).getAsJsonObject();
                JsonObject message = choice.getAsJsonObject("message");
                String content = message.get("content").getAsString();
                callback.onSuccess(content);
            } else {
                callback.onError("AI返回格式错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "解析失败: " + e.getMessage());
            callback.onError("解析AI响应失败");
        }
    }

    // ====== 模拟回复 ======
    private void mockResponse(String userMessage, AiCallback callback) {
        String reply;
        String msg = userMessage.toLowerCase();

        if (msg.contains("推荐") || msg.contains("吃什么") || msg.contains("好吃的")) {
            reply = "🍜 **为您推荐今日热门菜品：**\n\n" +
                    "1️⃣ **招牌牛肉面** ¥38\n" +
                    "   ✅ 今日推荐，汤浓肉烂\n\n" +
                    "2️⃣ **宫保鸡丁饭** ¥32\n" +
                    "   ✅ 经典川菜，麻辣鲜香\n\n" +
                    "3️⃣ **铁板鱿鱼须** ¥42\n" +
                    "   ✅ 铁板现烤，Q弹爽口\n\n" +
                    "4️⃣ **清蒸鲈鱼** ¥58\n" +
                    "   ✅ 特价菜品，鲜活鲈鱼\n\n" +
                    "💡 您也可以告诉我您的口味偏好！";
        } else if (msg.contains("辣") || msg.contains("麻辣")) {
            reply = "🌶️ **辣味菜品推荐：**\n\n" +
                    "1. **宫保鸡丁饭** ¥32（麻辣）\n" +
                    "2. **麻婆豆腐** ¥28（麻辣）\n" +
                    "3. **回锅肉** ¥36（微辣）\n\n" +
                    "💡 详情页可选择辣度！";
        } else if (msg.contains("清淡") || msg.contains("不辣")) {
            reply = "🥗 **清淡口味菜品推荐：**\n\n" +
                    "1. **清蒸鲈鱼** ¥58\n" +
                    "2. **蔬菜沙拉** ¥18\n" +
                    "3. **番茄蛋花汤** ¥12\n\n" +
                    "💡 适合不吃辣的朋友！";
        } else if (msg.contains("优惠") || msg.contains("打折") || msg.contains("券")) {
            reply = "🎫 **当前优惠：**\n\n" +
                    "1. 🎉 满100减20\n" +
                    "2. 🎉 满50减10\n" +
                    "3. 🎉 新用户立减15元\n" +
                    "4. 🎉 生日特惠 满80减25\n\n" +
                    "💡 结算时可选择使用！";
        } else if (msg.contains("2人") || msg.contains("聚餐") || msg.contains("人数")) {
            reply = "👥 **2人约会推荐：**\n\n" +
                    "清蒸鲈鱼 ¥58 + 蔬菜沙拉 ¥18 + 鲜榨橙汁 x2 ¥30\n" +
                    "💰 合计：¥106\n\n" +
                    "👥 **3-4人聚餐推荐：**\n\n" +
                    "招牌牛肉面 x2 ¥76 + 宫保鸡丁饭 ¥32 + 蔬菜沙拉 ¥18 + 番茄蛋花汤 ¥12\n" +
                    "💰 合计：¥138";
        } else {
            reply = "🤖 **您好！我是智慧订餐AI助手**\n\n" +
                    "我可以帮您：\n" +
                    "• 🍜 推荐菜品（输入「推荐」）\n" +
                    "• 🌶️ 找辣味/清淡菜品（输入「辣」或「清淡」）\n" +
                    "• 💰 查询价格（输入「价格」）\n" +
                    "• 🎫 查看优惠（输入「优惠」）\n" +
                    "• 👥 聚餐推荐（输入「聚餐」）\n\n" +
                    "💡 您也可以直接描述您的需求！";
        }

        callback.onSuccess(reply);
    }

    public interface AiCallback {
        void onSuccess(String response);
        void onError(String error);
    }
}