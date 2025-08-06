package com.example.tourchlight;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

public class FirstCustomBroadcastReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String action = intent.getAction();
        Log.d("CustomBroadcastReceiver" , action);
        if(action.equals("FLASH_LIGHT_ON")){
            Log.i("CustomBroadcastReceiver" , action);
            Toast.makeText(context.getApplicationContext(), "FLASH ON",Toast.LENGTH_SHORT).show();
        }
        else {
            Log.i("CustomBroadcastReceiver" , action);
            Toast.makeText(context.getApplicationContext(), "FLASH OFF",Toast.LENGTH_SHORT).show();
        }

    }

}
