package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityAddressBinding;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AddressActivity extends AppCompatActivity {

    private ActivityAddressBinding binding;
    private AddressAdapter adapter;
    private List<AddressItem> addressList = new ArrayList<>();

    // 请求码
    private static final int REQUEST_ADD_ADDRESS = 1001;
    private static final int REQUEST_EDIT_ADDRESS = 1002;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddressBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 加载模拟数据
        loadSampleData();

        adapter = new AddressAdapter();
        binding.rvAddress.setLayoutManager(new LinearLayoutManager(this));
        binding.rvAddress.setAdapter(adapter);
        adapter.updateData(addressList);

        // 添加地址
        binding.btnAddAddress.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddEditAddressActivity.class);
            intent.putExtra("mode", "add");
            startActivityForResult(intent, REQUEST_ADD_ADDRESS);
        });
    }

    private void loadSampleData() {
        addressList.clear();
        addressList.add(new AddressItem(1, "家", "张三", "13800138000", "北京市朝阳区望京SOHO T1 1001室", true));
        addressList.add(new AddressItem(2, "公司", "张三", "13800138000", "北京市海淀区中关村软件园A座 201室", false));
        addressList.add(new AddressItem(3, "父母家", "李四", "13900139000", "北京市东城区东直门大街 88号", false));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            AddressItem address = (AddressItem) data.getSerializableExtra("address");
            if (address != null) {
                if (requestCode == REQUEST_ADD_ADDRESS) {
                    // 添加
                    address.setId(addressList.size() + 1);
                    addressList.add(address);
                    Toast.makeText(this, "地址添加成功", Toast.LENGTH_SHORT).show();
                } else if (requestCode == REQUEST_EDIT_ADDRESS) {
                    // 编辑
                    int position = data.getIntExtra("position", -1);
                    if (position >= 0 && position < addressList.size()) {
                        addressList.set(position, address);
                        Toast.makeText(this, "地址修改成功", Toast.LENGTH_SHORT).show();
                    }
                }
                adapter.updateData(addressList);
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    // ========== AddressItem 实体类 ==========
    public static class AddressItem implements Serializable {
        private int id;
        private String tag;
        private String name;
        private String phone;
        private String address;
        private boolean isDefault;

        public AddressItem() {}

        public AddressItem(int id, String tag, String name, String phone, String address, boolean isDefault) {
            this.id = id;
            this.tag = tag;
            this.name = name;
            this.phone = phone;
            this.address = address;
            this.isDefault = isDefault;
        }

        // Getter 和 Setter
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getTag() { return tag; }
        public void setTag(String tag) { this.tag = tag; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }

        public boolean isDefault() { return isDefault; }
        public void setDefault(boolean isDefault) { this.isDefault = isDefault; }
    }

    // ========== Adapter ==========
    class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.AddressViewHolder> {
        private List<AddressItem> items = new ArrayList<>();

        public void updateData(List<AddressItem> items) {
            this.items = items;
            notifyDataSetChanged();
        }

        @Override
        public AddressViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_address, parent, false);
            return new AddressViewHolder(view);
        }

        @Override
        public void onBindViewHolder(AddressViewHolder holder, int position) {
            AddressItem item = items.get(position);
            holder.position = position;
            holder.tvTag.setText(item.getTag());
            holder.tvName.setText(item.getName() + "  " + item.getPhone());
            holder.tvAddress.setText(item.getAddress());
            holder.tvDefault.setVisibility(item.isDefault() ? View.VISIBLE : View.GONE);

            // 编辑
            holder.btnEdit.setOnClickListener(v -> {
                Intent intent = new Intent(AddressActivity.this, AddEditAddressActivity.class);
                intent.putExtra("mode", "edit");
                intent.putExtra("address", item);
                intent.putExtra("position", position);
                startActivityForResult(intent, REQUEST_EDIT_ADDRESS);
            });

            // 删除
            holder.btnDelete.setOnClickListener(v -> {
                items.remove(position);
                notifyDataSetChanged();
                Toast.makeText(AddressActivity.this, "已删除", Toast.LENGTH_SHORT).show();
            });

            // 点击设为默认
            holder.itemView.setOnClickListener(v -> {
                for (AddressItem addr : items) {
                    addr.setDefault(false);
                }
                item.setDefault(true);
                notifyDataSetChanged();
                Toast.makeText(AddressActivity.this, "已设为默认地址", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() { return items.size(); }

        class AddressViewHolder extends RecyclerView.ViewHolder {
            int position;
            TextView tvTag, tvName, tvAddress, tvDefault;
            Button btnEdit, btnDelete;

            AddressViewHolder(View itemView) {
                super(itemView);
                tvTag = itemView.findViewById(R.id.tvTag);
                tvName = itemView.findViewById(R.id.tvName);
                tvAddress = itemView.findViewById(R.id.tvAddress);
                tvDefault = itemView.findViewById(R.id.tvDefault);
                btnEdit = itemView.findViewById(R.id.btnEdit);
                btnDelete = itemView.findViewById(R.id.btnDelete);
            }
        }
    }
}