package Ib;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMap f3742a;
    public LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3743c;
    public b d;
    public LinkedHashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3744f;

    public final void a(Object obj, String key) {
        l.f(key, "key");
        if (obj != null) {
            this.f3742a.put(key, obj);
        }
    }
}
