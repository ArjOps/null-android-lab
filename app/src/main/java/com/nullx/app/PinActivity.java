package com.nullx.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class PinActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView tv = new TextView(this);
        tv.setText("Enter PIN (weak, no rate limit)");
        setContentView(tv);
    }
}
