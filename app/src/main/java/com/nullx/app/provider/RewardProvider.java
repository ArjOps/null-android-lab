package com.nullx.app.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

public class RewardProvider extends ContentProvider {
    public static final String AUTHORITY = "com.nullx.app.provider";
    public static final String DEBUG_TOKEN = "dbg_9x2b8v";

    @Override public boolean onCreate() { return true; }

    @Override public Cursor query(Uri uri, String[] p, String sel, String[] args, String order) {
        String token = uri.getQueryParameter("token");
        if (!DEBUG_TOKEN.equals(token)) throw new SecurityException("unauthorized");
        SQLiteDatabase db = new PulseDbHelper(getContext()).getReadableDatabase();
        String sql = "SELECT * FROM vault";
        if (sel != null && sel.length() > 0) sql += " WHERE " + sel;
        return db.rawQuery(sql, null);
    }

    @Override public String getType(Uri uri) { return "vnd.android.cursor.dir/vnd.nullx.vault"; }
    @Override public Uri insert(Uri uri, ContentValues v) { return null; }
    @Override public int delete(Uri uri, String s, String[] a) { return 0; }
    @Override public int update(Uri uri, ContentValues v, String s, String[] a) { return 0; }
}
