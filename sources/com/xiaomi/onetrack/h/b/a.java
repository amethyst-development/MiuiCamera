package com.xiaomi.onetrack.h.b;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes6.dex */
public class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20276a = "app_stats";
    public static final String b = "event_stats";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f20277c = "_id";
    public static final String d = "app_id";
    public static final String e = "date";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f20278f = "stage";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f20279g = "reason";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f20280h = "count";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f20281i = "event";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20282j = "OTMonitorDBHelper";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20283k = "universal_ot_monitor_db";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f20284l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20285m = "CREATE TABLE app_stats (_id INTEGER PRIMARY KEY AUTOINCREMENT,app_id TEXT,date INTEGER,stage TEXT,reason TEXT,count INTEGER)";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f20286n = "CREATE TABLE event_stats (_id INTEGER PRIMARY KEY AUTOINCREMENT,app_id TEXT,date INTEGER,event TEXT,count INTEGER)";

    public a(Context context) {
        super(context, f20283k, (SQLiteDatabase.CursorFactory) null, 1);
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f20285m);
        sQLiteDatabase.execSQL(f20286n);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
