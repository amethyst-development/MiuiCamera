package A;

import Nc.o;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.microfilm.vlogpro.vp.a;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTextureView;
import com.xiaomi.milab.videosdk.XmsTimeline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import miuix.animation.base.AnimConfig;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.floatingactivity.SingleAppFloatingLifecycleObserver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18c;
    public final /* synthetic */ Object d;

    public /* synthetic */ D(int i10, Object obj, Object obj2, Object obj3) {
        this.f17a = i10;
        this.b = obj;
        this.f18c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.d;
        Object obj2 = this.f18c;
        Object obj3 = this.b;
        switch (this.f17a) {
            case 0:
                ActivityBase activityBase = (ActivityBase) obj3;
                Rect rect = (Rect) obj2;
                activityBase.f11996o0.setMaxWidth(rect.width());
                activityBase.f11996o0.setMaxHeight(rect.height());
                activityBase.f11996o0.setImageBitmap((Bitmap) obj);
                activityBase.f11996o0.setAlpha(1.0f);
                activityBase.f11996o0.setVisibility(0);
                break;
            case 1:
                A3.G2 g2 = (A3.G2) obj3;
                A3.I2 i22 = g2.f475f;
                XmsTextureView xmsTextureView = (XmsTextureView) obj2;
                i22.b = xmsTextureView;
                XmsTimeline xmsTimelineCreateTimeline = XmsContext.getInstance().createTimeline();
                i22.f495a = xmsTimelineCreateTimeline;
                xmsTimelineCreateTimeline.setProfile(xmsTextureView.width, xmsTextureView.height, 30.0d);
                i22.f495a.setAutoForceSync();
                XmsContext.getInstance().attachTexture(i22.f495a, i22.b, 30);
                g2.f475f.getClass();
                XmsContext.getInstance().setPlayCallback((FragmentVlogProProcess) obj);
                com.xiaomi.microfilm.vlogpro.vp.a aVar = g2.f477h;
                aVar.getClass();
                ArrayList<String> arrayList = new ArrayList<>();
                Iterator<Map.Entry<Integer, a.b>> it = aVar.d().entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue().f19183a);
                }
                A3.I2 i23 = g2.f475f;
                i23.f498g = g2.f476g;
                i23.f497f = arrayList;
                i23.f496c = i23.f495a.appendVideoTrack();
                i23.d = i23.f495a.appendAudioTrack();
                XmsContext.getInstance().setTimelineCallback(new A3.H2(0));
                for (int i10 = 0; i10 < i23.f497f.size(); i10++) {
                    String str = i23.f497f.get(i10);
                    Log.d("VlogProPlayer", P.e(i10, "appendVideoClip index: ", ", clipPath: ", str), new Object[0]);
                    if (!TextUtils.isEmpty(str)) {
                        i23.f496c.appendVideoClip(str).setMute();
                    }
                }
                if (i23.f497f.size() > 1) {
                    for (int size = i23.f497f.size() - 1; size > 0; size--) {
                        ArrayList<o.a> arrayList2 = ((Nc.o) i23.f498g.f19141l.get(size)).d;
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            i23.f496c.setVideoTransition(size - 1, 500L, arrayList2.get(i11).b, arrayList2.get(i11).f5785c);
                        }
                    }
                }
                i23.d.removeAllAudioEffect();
                i23.d.appendAudioClipWithFps(i23.f498g.f19136g, 30.0d).setInAndOut(0L, i23.f498g.f19142m);
                A3.I2 i24 = g2.f475f;
                int i12 = g2.f477h.f19178f;
                int clipStartPos = ((int) i24.f496c.getClipStartPos(i12)) + ((int) ((Long) i24.f498g.f19139j.get(i12)).longValue());
                Log.d("VlogProPlayer", C0644w3.i("prepareSeekTimeline startPos: ", clipStartPos), new Object[0]);
                XmsContext.getInstance().prepareTimeline(i24.f495a, clipStartPos);
                break;
            case 2:
                ((VideoRendererEventListener.EventDispatcher) obj3).lambda$inputFormatChanged$2((Format) obj2, (DecoderReuseEvaluation) obj);
                break;
            case 3:
                ((MiLiveModule) obj3).lambda$onNewUriArrived$9((String) obj2, (Uri) obj);
                break;
            default:
                ((SingleAppFloatingLifecycleObserver) obj3).getClass();
                View childAt = ((ViewGroup) ((View) obj2)).getChildAt(0);
                if (childAt != null) {
                    AnimConfig animConfigC = qh.c.c(0);
                    SingleAppFloatingLifecycleObserver.a aVar2 = new SingleAppFloatingLifecycleObserver.a();
                    aVar2.f24663a = new WeakReference<>((AppCompatActivity) obj);
                    animConfigC.addListeners(aVar2);
                    qh.c.a(childAt, animConfigC);
                }
                break;
        }
    }
}
