package com.nullx.app.provider;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class PulseDbHelper extends SQLiteOpenHelper {
    public static final String DB = "null.db";
    public PulseDbHelper(Context c) { super(c, DB, null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE vault(id INTEGER PRIMARY KEY, ciphertext TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {}
}
