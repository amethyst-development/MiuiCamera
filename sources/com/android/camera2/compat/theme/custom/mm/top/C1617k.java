package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1617k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17428a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17429c;

    public /* synthetic */ C1617k(int i10, Object obj, Object obj2) {
        this.f17428a = i10;
        this.b = obj;
        this.f17429c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17428a) {
            case 0:
                ((MainTopBar) this.b).lambda$updateMeter$62((String) this.f17429c, (b0.K) obj);
                break;
            case 1:
                ((DualVideoModuleBase) this.b).lambda$onAvailabilityStateChanged$62((I0.c) this.f17429c, (J0.a) obj);
                break;
            default:
                ((V3.j1) obj).xa((d0.g) this.b, (View) this.f17429c, 174);
                break;
        }
    }
}
