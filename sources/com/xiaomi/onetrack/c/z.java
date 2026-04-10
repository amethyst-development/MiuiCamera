package com.xiaomi.onetrack.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20158a = "TransformChannelManager";
    private static z b;

    private z() {
    }

    public static void b() {
        if (b == null) {
            synchronized (z.class) {
                try {
                    if (b == null) {
                        b = new z();
                    }
                } finally {
                }
            }
        }
    }

    public void c() {
        c.a(new aa(this));
    }

    public void d() {
        c.a(new ab(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static z a() {
        if (b == null) {
            b();
        }
        return b;
    }

    public void a(String str, boolean z4) {
        if (z4 != com.xiaomi.onetrack.util.s.b(str)) {
            if (z4) {
                c();
            } else {
                d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ac acVar) {
        Iterator<y> it = acVar.f20039a.iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            y next = it.next();
            String strB = next.b();
            com.xiaomi.onetrack.b.n nVarB = com.xiaomi.onetrack.b.o.a().b(strB);
            if (nVarB != null && !TextUtils.isEmpty(nVarB.b)) {
                next.c(nVarB.b);
                next.d(com.xiaomi.onetrack.b.o.a().d(strB));
                next.a(com.xiaomi.onetrack.util.a.b());
            } else {
                arrayList.add(Long.valueOf(next.a()));
                it.remove();
            }
        }
        acVar.f20040c.removeAll(arrayList);
    }
}
