package com.android.camera.fragment.top;

import V3.c1;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14680a;
    public final /* synthetic */ int b;

    public /* synthetic */ D(int i10, int i11) {
        this.f14680a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14680a) {
            case 0:
                ((V3.B) obj).i7(this.b);
                break;
            default:
                ((c1) obj).alertAutoHibernationDescTip("auto_hibernation_desc", this.b, Aa.c.spaceIsLow_content_timerburst_infinity_storage_priority_immediately, -1L);
                break;
        }
    }
}
