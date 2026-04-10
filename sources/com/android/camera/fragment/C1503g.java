package com.android.camera.fragment;

import A.C0579j2;
import A.C0611q;
import A3.H0;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import V3.InterfaceC1086o;
import defpackage.C0491;
import fb.InterfaceC2586a;
import h2.C2675b;
import hd.C2701c;
import java.util.Optional;
import java.util.function.Consumer;
import k2.C2831d;
import lb.InterfaceC2898a;
import v3.C3452D;
import v3.C3479w;
import w7.C3593b;

/* JADX INFO: renamed from: com.android.camera.fragment.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1503g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14276a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14277c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1503g(BaseFragment baseFragment, int i10, boolean z4) {
        this.d = baseFragment;
        this.f14277c = i10;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f14277c;
        boolean z4 = this.b;
        Object obj2 = this.d;
        switch (this.f14276a) {
            case 0:
                ((BaseFragment) obj2).lambda$showHideTopBar$5(i10, z4, (InterfaceC1065d0) obj);
                break;
            default:
                InterfaceC2586a interfaceC2586a = ((C3452D) obj2).f28934a.get();
                if (interfaceC2586a != null && (z4 || interfaceC2586a.getNightManager().f29081m)) {
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    boolean zW0 = c3593b.w0();
                    C0491 c0491 = c3593b.e;
                    if (zW0 || C3593b.x0()) {
                        if (com.android.camera.data.data.o.f0() || i10 <= c0491.M()) {
                            V3.B.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(17));
                        } else {
                            V3.B.impl().ifPresent(new C2831d(6));
                        }
                    }
                    if (!interfaceC2586a.getModuleState().isPaused() && !interfaceC2586a.isRecording() && !interfaceC2586a.isShutterLongClickRecording() && !interfaceC2586a.isInStartingFocusRecording()) {
                        Optional<U> map = a4.b.impl().map(new C0611q(14));
                        Boolean bool = Boolean.FALSE;
                        if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) InterfaceC1065d0.impl().map(new A.J(26)).orElse(bool)).booleanValue() && !((Boolean) g.a.f8386a.d(InterfaceC1075i0.class).map(new C2675b(7)).orElse(bool)).booleanValue() && (!c3593b.G0() || !((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(bool)).booleanValue())) {
                            if (i10 <= c0491.M()) {
                                interfaceC2586a.getNightManager().getClass();
                                C3479w.d();
                            } else {
                                C3479w nightManager = interfaceC2586a.getNightManager();
                                int iRound = Math.round(i10 / 1000.0f);
                                nightManager.getClass();
                                InterfaceC1086o.impl().ifPresent(new C0579j2(iRound, 5));
                                interfaceC2586a.getNightManager().f29077i = i10;
                            }
                        }
                    }
                    interfaceC2586a.getNightManager().getClass();
                    C3479w.d();
                } else {
                    if (interfaceC2586a != null) {
                        interfaceC2586a.getNightManager().getClass();
                        C3479w.d();
                    }
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.w0() || C3593b.x0()) {
                        V3.B.impl().ifPresent(new C2701c(10));
                    }
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1503g(C3452D c3452d, boolean z4, int i10) {
        this.d = c3452d;
        this.b = z4;
        this.f14277c = i10;
    }
}
