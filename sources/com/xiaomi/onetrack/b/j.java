package com.xiaomi.onetrack.b;

import android.database.Cursor;
import android.text.TextUtils;
import com.xiaomi.onetrack.util.r;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class j implements Callable<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f20001a;
    final /* synthetic */ h b;

    public j(h hVar, String str) {
        this.b = hVar;
        this.f20001a = str;
    }

    /* JADX DEBUG: Method merged with bridge method: call()Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k call() throws Exception {
        Throwable th2;
        Cursor cursorQuery;
        try {
            cursorQuery = this.b.f19998c.getWritableDatabase().query(g.b, null, "app_id=?", new String[]{this.f20001a}, null, null, null);
            try {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("app_id");
                    int columnIndex2 = cursorQuery.getColumnIndex(g.e);
                    int columnIndex3 = cursorQuery.getColumnIndex(g.f19991f);
                    int columnIndex4 = cursorQuery.getColumnIndex("timestamp");
                    if (cursorQuery.moveToNext()) {
                        k kVar = new k();
                        kVar.f20002a = cursorQuery.getString(columnIndex);
                        String string = cursorQuery.getString(columnIndex2);
                        if (!TextUtils.isEmpty(string)) {
                            kVar.e = new JSONObject(string);
                        }
                        kVar.b = h.b(kVar.e);
                        kVar.d = cursorQuery.getString(columnIndex3);
                        kVar.f20003c = cursorQuery.getLong(columnIndex4);
                        try {
                            cursorQuery.close();
                        } catch (Exception unused) {
                            r.a("ConfigDbManager", "getConfig  cursor.close");
                        }
                        return kVar;
                    }
                } catch (Exception e) {
                    e = e;
                    r.a("ConfigDbManager", e.getMessage());
                    if (cursorQuery != null) {
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                        r.a("ConfigDbManager", "getConfig  cursor.close");
                    }
                }
                throw th2;
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            cursorQuery = null;
            if (cursorQuery != null) {
            }
            throw th2;
        }
        try {
            cursorQuery.close();
        } catch (Exception unused3) {
            r.a("ConfigDbManager", "getConfig  cursor.close");
        }
        return null;
    }
}
