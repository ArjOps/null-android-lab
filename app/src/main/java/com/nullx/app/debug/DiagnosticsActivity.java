package com.nullx.app.debug;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import com.nullx.app.provider.RewardProvider;

public class DiagnosticsActivity extends Activity {
    public static final String TAG = "NullDebug";
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        String entry = "content://" + RewardProvider.AUTHORITY + "/rewards?debug=1&token=" + RewardProvider.DEBUG_TOKEN;
        Log.d(TAG, "provider=" + entry);
        TextView tv = new TextView(this);
        tv.setText("Diagnostics\n\nProvider:\n" + entry);
        setContentView(tv);
    }
}
