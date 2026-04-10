package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1627p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17446a;
    public final /* synthetic */ View b;

    public /* synthetic */ C1627p(View view, int i10) {
        this.f17446a = i10;
        this.b = view;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17446a) {
            case 0:
                ((V3.e1) obj).onVideoFpsClick(this.b);
                break;
            default:
                ((Rc.f) obj).r8(this.b);
                break;
        }
    }
}
