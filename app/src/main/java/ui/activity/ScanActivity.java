package com.example.foodorder.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodorder.R;
import com.example.foodorder.databinding.ActivityScanBinding;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class ScanActivity extends AppCompatActivity {

    private ActivityScanBinding binding;

    private final ActivityResultLauncher<ScanOptions> scanLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    String qrData = result.getContents();

                    if (qrData.startsWith("table:")) {
                        String tableNumber = qrData.substring("table:".length());
                        Intent intent = new Intent(this, MainActivity.class);
                        intent.putExtra("table_number", tableNumber);
                        intent.putExtra("navigate_to", "menu");
                        startActivity(intent);
                        Toast.makeText(this, "桌号：" + tableNumber + "，请点餐", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(this, "扫描成功：" + qrData, Toast.LENGTH_LONG).show();
                    }
                    finish();
                } else {
                    Toast.makeText(this, "已取消扫描", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScanBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> finish());
        startScan();
    }

    private void startScan() {
        ScanOptions options = new ScanOptions()
                .setDesiredBarcodeFormats(ScanOptions.QR_CODE)
                .setPrompt("将二维码放入框内进行扫描")
                .setCameraId(0)
                .setBeepEnabled(true)
                .setBarcodeImageEnabled(true)
                .setOrientationLocked(false);
        scanLauncher.launch(options);
    }
}