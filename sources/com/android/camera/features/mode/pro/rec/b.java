package com.android.camera.features.mode.pro.rec;

import V3.InterfaceC1097u;
import V3.L;
import d2.d;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13208a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13209c;

    public /* synthetic */ b(Object obj, int i10, int i11) {
        this.f13208a = i11;
        this.f13209c = obj;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13208a) {
            case 0:
                ((InterfaceC1097u) obj).onRemoteMonitorStateChanged((String) this.f13209c, this.b);
                break;
            default:
                ((L) obj).Df(this.b, ((d) this.f13209c).f20627f);
                break;
        }
    }
}
