package com.android.camera2.compat.theme.custom.mm.top;

import androidx.fragment.app.FragmentActivity;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import h1.InterfaceC2673a;
import id.C2771b;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17351a;
    public final /* synthetic */ Object b;

    public /* synthetic */ P0(Object obj, int i10) {
        this.f17351a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f17351a) {
            case 0:
                ((C1618k0) this.b).invoke(obj);
                break;
            case 1:
                ((Bg.t) this.b).invoke(obj);
                break;
            case 2:
                ((Ng.c) this.b).invoke(obj);
                break;
            case 3:
                ((B0) this.b).invoke(obj);
                break;
            case 4:
                TopBarAdapter.lambda$setData$1((r2.g) this.b, (f0.m0) obj);
                break;
            case 5:
                ((DualVideoRecordModule) this.b).lambda$startVideoRecording$5((V3.O0) obj);
                break;
            case 6:
                Rc.j jVar = (Rc.j) obj;
                MiLiveMasterModule.a aVar = (MiLiveMasterModule.a) this.b;
                aVar.getClass();
                jVar.show();
                jVar.W();
                MiLiveMasterModule.this.getActivityOpt().ifPresent(new V1.x(16));
                V3.B.impl().ifPresent(new A.T0(aVar, 29));
                break;
            case 7:
                ((MimojiVideoModule) this.b).lambda$initMimojiControl$0((FragmentActivity) obj);
                break;
            case 8:
                ((CosmeticMirrorModule) this.b).lambda$onActive$6((InterfaceC2673a) obj);
                break;
            case 9:
                C2771b c2771b = (C2771b) this.b;
                String strG = P9.B.g(-1898253120, "\uf4a1\uf4b0\uf4b0\uf496\uf4a5\uf4b2\uf4b3\uf4a9\uf4af\uf4ae");
                ((Yc.b) obj).getClass();
                c2771b.i(strG, "19");
                break;
            case 10:
                Integer num = (Integer) obj;
                o3.h.f27072a.put(num, Integer.valueOf(1 << (((List) this.b).indexOf(num) + 1)));
                break;
            default:
                FragmentSmartComposition fragmentSmartComposition = (FragmentSmartComposition) this.b;
                fragmentSmartComposition.getClass();
                ((y2.f) obj).Ae();
                fragmentSmartComposition.jh();
                break;
        }
    }
}
