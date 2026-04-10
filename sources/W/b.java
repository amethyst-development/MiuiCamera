package W;

import A.C0593m1;
import A.C0598n1;
import A.C0607p0;
import A.RunnableC0648x2;
import Fc.h;
import S0.i;
import S3.g;
import Tc.v;
import V3.A;
import a1.C1156a;
import a2.y;
import b0.A0;
import com.android.camera.data.data.j;
import com.android.camera.data.data.s;
import com.android.camera.effect.EffectController;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import m3.m;
import s4.e;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class b implements T3.a {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9468a = new b();
    }

    @Override // T3.a
    public final boolean B6() {
        return ((v) Z.a.d().a(v.class)).f();
    }

    @Override // T3.a
    public final boolean F6() {
        return Y.a.f10219f.b;
    }

    @Override // T3.a
    public final boolean Jb() {
        return j.J();
    }

    @Override // T3.a
    public final void Q6(int i10) {
        P4.c.a(i10, "volume", false);
    }

    @Override // T3.a
    public final boolean Ya() {
        return j.T();
    }

    @Override // T3.a
    public final boolean Zg(int i10) {
        return y.a(i10, false, false).f17155a == -1;
    }

    @Override // T3.a
    public final int bc() {
        return ((Integer) Z.a.g().t(e.class).map(new C0598n1(9)).orElse(-1)).intValue();
    }

    @Override // T3.a
    public final void e4(boolean z4, boolean z7) {
        GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
        galleryContainerManagerD.getClass();
        String str = GalleryContainerManager.f15485s;
        Log.d(str, "setInTimerBurstShotting inTimerBurstShotting: " + z4 + ", fromComplete: " + z7 + ", mIsInTimerBurstShotting: " + galleryContainerManagerD.f15500q + ", mTimerBurstItems.size(): " + galleryContainerManagerD.d.size() + ", CameraSettings.getTimerBurstTotalCount(): " + s.d(), new Object[0]);
        if (galleryContainerManagerD.f15500q == z4) {
            return;
        }
        galleryContainerManagerD.f15500q = z4;
        if (galleryContainerManagerD.f15500q) {
            return;
        }
        LinkedList linkedList = galleryContainerManagerD.d;
        if (linkedList.size() > 0) {
            if (!z7 || linkedList.size() == s.d()) {
                m mVar = (m) linkedList.getLast();
                Log.d(str, "onNewGalleryOuterItemArrived", new Object[0]);
                galleryContainerManagerD.m(new h(7, galleryContainerManagerD, mVar));
            }
            galleryContainerManagerD.m(new RunnableC0648x2(galleryContainerManagerD, 25));
        }
    }

    @Override // T3.a
    public final ArrayList n7() {
        ArrayList arrayList;
        Class<? extends com.android.camera.module.entry.a>[] clsArr = C1156a.f10663a;
        synchronized (C1156a.class) {
            try {
                if (C1156a.f10664c.isEmpty()) {
                    C1156a.f10664c = C1156a.a(C1156a.b());
                }
                arrayList = C1156a.f10664c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    @Override // T3.a
    public final boolean o7() {
        return ((Boolean) A.impl().map(new C0593m1(9)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // T3.a
    public final boolean o9() {
        return ((v) Z.a.d().a(v.class)).c();
    }

    @Override // T3.a
    public final void pe() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.S0();
    }

    @Override // T3.a
    public final ArrayList r1(int i10) {
        return EffectController.q().o(i10);
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.f8385c.put(T3.a.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
    }

    @Override // T3.a
    public final void v0(int i10) {
        Y.a.f10219f.getClass();
        Y.a.n(i10, false, false, true, false);
    }

    @Override // T3.a
    public final long x6() {
        if (!L.j()) {
            return 0L;
        }
        boolean zJ = L.j();
        String str = SessionDescription.SUPPORTED_SDP_VERSION;
        if (zJ) {
            str = (String) Z.a.a().t(A0.class).map(new C0607p0(19)).orElse(SessionDescription.SUPPORTED_SDP_VERSION);
        }
        return Long.parseLong(str) / 1000000;
    }

    @Override // T3.a
    public final int y6() {
        return EffectController.q().l();
    }

    @Override // T3.a
    public final Map zb() {
        return i.b();
    }
}
