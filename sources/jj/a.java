package jj;

import G1.l;
import fj.AbstractC2614a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2614a<T, ?> f23113a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23114c;
    public final String[] d;
    public final Thread e = Thread.currentThread();

    public a(AbstractC2614a<T, ?> abstractC2614a, String str, String[] strArr) {
        this.f23113a = abstractC2614a;
        this.b = new l(abstractC2614a, 5);
        this.f23114c = str;
        this.d = strArr;
    }
}
