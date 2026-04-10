package com.xiaomi.onetrack.util;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20511a = "q";
    private static final String b = "content://com.miui.analytics.OneTrackProvider/insId";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20512c = "insId";
    private static final String d = "pkg";
    private static final String e = "sign";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile q f20513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f20514g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f20515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20518k = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f20516h = com.xiaomi.onetrack.f.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f20517i = com.xiaomi.onetrack.f.a.b();

    private q() {
        f20515j = com.xiaomi.onetrack.f.a.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static q a() {
        if (f20513f == null) {
            synchronized (q.class) {
                try {
                    if (f20513f == null) {
                        f20513f = new q();
                    }
                } finally {
                }
            }
        }
        return f20513f;
    }

    private String c() {
        String string = null;
        try {
            Uri.Builder builderBuildUpon = Uri.parse(b).buildUpon();
            builderBuildUpon.appendQueryParameter(d, f20515j);
            builderBuildUpon.appendQueryParameter(e, com.xiaomi.onetrack.d.a.a(f20512c + f20515j));
            Cursor cursorQuery = this.f20517i.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(0);
                }
                cursorQuery.close();
            }
        } catch (Exception e2) {
            r.a(f20511a, "getRemoteCacheInstanceId e", e2);
        }
        return string;
    }

    private String d() {
        String strA = ac.a(this.f20516h);
        if (TextUtils.isEmpty(strA)) {
            return ac.j();
        }
        ac.e(strA);
        return strA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String b() {
        String strD;
        if (!TextUtils.isEmpty(f20514g)) {
            return f20514g;
        }
        if (this.f20518k) {
            strD = c();
            String strD2 = d();
            if (TextUtils.isEmpty(strD) && !TextUtils.isEmpty(strD2)) {
                b(strD2);
                strD = strD2;
            } else if (!TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                ac.e(strD);
            }
        } else {
            strD = d();
        }
        if (TextUtils.isEmpty(strD)) {
            String string = UUID.randomUUID().toString();
            f20514g = string;
            if (this.f20518k) {
                b(string);
            }
            ac.e(f20514g);
        } else {
            f20514g = strD;
        }
        return f20514g;
    }

    public void a(Boolean bool) {
        this.f20518k = bool.booleanValue();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f20514g = str;
        if (this.f20518k) {
            b(str);
        }
        ac.e(f20514g);
    }

    private void b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri uri = Uri.parse(b);
            ContentValues contentValues = new ContentValues();
            contentValues.put(f20515j, str);
            this.f20517i.getContentResolver().insert(uri, contentValues);
        } catch (Exception e2) {
            ac.e(str);
            r.a(f20511a, "setRemoteCacheInstanceId e", e2);
        }
    }
}
