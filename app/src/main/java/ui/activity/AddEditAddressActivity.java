package com.example.foodorder.ui.activity;

import android.content.Intent;  // ← 添加这一行
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityAddEditAddressBinding;
import com.example.foodorder.ui.activity.AddressActivity.AddressItem;

public class AddEditAddressActivity extends AppCompatActivity {

    private ActivityAddEditAddressBinding binding;
    private AddressItem addressItem;
    private boolean isEditMode = false;
    private int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddEditAddressBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // 获取传入数据
        String mode = getIntent().getStringExtra("mode");
        isEditMode = "edit".equals(mode);

        if (isEditMode) {
            binding.toolbar.setTitle("编辑地址");
            binding.btnSubmit.setText("保存修改");
            addressItem = (AddressItem) getIntent().getSerializableExtra("address");
            position = getIntent().getIntExtra("position", -1);
            if (addressItem != null) {
                fillData(addressItem);
            }
        } else {
            binding.toolbar.setTitle("添加地址");
            binding.btnSubmit.setText("添加地址");
            addressItem = new AddressItem();
        }

        // 提交按钮
        binding.btnSubmit.setOnClickListener(v -> submitAddress());

        // 取消按钮
        binding.btnCancel.setOnClickListener(v -> finish());
    }

    private void fillData(AddressItem item) {
        binding.etTag.setText(item.getTag());
        binding.etName.setText(item.getName());
        binding.etPhone.setText(item.getPhone());
        binding.etAddress.setText(item.getAddress());

        if (item.isDefault()) {
            binding.rbDefault.setChecked(true);
        } else {
            binding.rbNotDefault.setChecked(true);
        }
    }

    private void submitAddress() {
        String tag = binding.etTag.getText().toString().trim();
        String name = binding.etName.getText().toString().trim();
        String phone = binding.etPhone.getText().toString().trim();
        String address = binding.etAddress.getText().toString().trim();
        boolean isDefault = binding.rbDefault.isChecked();

        // 验证输入
        if (tag.isEmpty()) {
            Toast.makeText(this, "请输入标签（如：家、公司）", Toast.LENGTH_SHORT).show();
            return;
        }
        if (name.isEmpty()) {
            Toast.makeText(this, "请输入收货人姓名", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phone.isEmpty()) {
            Toast.makeText(this, "请输入手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phone.length() != 11) {
            Toast.makeText(this, "请输入正确的11位手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (address.isEmpty()) {
            Toast.makeText(this, "请输入详细地址", Toast.LENGTH_SHORT).show();
            return;
        }

        // 构建 AddressItem
        addressItem.setTag(tag);
        addressItem.setName(name);
        addressItem.setPhone(phone);
        addressItem.setAddress(address);
        addressItem.setDefault(isDefault);

        // 返回结果
        Intent resultIntent = new Intent();  // ← 现在可以使用 Intent 了
        resultIntent.putExtra("address", addressItem);
        resultIntent.putExtra("position", position);
        setResult(RESULT_OK, resultIntent);
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}