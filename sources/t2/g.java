package t2;

import S3.g;
import V3.M0;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.view.Display;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.core.hardware.display.DisplayManagerCompat;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.xiaomi.camera.basic.Global;
import j6.C2796a;
import m.C2933e;
import m.C2938j;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f28492a;
    public i b;

    public static class a implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f28493a;

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            i iVar = this.f28493a;
            Log.d(iVar.f28494a, "cancelAnimation", new Object[0]);
            C2938j c2938j = iVar.e;
            if (c2938j != null) {
                c2938j.f23930g.clear();
                c2938j.f23928c.cancel();
            }
            ValueAnimator valueAnimator = iVar.f28497g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
    }

    public g(ActivityBase activityBase) {
        this.f28492a = activityBase;
        F0.g.c().getClass();
        if (C3299k.b()) {
            F0.g.e(1, "init");
        } else {
            F0.g.e(0, "init");
        }
    }

    @Override // V3.M0
    public final void I9(int i10, J j10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() && (this.b instanceof d)) {
            j10.getUserEventMgr().updatePreferenceInWorkThread(146);
            if (Q1.e.c().d()) {
                ((d) this.b).h(i10);
            }
        }
    }

    @Override // V3.M0
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void P7() {
        if (this.b != null) {
            Log.d("PresentationSelfie", "cancel " + this.b + ", caller: " + DumpTrace.getCallers(5), new Object[0]);
            this.b.cancel();
            this.b = null;
        }
    }

    @Override // V3.M0
    public final void S3(int i10) {
        LinearLayout linearLayout;
        F0.g.c().b = i10;
        i iVar = this.b;
        if (iVar != null) {
            iVar.getClass();
            if (Q1.e.c().d() && (linearLayout = iVar.f28496f) != null) {
                linearLayout.setRotation(i10);
            }
        }
    }

    @Override // V3.M0
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final i b5() {
        Display presentationDisplay;
        i iVar;
        if (this.b == null) {
            ActivityBase activityBase = this.f28492a;
            Display[] displays = ((DisplayManager) activityBase.getSystemService("display")).getDisplays(DisplayManagerCompat.DISPLAY_CATEGORY_PRESENTATION);
            if (displays.length > 0) {
                presentationDisplay = displays[0];
            } else {
                MediaRouter.RouteInfo selectedRoute = ((MediaRouter) activityBase.getSystemService("media_router")).getSelectedRoute(2);
                presentationDisplay = (selectedRoute == null || selectedRoute.getPresentationDisplay() == null) ? C2796a.a(activityBase)[1] : selectedRoute.getPresentationDisplay();
            }
            if (presentationDisplay == null) {
                throw new IllegalArgumentException("Can't find presentation display.");
            }
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.c()) {
                d dVar = new d(activityBase, presentationDisplay);
                dVar.f28481W = 0;
                WindowManager.LayoutParams attributes = dVar.getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                dVar.getWindow().setAttributes(attributes);
                C2938j c2938j = new C2938j();
                dVar.f28484x = c2938j;
                c2938j.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flip_selfie).f23988a);
                C2938j c2938j2 = new C2938j();
                dVar.f28499i = c2938j2;
                c2938j2.i(C2933e.d(Global.getApplication().getApplicationContext(), R.raw.flip_arrow).f23988a);
                iVar = dVar;
            } else {
                iVar = new i(activityBase, presentationDisplay);
            }
            a aVar = new a();
            aVar.f28493a = iVar;
            iVar.setOnCancelListener(aVar);
            this.b = iVar;
        }
        this.b.show();
        this.b.e();
        Log.d("PresentationSelfie", "show " + this.b + ", caller: " + DumpTrace.getCallers(5), new Object[0]);
        return this.b;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(M0.class, this);
        F0.g gVarC = F0.g.c();
        gVarC.getClass();
        Q1.e.c().f7980a.c(gVarC);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(M0.class, this);
        F0.g gVarC = F0.g.c();
        gVarC.getClass();
        Q1.e.c().f7980a.d(gVarC);
    }
}
