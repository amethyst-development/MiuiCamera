package A;

import P5.AbstractC0984a;
import android.hardware.camera2.CameraDevice;
import android.os.Trace;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import com.android.camera.Camera;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import o5.C3090f;
import pb.C3154a;
import rb.e;
import s3.InterfaceC3314j;
import ui.C3440h;

/* JADX INFO: renamed from: A.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0578j1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f323a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f324c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0578j1(int i10, Object obj, Object obj2) {
        this.f323a = i10;
        this.b = obj;
        this.f324c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC0984a abstractC0984aR;
        int i10 = 1;
        int i11 = 0;
        switch (this.f323a) {
            case 0:
                Camera camera = (Camera) this.b;
                String str = camera.f12097W0;
                Log.d(str, "pausePreview: E", new Object[0]);
                if (!camera.f12082G1 || (abstractC0984aR = ((InterfaceC3314j) this.f324c).r()) == null) {
                    return;
                }
                abstractC0984aR.j0();
                Log.d(str, "pausePreview: X " + abstractC0984aR.f6950a, new Object[0]);
                return;
            case 1:
                Be.k kVar = (Be.k) this.b;
                kVar.getClass();
                boolean z4 = ((De.c) this.f324c) == De.c.f1940f;
                Trace.beginSection("RenderEngine::drawToScreenshot");
                boolean zE = kVar.e();
                boolean[] zArr = {false};
                kVar.c(zE);
                List list = (List) kVar.f1124B.stream().filter(new C0546d(i10)).collect(Collectors.toList());
                list.forEach(new C0655z(zArr, 5));
                if (!z4) {
                    kVar.b(zE);
                }
                list.forEach(new W1(zArr, 2));
                Me.A a10 = kVar.f1128F;
                Be.l lVar = kVar.f1126D;
                Oe.a aVar = kVar.f1155q;
                Oe.b bVar = aVar.f6267h;
                Ge.a aVar2 = kVar.f1149k[0];
                Ce.a aVar3 = kVar.f1162x;
                Ce.b bVar2 = aVar3.f1717a;
                lVar.b(bVar, aVar2, bVar2, aVar3.b, aVar2, bVar2.d.getWidth(), kVar.f1162x.f1717a.d.getHeight(), kVar.f1135N, aVar.d, kVar.f1159u, zE);
                a10.e(lVar);
                Trace.endSection();
                return;
            case 2:
                int i12 = WmSettingFragment.f15131B0;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.b;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                if (viewFindViewByPosition != null) {
                    if (iFindFirstVisibleItemPosition == 0 && viewFindViewByPosition.getTop() >= 0) {
                        i11 = 4;
                    }
                    ((View) this.f324c).setVisibility(i11);
                    return;
                }
                return;
            case 3:
                ConstraintTracker._set_state_$lambda$4$lambda$3((List) this.b, (ConstraintTracker) this.f324c);
                return;
            case 4:
                ((ca.f) this.b).f11757a.b((CameraDevice) this.f324c, 225);
                return;
            case 5:
                if (((FragmentTopConfig) this.b).isAdded()) {
                    ((ImageView) this.f324c).sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 6:
                FragmentTopMenu.Zc((FragmentTopMenu) this.f324c, (Camera) this.b);
                return;
            case 7:
                ((Camera2Module) this.b).lambda$showPostCaptureAlert$34((Optional) this.f324c);
                return;
            case 8:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$enabled$0((DecoderCounters) this.f324c);
                return;
            case 9:
                ArrayList arrayList = ((C3090f) this.b).f27132p.f1129G.f5554u;
                Me.C c6 = (Me.C) this.f324c;
                if (arrayList.contains(c6)) {
                    return;
                }
                arrayList.add(c6);
                return;
            case 10:
                Iterator it = ((ob.q) this.b).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onClientConnected((String) this.f324c);
                }
                return;
            case 11:
                e.f fVar = (e.f) this.b;
                C3154a c3154a = (C3154a) this.f324c;
                synchronized (rb.e.this.f27929m) {
                    try {
                        for (rb.f fVar2 : rb.e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onEndpointLost(c3154a);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                C3440h c3440h = C3440h.this;
                C3440h.f fVar3 = c3440h.f28886a;
                if (fVar3 == null || !fVar3.isAttachedToWindow()) {
                    return;
                }
                c3440h.x((View) this.f324c);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0578j1(FragmentTopMenu fragmentTopMenu, Camera camera) {
        this.f323a = 6;
        this.f324c = fragmentTopMenu;
        this.b = camera;
    }
}
