package com.nullx.app;

import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;
import com.nullx.app.crypto.PulseCrypto;
import com.nullx.app.provider.PulseDbHelper;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        PulseCrypto.seedPrefs(this);
        PulseDbHelper h = new PulseDbHelper(this);
        SQLiteDatabase db = h.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM vault", null);
        c.moveToFirst();
        int n = c.getInt(0);
        c.close();
        
        if (n == 0) {
            try {
                String secretFlag = NativeBridge.getNativeFlag();
                String ct = PulseCrypto.encrypt(this, secretFlag);
                db.execSQL("INSERT INTO vault(ciphertext) VALUES(?)", new Object[]{ct});
            } catch (Exception e) { e.printStackTrace(); }
        }
        TextView tv = new TextView(this);
        tv.setText("null\n\n13 vulnerabilities. 5 chain to the flag.\nOpen DiagnosticsActivity first.");
        setContentView(tv);
    }
}
