package C3;

import V3.j1;
import android.app.Activity;
import b1.InterfaceC1337a;
import com.android.camera.litegallery.GalleryContainerManager;
import java.util.function.Predicate;
import o5.C3090f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1318a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.m(int, int):void, L0.X.b(f6.g, android.util.Size):boolean, L0.X.c(boolean):void, L0.X.isProcessorReady():boolean, com.android.camera.fragment.diraudio.FragmentAudioGain.onExclusionCallback(boolean):void, com.android.camera.litegallery.GalleryContainerManager.g():void, f0.B.g():java.util.concurrent.ConcurrentHashMap<M0.g, java.lang.Integer>, f0.B.h():java.util.concurrent.ConcurrentHashMap<M0.g, java.lang.Integer>, v3.z.accept(java.lang.Object):void] */
    public /* synthetic */ C(int i10) {
        this.f1318a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f1318a) {
            case 0:
                C3090f c3090fCf = ((com.android.camera.module.J) obj).getModuleCallback().Cf();
                return (c3090fCf == null || !c3090fCf.f27132p.L || c3090fCf.f27132p.f1137P) ? false : true;
            case 1:
                return ((L0.Y) obj).f();
            case 2:
                return ((Integer) obj).intValue() == 1000;
            case 3:
                return ((j1) obj).isShowing();
            case 4:
                return ((Integer) obj).intValue() == 1000;
            case 5:
                String str = GalleryContainerManager.f15485s;
                return ((com.android.camera.litegallery.a) obj).c();
            default:
                return ((Activity) obj) instanceof InterfaceC1337a;
        }
    }
}
