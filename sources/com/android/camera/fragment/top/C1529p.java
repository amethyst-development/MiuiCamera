package com.android.camera.fragment.top;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1529p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14939a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14940c;

    public /* synthetic */ C1529p(int i10, String str, int i11) {
        this.f14939a = i11;
        this.b = i10;
        this.f14940c = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14939a) {
            case 0:
                ((V3.B) obj).B1(this.b, this.f14940c);
                break;
            default:
                ((S3.d) obj).onExtendValueChanged(this.b, this.f14940c);
                break;
        }
    }
}
