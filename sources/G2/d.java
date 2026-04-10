package G2;

import android.content.res.Configuration;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.view.DispatchQueue;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import da.AbstractC2233c;
import da.C2232b;
import da.InterfaceC2231a;
import hd.f;
import ii.C2780a;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.m;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import pb.C3154a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2996a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2997c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f2996a = i10;
        this.b = obj;
        this.f2997c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.lifecycle.DispatchQueue.a(androidx.lifecycle.DispatchQueue, java.lang.Runnable):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2996a) {
            case 0:
                if (((FragmentWatermarkBase) this.b).isAdded()) {
                    ((View) this.f2997c).sendAccessibilityEvent(128);
                }
                break;
            case 1:
                DispatchQueue.dispatchAndEnqueue$lambda$2$lambda$1((DispatchQueue) this.b, (Runnable) this.f2997c);
                break;
            case 2:
                if (((FragmentTopConfig) this.b).isAdded()) {
                    ((ImageView) this.f2997c).sendAccessibilityEvent(128);
                }
                break;
            case 3:
                ((VideoRendererEventListener.EventDispatcher) this.b).lambda$videoCodecError$9((Exception) this.f2997c);
                break;
            case 4:
                AbstractC2233c abstractC2233c = (AbstractC2233c) this.b;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - abstractC2233c.b;
                InterfaceC2231a interfaceC2231a = (InterfaceC2231a) abstractC2233c.d.get();
                C2232b c2232b = (C2232b) this.f2997c;
                Exception exc = c2232b.f21507a;
                String str = abstractC2233c.f21509c;
                String str2 = abstractC2233c.f21508a;
                if (exc == null) {
                    Log.d(str2, "Success: cid: " + str + " (dur: " + jElapsedRealtime + ")", new Object[0]);
                } else {
                    Log.w(str2, "Failure: cid: " + str + " (dur: " + jElapsedRealtime + ")", c2232b.f21507a);
                    if (interfaceC2231a != null) {
                        interfaceC2231a.a();
                    }
                }
                break;
            case 5:
                f fVar = (f) this.b;
                String componentValue = fVar.f22459k0.getComponentValue(184);
                String str3 = (String) this.f2997c;
                if (!str3.equals(componentValue)) {
                    fVar.f22459k0.setComponentValue(184, str3);
                }
                break;
            case 6:
                m mVar = (m) this.b;
                AppCompatActivity appCompatActivity = mVar.f24634a;
                Ih.a.k(appCompatActivity, appCompatActivity.f24583a, null, true);
                boolean zQ = mVar.q();
                int i10 = ((Configuration) this.f2997c).uiMode;
                boolean z4 = C2780a.e;
                if (mVar.f24699b0) {
                    if (z4 || C2780a.b) {
                        if (mVar.f24700c0 != zQ) {
                            AppCompatActivity.b bVar = mVar.f24698a0;
                            AppCompatActivity.this.getClass();
                            mVar.f24700c0 = zQ;
                            mVar.f24702e0.l(zQ);
                            mVar.r(mVar.f24700c0);
                            ViewGroup.LayoutParams layoutParamsC = mVar.f24702e0.c();
                            if (layoutParamsC != null) {
                                if (zQ) {
                                    layoutParamsC.height = -2;
                                    layoutParamsC.width = -2;
                                } else {
                                    layoutParamsC.height = -1;
                                    layoutParamsC.width = -1;
                                }
                            }
                            ActionBarOverlayLayout actionBarOverlayLayout = mVar.f24712y;
                            if (actionBarOverlayLayout != null) {
                                actionBarOverlayLayout.requestLayout();
                                mVar.f24712y.j(zQ);
                            }
                            AppCompatActivity.this.getClass();
                        } else if (i10 != mVar.f24701d0) {
                            mVar.f24701d0 = i10;
                            mVar.f24702e0.l(zQ);
                        }
                    }
                }
                break;
            default:
                rb.b.this.f27928l.onEndpointFound((C3154a) this.f2997c, 1);
                break;
        }
    }
}
