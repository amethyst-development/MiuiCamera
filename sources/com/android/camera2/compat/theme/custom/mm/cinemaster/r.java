package com.android.camera2.compat.theme.custom.mm.cinemaster;

import V3.InterfaceC1065d0;
import V3.c1;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17292a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f17292a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f17292a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                ((c1) obj).alertRecommendModeSwitchTipHint(0, (String) obj2, 5000L);
                break;
            default:
                ((FragmentCineManually) obj2).lambda$provideRotateItem$21((InterfaceC1065d0) obj);
                break;
        }
    }
}
