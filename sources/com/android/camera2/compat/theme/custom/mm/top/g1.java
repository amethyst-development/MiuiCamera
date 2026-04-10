package com.android.camera2.compat.theme.custom.mm.top;

import A.Y1;
import M0.f;
import android.view.DisplayCutout;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import f0.C2288A;
import f0.C2299a;
import java.util.function.Consumer;
import v3.C3479w;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17417a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g1(Object obj, int i10) {
        this.f17417a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17417a) {
            case 0:
                ((C1626o0) this.b).invoke(obj);
                break;
            case 1:
                ((C1626o0) this.b).invoke(obj);
                break;
            case 2:
                ((DualVideoModuleBase) this.b).lambda$configRecordingAudio$41((S3.e) obj);
                break;
            case 3:
                ((VlogProModule) this.b).lambda$onReviewDoneClicked$3((FragmentActivity) obj);
                break;
            case 4:
                ((Bg.o) this.b).invoke(obj);
                break;
            case 5:
                ((M0.i) this.b).f5079a = ((f.a) obj).f5073a;
                break;
            case 6:
                k3.s sVar = (k3.s) this.b;
                sVar.getClass();
                sVar.f23240q = ((DisplayCutout) obj).getBoundingRectLeft();
                break;
            case 7:
                V3.c1 c1Var = (V3.c1) obj;
                if (!((C3479w) this.b).f29082n) {
                    c1Var.alertSuperNightSeTip(0);
                }
                break;
            default:
                FragmentSmartComposition fragmentSmartComposition = (FragmentSmartComposition) this.b;
                fragmentSmartComposition.getClass();
                ((y2.f) obj).Je();
                V3.c1.impl().ifPresent(new M(16));
                y2.g.impl().ifPresent(new C2288A(11));
                V3.B.impl().ifPresent(new Y1(7, fragmentSmartComposition, (C2299a) Z.a.i().v(C2299a.class)));
                break;
        }
    }
}
