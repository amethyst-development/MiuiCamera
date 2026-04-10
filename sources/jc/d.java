package jc;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import lc.x;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public static volatile d e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f23061a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC2815b> f23062c = new CopyOnWriteArrayList<>();
    public final ArrayList<String> d = new ArrayList<>();

    public class a {
        public a() {
        }
    }

    public d(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f23061a = applicationContext;
        Intent className = new Intent().setClassName("com.xiaomi.mi_connect_service", "com.xiaomi.continuity.ContinuityServiceManagerService");
        boolean z4 = x.f23872a;
        e eVar = new e(applicationContext, className);
        this.b = eVar;
        eVar.f23312j = new a();
    }

    public static synchronized d a(Context context) {
        try {
            if (e == null) {
                e = new d(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return e;
    }

    public final boolean b(String str) {
        com.xiaomi.continuity.channel.b.b(this.f23061a).getClass();
        String strA = com.xiaomi.continuity.channel.b.a();
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return i.b(strA, str);
    }
}
