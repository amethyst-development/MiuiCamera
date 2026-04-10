package A;

import A3.C0675d2;
import Te.a;
import android.animation.TimeInterpolator;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.core.util.Consumer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.QueryInterceptorDatabase;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.module.DollyZoomModule;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import miuix.animation.utils.EaseManager;
import miuix.recyclerview.widget.TileItemAnimator;

/* JADX INFO: renamed from: A.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0549d2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f279a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f280c;

    public /* synthetic */ RunnableC0549d2(int i10, Object obj, Object obj2) {
        this.f279a = i10;
        this.b = obj;
        this.f280c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f280c;
        Object obj2 = this.b;
        switch (this.f279a) {
            case 0:
                ((Camera) obj2).f12117m1 = (CompositeDisposable) obj;
                break;
            case 1:
                C0675d2 c0675d2 = (C0675d2) obj2;
                c0675d2.getClass();
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    c0675d2.f668o = null;
                }
                break;
            case 2:
                TimeInterpolator timeInterpolator = TileItemAnimator.f26455l;
                TileItemAnimator tileItemAnimator = (TileItemAnimator) obj2;
                tileItemAnimator.getClass();
                ArrayList<TileItemAnimator.a> arrayList = (ArrayList) obj;
                for (TileItemAnimator.a aVar : arrayList) {
                    RecyclerView.ViewHolder viewHolder = aVar.f26465a;
                    View view = viewHolder == null ? null : viewHolder.itemView;
                    RecyclerView.ViewHolder viewHolder2 = aVar.b;
                    View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
                    EaseManager.SpringInterpolator springInterpolator = TileItemAnimator.f26456m;
                    ArrayList<RecyclerView.ViewHolder> arrayList2 = tileItemAnimator.f26464k;
                    if (view != null) {
                        ViewPropertyAnimator duration = view.animate().setDuration(tileItemAnimator.getChangeDuration());
                        arrayList2.add(aVar.f26465a);
                        duration.setInterpolator(springInterpolator);
                        duration.translationX(aVar.e - aVar.f26466c);
                        duration.translationY(aVar.f26467f - aVar.d);
                        duration.alpha(0.0f).setListener(new miuix.recyclerview.widget.c(tileItemAnimator, aVar, duration, view)).start();
                    }
                    if (view2 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                        arrayList2.add(aVar.b);
                        viewPropertyAnimatorAnimate.setInterpolator(springInterpolator);
                        viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(tileItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new miuix.recyclerview.widget.d(tileItemAnimator, aVar, viewPropertyAnimatorAnimate, view2)).start();
                    }
                }
                arrayList.clear();
                tileItemAnimator.f26460g.remove(arrayList);
                break;
            case 3:
                Oc.c cVar = (Oc.c) obj2;
                cVar.getClass();
                Te.a aVar2 = a.C0103a.f8632a;
                XmsTimeline xmsTimeline = aVar2.e;
                if (xmsTimeline != null) {
                    cVar.b.updateState(13);
                    if (!aVar2.c(xmsTimeline)) {
                        cVar.m();
                    }
                    cVar.n(2);
                    String str = cVar.f6199a;
                    Log.d(str, "startCompose +", new Object[0]);
                    xmsTimeline.resetInAndOut();
                    XmsContext xmsContext = XmsContext.getInstance();
                    int i10 = cVar.f6203h;
                    int i11 = cVar.f6204i;
                    xmsContext.exportTimeline(xmsTimeline, (String) obj, i10, i11, 30, i10 * i11 * 10, 1, cVar.f6207l, cVar.f6208m, cVar.f6209n);
                    Log.d(str, "startCompose -", new Object[0]);
                    break;
                }
                break;
            case 4:
                ((Consumer) obj2).accept((Location) obj);
                break;
            case 5:
                QueryInterceptorDatabase.query$lambda$6((QueryInterceptorDatabase) obj2, (String) obj);
                break;
            case 6:
                ((DollyZoomModule) obj2).lambda$onRecordFailed$2((V3.F) obj);
                break;
            case 7:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmKeysRemoved$4((DrmSessionEventListener) obj);
                break;
            case 8:
                ((DualVideoModuleBase) obj2).lambda$initDualVideoController$26((ViewGroup) obj);
                break;
            default:
                Iterator it = ((ob.q) obj2).b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onClientInvite((String) obj);
                }
                break;
        }
    }
}
