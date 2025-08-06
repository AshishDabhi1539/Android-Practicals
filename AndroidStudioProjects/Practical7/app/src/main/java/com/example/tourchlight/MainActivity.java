package com.example.tourchlight;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Boolean isTorchOn;
    ToggleButton toggleButton;
    private CameraManager objCameraManager;
    private String mCameraId;

    FirstCustomBroadcastReceiver receiver1 = new FirstCustomBroadcastReceiver();
    FirstCustomBroadcastReceiver receiver2 = new FirstCustomBroadcastReceiver();
    public String CUSTOM_BROADCAST_ACTION = "FLASH_LIGHT_ON";
    public String CUSTOM_BROADCAST_ACTION2 = "FLASH_LIGHT_OFF";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        toggleButton = findViewById(R.id.toggleB);
        isTorchOn = false;

        objCameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
        try {
            mCameraId = objCameraManager.getCameraIdList()[0];
        } catch (CameraAccessException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();

        MainActivity.this.registerReceiver(receiver1,new IntentFilter(CUSTOM_BROADCAST_ACTION));
        MainActivity.this.registerReceiver(receiver2,new IntentFilter(CUSTOM_BROADCAST_ACTION2));

        toggleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (toggleButton.isChecked()) {
                    toggleButton.setText("FLASH LIGHT OFF");
                    toggleButton.setBackgroundColor(getResources().getColor(R.color.red));

                    turnOnLight();
                    isTorchOn = false;

                    Intent intent = new Intent();
                    //CUSTOM_BROADCAST_ACTION = "FLASH_LIGHT_ON";
                    intent.setAction(CUSTOM_BROADCAST_ACTION);
                    sendBroadcast(intent);

                } else {
                    toggleButton.setText("FLASH LIGHT ON");
                    toggleButton.setBackgroundColor(getResources().getColor(R.color.green));

                    turnOffLight();
                    isTorchOn = true;

                    Intent intent2 = new Intent();
                    //CUSTOM_BROADCAST_ACTION = "FLASH_LIGHT_OFF";
                    intent2.setAction(CUSTOM_BROADCAST_ACTION2);
                    sendBroadcast(intent2);
                    Log.d("MainActivityLog","FLASH_LIGHT_OFF");
                }
            }
        });
    }

    public void turnOnLight() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                objCameraManager.setTorchMode(mCameraId, true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void turnOffLight() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                objCameraManager.setTorchMode(mCameraId, false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}