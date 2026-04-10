package com.google.firebase.installations;

import gd.g;
import rb.e;
import rb.f;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18040a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18041c;

    public /* synthetic */ c(Object obj, boolean z4, int i10) {
        this.f18040a = i10;
        this.f18041c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18040a) {
            case 0:
                ((FirebaseInstallations) this.f18041c).lambda$getToken$2(this.b);
                return;
            case 1:
                g gVar = (g) this.f18041c;
                boolean zR = Hg.g.r(gVar.f22248h);
                boolean z4 = this.b;
                if (!zR && !z4) {
                    Hg.g.F(gVar.f22248h, true, false);
                }
                gVar.f22248h.setIsAllowInput(!z4);
                if (!Hg.g.r(gVar.f22247g) || z4) {
                    return;
                }
                Hg.g.F(gVar.f22247g, false, false);
                return;
            default:
                e.f fVar = (e.f) this.f18041c;
                boolean z7 = this.b;
                synchronized (e.this.f27929m) {
                    try {
                        for (f fVar2 : e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onAdvertingResult(z7);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
