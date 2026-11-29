package com.nullx.app.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class PinResetReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        c.getSharedPreferences("null_prefs", Context.MODE_PRIVATE)
         .edit().putString("pin", "0000").apply();
        Toast.makeText(c, "PIN reset", Toast.LENGTH_SHORT).show();
    }
}
