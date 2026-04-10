package com.xiaomi.onetrack.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20019a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20020c;
    public List<String> d = new ArrayList();
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.xiaomi.onetrack.i.a f20022g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public com.xiaomi.onetrack.i.a a() {
        com.xiaomi.onetrack.i.a aVar = this.f20022g;
        if (aVar != null) {
            return aVar;
        }
        if (!TextUtils.isEmpty(this.e)) {
            this.f20022g = com.xiaomi.onetrack.i.a.a(this.e);
        }
        return this.f20022g;
    }

    public void b() {
        this.f20022g = null;
        this.e = "";
    }

    public void a(com.xiaomi.onetrack.i.a aVar) {
        if (aVar != null) {
            this.f20022g = aVar;
            if (TextUtils.isEmpty(aVar.f20325g)) {
                return;
            }
            this.e = aVar.f20325g;
        }
    }
}
