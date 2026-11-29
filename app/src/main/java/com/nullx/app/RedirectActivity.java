package com.nullx.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

public class RedirectActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        String next = getIntent().getStringExtra("next");
        if (next != null) startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(next)));
        finish();
    }
}
