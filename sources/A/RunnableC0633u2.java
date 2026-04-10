package A;

import Gc.e;
import V3.InterfaceC1087o0;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.work.impl.utils.WorkForegroundRunnable;
import androidx.work.impl.utils.futures.SettableFuture;
import com.android.camera.fragment.clone.FragmentCloneGallery;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.log.Log;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.common.LifecycleAsyncTask;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import d0.C2190c;
import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: A.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0633u2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f409a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f410c;

    public /* synthetic */ RunnableC0633u2(int i10, Object obj, Object obj2) {
        this.f409a = i10;
        this.b = obj;
        this.f410c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.utils.WorkForegroundRunnable.a(androidx.work.impl.utils.WorkForegroundRunnable, androidx.work.impl.utils.futures.SettableFuture):void */
    @Override // java.lang.Runnable
    public final void run() {
        Hc.g gVar;
        switch (this.f409a) {
            case 0:
                Global.getApplication().getContentResolver().call(Uri.parse((String) this.b), "action_result", (String) null, (Bundle) this.f410c);
                break;
            case 1:
                Hc.c cVar = (Hc.c) this.b;
                e.a aVar = cVar.f3438i;
                if (aVar != null && (gVar = cVar.f3435f) != null) {
                    ((MiLiveModule.a) aVar).a(gVar.d, cVar.f3439j);
                    cVar.f3435f.d.clear();
                    int iHashCode = cVar.b.hashCode();
                    C2190c c2190c = (C2190c) this.f410c;
                    c2190c.b(null, iHashCode);
                    c2190c.b = false;
                    break;
                }
                break;
            case 2:
                LifecycleAsyncTask.a((LifecycleAsyncTask) this.b, this.f410c);
                break;
            case 3:
                if (((FragmentCloneGallery.CloneRecyclerAdapter) this.b).f13859a.isAdded()) {
                    ((View) this.f410c).sendAccessibilityEvent(128);
                }
                break;
            case 4:
                ((WorkForegroundRunnable) this.b).lambda$run$0((SettableFuture) this.f410c);
                break;
            case 5:
                if (((FragmentTopConfig) this.b).isAdded()) {
                    ((ImageView) this.f410c).sendAccessibilityEvent(128);
                }
                break;
            case 6:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmSessionReleased$5((DrmSessionEventListener) this.f410c);
                break;
            case 7:
                ((CrashlyticsCore) this.b).lambda$doBackgroundInitializationAsync$0((SettingsProvider) this.f410c);
                break;
            default:
                hd.f fVar = (hd.f) this.b;
                if (fVar.f22447e0 != null) {
                    MimojiBgItem mimojiBgItem = (MimojiBgItem) this.f410c;
                    boolean zIsEmpty = TextUtils.isEmpty(mimojiBgItem.e);
                    Tc.v vVar = fVar.f22474s;
                    if (!zIsEmpty) {
                        InterfaceC1087o0.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.top.M(9));
                        nd.e eVar = fVar.f22447e0;
                        String strU = Jg.i.u(mimojiBgItem.e);
                        eVar.getClass();
                        FUSceneKit.getInstance().executeGLAction(new nd.c(eVar, strU), false);
                        vVar.i(mimojiBgItem, 2);
                        String str = mimojiBgItem.e;
                        String strSubstring = str.substring(str.lastIndexOf(File.separator));
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_mimoji_click";
                        Ib.g gVar2 = new Ib.g();
                        gVar2.f3742a = new LinkedHashMap();
                        gVar2.b = new LinkedHashMap();
                        gVar2.e = new LinkedHashMap();
                        iVar.b = gVar2;
                        S.l(iVar, "attr_mimoji_type", strSubstring, "attr_operate_state", "mimoji_change_background");
                    } else {
                        fVar.f22447e0.c();
                        vVar.i(null, 2);
                        vVar.f8616q = false;
                    }
                } else {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "onBgSelect glBusiness is not initialize", new Object[0]);
                }
                break;
        }
    }
}
