package com.xiaomi.onetrack.api;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
class b implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f19867a;
    final /* synthetic */ a b;

    public b(a aVar, Intent intent) {
        this.b = aVar;
        this.f19867a = intent;
    }

    /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ce A[PHI: r8 r9
      0x00ce: PHI (r8v4 java.lang.String) = (r8v2 java.lang.String), (r8v10 java.lang.String) binds: [B:29:0x00e5, B:19:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r9v5 android.database.Cursor) = (r9v4 android.database.Cursor), (r9v8 android.database.Cursor) binds: [B:29:0x00e5, B:19:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String call() throws Exception {
        Cursor cursorQuery;
        String string = "";
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        } catch (Exception e) {
            e = e;
        }
        if (!a.f()) {
            return "";
        }
        String stringExtra = this.f19867a.getStringExtra("package");
        String stringExtra2 = this.f19867a.getStringExtra("installer");
        String stringExtra3 = this.f19867a.getStringExtra("miuiActiveId");
        long longExtra = this.f19867a.getLongExtra("miuiActiveTime", -1L);
        long longExtra2 = this.f19867a.getLongExtra("activeTime", -1L);
        int intExtra = this.f19867a.getIntExtra("userId", -1);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        try {
            Uri.Builder builderBuildUpon = Uri.parse("content://com.miui.analytics.OneTrackProvider/traceId").buildUpon();
            builderBuildUpon.appendQueryParameter("pkg", a.f19724j);
            builderBuildUpon.appendQueryParameter("sign", com.xiaomi.onetrack.d.a.a("traceId" + a.f19724j + strValueOf));
            builderBuildUpon.appendQueryParameter("package", stringExtra);
            builderBuildUpon.appendQueryParameter("installer", stringExtra2);
            builderBuildUpon.appendQueryParameter("miuiActiveId", stringExtra3);
            builderBuildUpon.appendQueryParameter("miuiActiveTime", String.valueOf(longExtra));
            builderBuildUpon.appendQueryParameter("activeTime", String.valueOf(longExtra2));
            builderBuildUpon.appendQueryParameter("userId", String.valueOf(intExtra));
            builderBuildUpon.appendQueryParameter("queryTime", strValueOf);
            cursorQuery = this.b.f19734i.getContentResolver().query(builderBuildUpon.build(), null, null, null, null);
            string = "";
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        try {
                            string = cursorQuery.getString(0);
                        } catch (Exception e2) {
                            e = e2;
                            com.xiaomi.onetrack.util.r.b("AppActiveBroadcastManager", "exception while getTraceId", e);
                            if (cursorQuery != null) {
                            }
                            return string;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        } catch (Exception e4) {
            e = e4;
            string = "";
            cursorQuery = null;
            com.xiaomi.onetrack.util.r.b("AppActiveBroadcastManager", "exception while getTraceId", e);
            if (cursorQuery != null) {
            }
            return string;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }
}
