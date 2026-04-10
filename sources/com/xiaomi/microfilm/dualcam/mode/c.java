package com.xiaomi.microfilm.dualcam.mode;

import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import V3.J;
import com.android.camera.guide.FragmentNewBieGuide;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import m3.y;
import o3.x;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18747a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f18747a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18747a) {
            case 0:
                ((DualVideoGridModule) this.b).lambda$copySelectData$5((M0.i) obj);
                break;
            case 1:
                ((DualVideoModuleBase) this.b).lambda$updateModuleRelated$51((AbstractC0984a) obj);
                break;
            case 2:
                ((MiLiveModule) this.b).lambda$startVideoRecording$2((J) obj);
                break;
            case 3:
                FragmentNewBieGuide fragmentNewBieGuide = (FragmentNewBieGuide) this.b;
                fragmentNewBieGuide.getClass();
                o3.o oVar = new o3.o();
                oVar.d(fragmentNewBieGuide.getContainerType(), 179, 3);
                oVar.c(-1, -1, 24);
                oVar.f27103c = new x();
                ((InterfaceC1065d0) obj).Bd(oVar);
                break;
            case 4:
                ((Optional) this.b).ifPresent(new g1((M0.i) obj, 5));
                break;
            default:
                y yVar = (y) obj;
                ConcurrentHashMap<com.android.camera.litegallery.a, Boolean> concurrentHashMap = ((GalleryContainerManager) this.b).e;
                yVar.getClass();
                concurrentHashMap.put(null, Boolean.TRUE);
                Optional.ofNullable(null).ifPresent(new m3.j(yVar, 0));
                break;
        }
    }
}
