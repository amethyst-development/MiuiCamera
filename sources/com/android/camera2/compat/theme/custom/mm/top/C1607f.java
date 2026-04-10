package com.android.camera2.compat.theme.custom.mm.top;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;
import o3.C3084g;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1607f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17407a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17408c;

    public /* synthetic */ C1607f(int i10, Object obj, Object obj2) {
        this.f17407a = i10;
        this.b = obj;
        this.f17408c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17407a) {
            case 0:
                ((V3.B) obj).vf((String) this.f17408c);
                break;
            case 1:
                Object objV = ((e0.q) this.b).v((Class) obj);
                if (objV instanceof com.android.camera.data.data.k) {
                    ((com.android.camera.data.data.k) objV).c((com.android.camera.data.data.t) this.f17408c);
                }
                break;
            default:
                ((C3084g) this.f17408c).e = ((InterfaceC1065d0) obj).u0(((o3.n) this.b).f27098a).size() - 1;
                break;
        }
    }
}
