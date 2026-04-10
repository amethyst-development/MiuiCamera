package Xb;

import Xe.AbstractC1121a;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10134a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f10134a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: Xe.a.c(Xe.a, java.lang.Object):java.lang.CharSequence */
    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f10134a) {
            case 0:
                File it = (File) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(!it.equals((File) this.b));
            default:
                return AbstractC1121a.toString$lambda$2((AbstractC1121a) this.b, obj);
        }
    }
}
