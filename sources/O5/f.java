package O5;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.android.camera.log.Log;
import com.android.camera.ui.CameraRootView;
import com.google.firebase.installations.FirebaseInstallations;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5993a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5994c;

    public /* synthetic */ f(Object obj, boolean z4, int i10) {
        this.f5993a = i10;
        this.f5994c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = this.b;
        Object obj = this.f5994c;
        int i10 = 0;
        switch (this.f5993a) {
            case 0:
                k kVar = (k) obj;
                if (kVar.f6013q.getParent() == null) {
                    Log.d("ZoomMap", "addPipWindowTextureViewIfNeeded", new Object[0]);
                    kVar.f6013q.setTranslationX(0.0f);
                    kVar.f6013q.setTranslationY(0.0f);
                    Rect rectB = kVar.f6018v.b();
                    WeakReference<Activity> weakReferenceB = u9.a.b();
                    if (weakReferenceB == null || weakReferenceB.get() == null) {
                        Log.d("ZoomMap", "addPipWindowTextureViewIfNeeded -> activityBase is null, then return.", new Object[0]);
                    } else {
                        CameraRootView cameraRootView = (CameraRootView) weakReferenceB.get().findViewById(Ba.c.camera_app_root);
                        if (cameraRootView == null) {
                            Log.w("ZoomMap", "addPipWindowTextureViewIfNeeded rootView is null", new Object[0]);
                        } else {
                            FrameLayout frameLayout = (FrameLayout) cameraRootView.findViewById(Ba.c.zoom_map_content);
                            if (frameLayout != null) {
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rectB.width(), rectB.height());
                                layoutParams.setMargins(rectB.left, rectB.top, 0, 0);
                                frameLayout.addView(kVar.f6013q, 0, layoutParams);
                            }
                            kVar.f();
                        }
                    }
                }
                if (!z4) {
                    Log.d("ZoomMap", "animatorOutMapView", new Object[0]);
                    AnimatorSet animatorSet = kVar.f6020x;
                    if (animatorSet != null) {
                        animatorSet.end();
                        kVar.f6020x = null;
                    }
                    ObjectAnimator duration = ObjectAnimator.ofFloat(kVar.f6013q, "scaleX", 1.0f, 0.8f).setDuration(200L);
                    duration.setInterpolator(new Ui.g());
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(kVar.f6013q, "scaleY", 1.0f, 0.8f).setDuration(200L);
                    duration2.setInterpolator(new Ui.g());
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(kVar.f6013q, "alpha", 1.0f, 0.0f).setDuration(100L);
                    duration3.setInterpolator(new Ui.g());
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(duration, duration2, duration3);
                    animatorSet2.addListener(new j(kVar, i10));
                    animatorSet2.start();
                    kVar.f6020x = animatorSet2;
                } else {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_zoom_map";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("value_zoom_map_show_window", "attr_operate_state");
                    iVar.d();
                    kVar.f6013q.d();
                    Log.d("ZoomMap", "animatorInMapView", new Object[0]);
                    AnimatorSet animatorSet3 = kVar.f6020x;
                    if (animatorSet3 != null) {
                        animatorSet3.end();
                        kVar.f6020x = null;
                    }
                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(kVar.f6013q, "scaleX", 0.8f, 1.0f).setDuration(200L);
                    duration4.setInterpolator(new Ui.g());
                    ObjectAnimator duration5 = ObjectAnimator.ofFloat(kVar.f6013q, "scaleY", 0.8f, 1.0f).setDuration(200L);
                    duration5.setInterpolator(new Ui.g());
                    ObjectAnimator duration6 = ObjectAnimator.ofFloat(kVar.f6013q, "alpha", 0.0f, 1.0f).setDuration(200L);
                    duration6.setInterpolator(new Ui.g());
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(duration4, duration5, duration6);
                    animatorSet4.addListener(new i(kVar));
                    animatorSet4.start();
                    kVar.f6020x = animatorSet4;
                }
                break;
            default:
                ((FirebaseInstallations) obj).lambda$doRegistrationOrRefresh$3(z4);
                break;
        }
    }
}
