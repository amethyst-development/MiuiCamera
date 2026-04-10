package com.xiaomi.onetrack.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class g extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19989a = "one_track_cloud";
    public static final String b = "events_cloud";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19990c = "_id";
    public static final String d = "app_id";
    public static final String e = "cloud_data";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f19991f = "data_hash";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19992g = "timestamp";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f19993h = "CREATE TABLE events_cloud (_id  INTEGER PRIMARY KEY AUTOINCREMENT,app_id TEXT,cloud_data TEXT,timestamp INTEGER,data_hash TEXT)";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19994i = "ConfigDatabaseHelper";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f19995j = 1;

    public g(Context context) {
        super(context, f19989a, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f19993h);
        Log.d(f19994i, "onCreate: ");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
