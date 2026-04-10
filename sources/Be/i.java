package Be;

import Me.C0934a;
import Me.C0951s;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import androidx.work.impl.WorkerWrapper;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.module.FriendModule;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.common.util.concurrent.ListenableFuture;
import com.xiaomi.renderengine.log.LogRE;
import miuix.animation.internal.FolmeEngine;
import miuix.animation.listener.EngineListener;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1116a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1117c;

    public /* synthetic */ i(int i10, Object obj, Object obj2) {
        this.f1116a = i10;
        this.b = obj;
        this.f1117c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.WorkerWrapper.a(androidx.work.impl.WorkerWrapper, com.google.common.util.concurrent.ListenableFuture):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.BaseFilterItemAdapter.g(com.android.camera.fragment.BaseFilterItemAdapter, android.view.View):void */
    @Override // java.lang.Runnable
    public final void run() {
        C0934a c0934a;
        switch (this.f1116a) {
            case 0:
                k kVar = (k) this.b;
                De.a aVar = kVar.f1135N;
                De.a aVar2 = De.a.f1932g;
                De.a aVar3 = (De.a) this.f1117c;
                if (aVar == aVar2 && aVar3 == De.a.f1931f) {
                    kVar.f1136O = aVar2;
                }
                kVar.f1135N = aVar3;
                if (aVar3 == De.a.f1929a) {
                    LogRE.d("PreviewRenderEngine", "setAnimationType type reset to ANIMATION_NONE");
                    if (!kVar.f1140S || kVar.f1162x == null) {
                        return;
                    }
                    kVar.i();
                    kVar.j();
                    return;
                }
                Trace.beginSection("RenderEngine::setAnimation_" + aVar3);
                C0951s c0951s = kVar.f1129G;
                if (c0951s != null && (c0934a = c0951s.f5552s) != null) {
                    c0934a.f5390j = 0;
                    c0934a.f5391k = SystemClock.uptimeMillis();
                    LogRE.d("AnimationRenderer", "startAnimation");
                    if (aVar3 == De.a.b) {
                        c0951s.f5548o.set(c0951s.f5546m);
                    }
                }
                if (kVar.f1140S && kVar.f1162x != null) {
                    kVar.i();
                    kVar.j();
                }
                Trace.endSection();
                return;
            case 1:
                ((WorkerWrapper) this.b).lambda$runWorker$0((ListenableFuture) this.f1117c);
                return;
            case 2:
                ((BaseFilterItemAdapter) this.b).lambda$setAccessible$0((View) this.f1117c);
                return;
            case 3:
                ((FriendModule) this.b).lambda$onActive$2((FragmentActivity) this.f1117c);
                return;
            case 4:
                ((MainTopBar) this.b).lambda$onBeautyModeClick$20((View) this.f1117c);
                return;
            case 5:
                ((AudioRendererEventListener.EventDispatcher) this.b).lambda$audioSinkError$8((Exception) this.f1117c);
                return;
            case 6:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$decoderReleased$7((String) this.f1117c);
                return;
            case 7:
                FragmentStrictMode.handlePolicyViolation$lambda$0((FragmentStrictMode.Policy) this.b, (Violation) this.f1117c);
                return;
            case 8:
                FragmentBottomReviewDone fragmentBottomReviewDone = (FragmentBottomReviewDone) this.b;
                fragmentBottomReviewDone.f13108f.setImageBitmap((Bitmap) this.f1117c);
                fragmentBottomReviewDone.f13108f.setVisibility(0);
                return;
            case 9:
                ((FolmeEngine) this.b).lambda$removeEngineListener$1((EngineListener) this.f1117c);
                return;
            default:
                t2.b bVar = (t2.b) this.b;
                float[] fArr = (float[]) this.f1117c;
                synchronized (bVar.f28450b0) {
                    bVar.f28452c0.b(bVar.f28454e0, bVar.f28447Z[0], fArr, bVar.f28459j, bVar.f28458i, bVar.f28465p, bVar.f28464o, bVar.f28461l, bVar.f28462m);
                    break;
                }
                return;
        }
    }
}
