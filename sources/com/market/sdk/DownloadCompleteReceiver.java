package com.market.sdk;

import E2.x;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import q7.C3186b;
import q7.c;
import v7.C3495a;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadCompleteReceiver extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        C3186b c3186b;
        if (!TextUtils.isEmpty(C3495a.a()) && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            x.e("MarketSDKDownloadReceiver", "on sdk download complete : id = " + longExtra);
            if (longExtra == -1) {
                return;
            }
            synchronized (C3186b.class) {
                try {
                    if (C3186b.f27627f == null) {
                        C3186b.f27627f = new C3186b(context);
                    }
                    c3186b = C3186b.f27627f;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (longExtra < 0) {
                c3186b.getClass();
                return;
            }
            long j10 = c3186b.f27630c;
            if (j10 != longExtra) {
                return;
            }
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(j10);
            C3186b.a aVarA = null;
            try {
                Cursor cursorQuery = C3186b.f27628g.query(query);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            aVarA = C3186b.a.a(cursorQuery);
                        } else if (cursorQuery != null) {
                        }
                    } finally {
                        cursorQuery.close();
                    }
                }
            } catch (Exception e) {
                x.f("MarketUpdateDownload", "Query download from DownloadManager failed - " + e.toString());
            }
            if (aVarA == null || aVarA.f27631a == 16 || TextUtils.isEmpty(aVarA.b)) {
                return;
            }
            String str = aVarA.b;
            boolean zIsEmpty = true ^ TextUtils.isEmpty(c3186b.f27629a.f27660i);
            C3186b.HandlerC0386b handlerC0386b = c3186b.d;
            handlerC0386b.getClass();
            handlerC0386b.post(new c(handlerC0386b, str, zIsEmpty));
        }
    }
}
