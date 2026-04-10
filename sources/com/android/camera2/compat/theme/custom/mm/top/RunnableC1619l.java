package com.android.camera2.compat.theme.custom.mm.top;

import java.io.Serializable;
import java.util.function.BiConsumer;
import kc.C2847b;
import vj.g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC1619l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17433a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17434c;
    public final /* synthetic */ Serializable d;

    public /* synthetic */ RunnableC1619l(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f17433a = i10;
        this.b = obj;
        this.f17434c = obj2;
        this.d = serializable;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.MenuExpandAdapterMM.e(com.android.camera2.compat.theme.custom.mm.top.LabelItemViewMM, java.lang.String, java.lang.String):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17433a) {
            case 0:
                MenuExpandAdapterMM.lambda$onBindViewHolder$0((LabelItemViewMM) this.b, (String) this.f17434c, (String) this.d);
                break;
            case 1:
                C2847b.b((BiConsumer) this.b, this.f17434c, (Throwable) this.d);
                break;
            default:
                ((vj.d) this.f17434c).b(((g.b.a) this.b).b, (Throwable) this.d);
                break;
        }
    }
}
