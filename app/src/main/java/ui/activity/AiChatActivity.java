package com.example.foodorder.ui.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityAiChatBinding;
import com.example.foodorder.utils.AiService;
import java.util.ArrayList;
import java.util.List;

public class AiChatActivity extends AppCompatActivity {

    private ActivityAiChatBinding binding;
    private ChatAdapter adapter;
    private List<ChatMessage> messages = new ArrayList<>();
    private Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAiChatBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 初始化聊天列表
        adapter = new ChatAdapter();
        binding.rvChat.setLayoutManager(new LinearLayoutManager(this));
        binding.rvChat.setAdapter(adapter);

        // 添加欢迎消息
        addMessage(new ChatMessage(
                "🤖 您好！我是智慧订餐AI助手\n\n" +
                        "我可以帮您推荐菜品、查询价格、推荐套餐\n\n" +
                        "💡 试试输入「推荐」或「我想吃点辣的」",
                true
        ));

        // 快捷按钮
        setupQuickButtons();

        // 发送按钮
        binding.btnSend.setOnClickListener(v -> sendMessage());

        // 输入框回车发送
        binding.etInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEND) {
                sendMessage();
                return true;
            }
            return false;
        });
    }

    private void setupQuickButtons() {
        binding.btnRecommend.setOnClickListener(v -> {
            binding.etInput.setText("推荐几个好吃的菜");
            sendMessage();
        });

        binding.btnSpicy.setOnClickListener(v -> {
            binding.etInput.setText("我想吃点辣的");
            sendMessage();
        });

        binding.btnCoupon.setOnClickListener(v -> {
            binding.etInput.setText("有什么优惠活动");
            sendMessage();
        });

        binding.btnMeal.setOnClickListener(v -> {
            binding.etInput.setText("2个人聚餐推荐什么");
            sendMessage();
        });
    }

    private void sendMessage() {
        String text = binding.etInput.getText().toString().trim();
        if (TextUtils.isEmpty(text)) {
            Toast.makeText(this, "请输入您的问题", Toast.LENGTH_SHORT).show();
            return;
        }

        // 添加用户消息
        addMessage(new ChatMessage(text, false));
        binding.etInput.setText("");

        // 显示加载状态
        addMessage(new ChatMessage("思考中...", true, true));

        // 调用AI
        AiService.getInstance().chat(text, new AiService.AiCallback() {
            @Override
            public void onSuccess(String response) {
                mainHandler.post(() -> {
                    removeLoadingMessage();
                    addMessage(new ChatMessage(response, true));
                });
            }

            @Override
            public void onError(String error) {
                mainHandler.post(() -> {
                    removeLoadingMessage();
                    addMessage(new ChatMessage("😅 " + error + "\n\n请稍后重试", true));
                });
            }
        });
    }

    private void addMessage(ChatMessage message) {
        messages.add(message);
        adapter.notifyItemInserted(messages.size() - 1);
        binding.rvChat.scrollToPosition(messages.size() - 1);
    }

    private void removeLoadingMessage() {
        for (int i = messages.size() - 1; i >= 0; i--) {
            if (messages.get(i).isLoading()) {
                messages.remove(i);
                adapter.notifyItemRemoved(i);
                break;
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // ====== 消息实体 ======
    static class ChatMessage {
        String content;
        boolean isAi;
        boolean isLoading;

        ChatMessage(String content, boolean isAi) {
            this.content = content;
            this.isAi = isAi;
            this.isLoading = false;
        }

        ChatMessage(String content, boolean isAi, boolean isLoading) {
            this.content = content;
            this.isAi = isAi;
            this.isLoading = isLoading;
        }

        public boolean isLoading() { return isLoading; }
    }

    // ====== 适配器 ======
    class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {

        @Override
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_chat, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            ChatMessage msg = messages.get(position);
            if (msg.isAi) {
                holder.llAi.setVisibility(View.VISIBLE);
                holder.llUser.setVisibility(View.GONE);
                if (msg.isLoading()) {
                    holder.tvAiContent.setText("🤔 思考中...");
                } else {
                    holder.tvAiContent.setText(msg.content);
                }
            } else {
                holder.llAi.setVisibility(View.GONE);
                holder.llUser.setVisibility(View.VISIBLE);
                holder.tvUserContent.setText(msg.content);
            }
        }

        @Override
        public int getItemCount() {
            return messages.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            LinearLayout llAi, llUser;
            TextView tvAiContent, tvUserContent;

            ViewHolder(View itemView) {
                super(itemView);
                llAi = itemView.findViewById(R.id.llAiMessage);
                llUser = itemView.findViewById(R.id.llUserMessage);
                tvAiContent = itemView.findViewById(R.id.tvAiContent);
                tvUserContent = itemView.findViewById(R.id.tvUserContent);
            }
        }
    }
}