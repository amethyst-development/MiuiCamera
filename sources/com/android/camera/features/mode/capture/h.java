package com.android.camera.features.mode.capture;

import V3.InterfaceC1086o;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13046a;
    public final /* synthetic */ String b;

    public /* synthetic */ h(String str, int i10) {
        this.f13046a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13046a) {
            case 0:
                ((V3.B) obj).B1(185, this.b);
                break;
            default:
                "107".equals(this.b);
                ((InterfaceC1086o) obj).getClass();
                break;
        }
    }
}
