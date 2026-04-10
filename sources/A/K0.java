package A;

import Eg.C0833f;
import F1.C0863b;
import L0.C0929v;
import L0.InterfaceC0915g;
import P5.C0998h;
import V3.InterfaceC1077j0;
import V3.InterfaceC1095t;
import V3.InterfaceC1108z0;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import androidx.view.Observer;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;
import com.android.camera.log.Log;
import com.android.camera.module.AmbilightModule;
import com.android.camera.module.BaseModule;
import com.android.camera.module.CloneModule;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.top.C1624n0;
import com.android.camera2.compat.theme.custom.mm.top.C1643x0;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarLayout;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview;
import h2.C2680g;
import java.io.File;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import miuix.appcompat.app.AlertDialog;
import n9.C3012E;
import n9.C3013F;
import o3.C3084g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89a;
    public final /* synthetic */ Object b;

    public /* synthetic */ K0(Object obj, int i10) {
        this.f89a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0266  */
    /* JADX WARN: Type inference failed for: r4v17, types: [We.f, java.lang.Object] */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z4;
        boolean z7;
        int i10 = 1;
        Object obj2 = this.b;
        switch (this.f89a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) obj2;
                camera.getClass();
                WeakReference weakReference = new WeakReference(camera);
                Float fU = C0998h.u(((com.android.camera.module.J) obj).getCameraManager().getCapabilities());
                Activity activity = (Activity) weakReference.get();
                WeakReference weakReference2 = new WeakReference(activity.getApplicationContext());
                if (activity.isFinishing() || activity.isDestroyed() || !(activity instanceof LifecycleOwner)) {
                    return;
                }
                LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
                Context context = (Context) weakReference2.get();
                L9.p pVar = new L9.p(weakReference, camera.f12015y0);
                AtomicBoolean atomicBoolean2 = L9.i.d;
                if (atomicBoolean2.get()) {
                    return;
                }
                C3012E c3012e = C3012E.f26691a;
                if (C3012E.g() == null || !C3012E.g().equals(new SimpleDateFormat("yyyy-MM-dd").format(new Date()))) {
                    C3012E.p(0);
                    C3012E.o(false);
                    C3012E.m(System.currentTimeMillis() - 3600000);
                    z4 = false;
                } else {
                    C3012E.f26699l.a();
                    SharedPreferences sharedPreferences = C3012E.f26693f.f26705a;
                    if (sharedPreferences == null) {
                        kotlin.jvm.internal.l.n("pref");
                        throw null;
                    }
                    z4 = sharedPreferences.getBoolean("watermark_sync_done", false);
                }
                if (z4) {
                    return;
                }
                C3012E.a aVar = C3012E.f26699l;
                aVar.a();
                C3013F c3013f = C3012E.f26693f;
                SharedPreferences sharedPreferences2 = c3013f.f26705a;
                if (sharedPreferences2 == null) {
                    kotlin.jvm.internal.l.n("pref");
                    throw null;
                }
                if (sharedPreferences2.getInt("watermark_sync_times", 0) < 3) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    aVar.a();
                    SharedPreferences sharedPreferences3 = c3013f.f26705a;
                    if (sharedPreferences3 == null) {
                        kotlin.jvm.internal.l.n("pref");
                        throw null;
                    }
                    z7 = jCurrentTimeMillis - sharedPreferences3.getLong("watermark_last_sync_time", 0L) >= 3600000;
                }
                if (z7) {
                    File file = new File(context.getExternalFilesDir(null), "watermarks/");
                    L9.i.f4838g = Boolean.valueOf(file.exists() && file.isDirectory());
                    if (L9.i.c(context, "watermarks/", "")) {
                        ?? r42 = J9.n.f4063c;
                        J9.n nVar = (J9.n) r42.getValue();
                        float fFloatValue = fU.floatValue();
                        nVar.getClass();
                        C0833f.b(Eg.G.a(Eg.X.f2441a), null, new J9.m(nVar, fFloatValue, null), 3);
                        atomicBoolean2.set(true);
                        Log.d("CloudWmUtils", "requestCloudWatermarks: ", new Object[0]);
                        final L9.h hVar = new L9.h(context, pVar);
                        Log.d("CloudWmUtils", "downloadAll: ", new Object[0]);
                        final ArrayList arrayList = new ArrayList();
                        ((J9.n) r42.getValue()).b.observe(lifecycleOwner, new Observer() { // from class: L9.a
                            @Override // androidx.view.Observer
                            public final void onChanged(Object obj3) {
                                Log.d("CloudWmUtils", "downloadWatermarkInfo: ", new Object[0]);
                                ArrayList arrayList2 = arrayList;
                                ((List) obj3).forEach(new c(0, arrayList2));
                                hVar.a(arrayList2);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            case 1:
                V3.c1 c1Var = (V3.c1) obj;
                A3.Q0 q02 = (A3.Q0) obj2;
                q02.getClass();
                if (Z.a.f().g("pref_camcorder_tip_4k_60fps_max_video_duration_shown", true)) {
                    P.i("pref_camcorder_tip_4k_60fps_max_video_duration_shown", false);
                    c1Var.alertRecommendDescTip("4k60fps_desc", 0, q02.f565a.getString(R.string.f4t, new Object[]{8}));
                    return;
                }
                return;
            case 2:
                Be.k kVar = (Be.k) obj2;
                kVar.getClass();
                ((Me.t) obj).b(kVar);
                return;
            case 3:
                ((InterfaceC0915g) obj).m(((C0929v) obj2).b, false);
                return;
            case 4:
                ((X3.f) obj).Dh(((f0.f0) obj2).e);
                return;
            case 5:
                ((R3.i) obj2).f8150c.getClass();
                ((InterfaceC1095t) obj).notifySpecifyDataSetChange(O9.f.pref_manual_exposure_title_abbr);
                return;
            case 6:
                ((InterfaceC1108z0) obj).ub(163, ((FragmentDocPreview) obj2).getString(Sa.h.module_name_capture));
                return;
            case 7:
                FragmentZoomPanel.Ac((FragmentZoomPanel) obj2, (BaseModule) obj);
                return;
            case 8:
                FragmentZoomToggle.Ac((FragmentZoomToggle) obj2, (BaseModule) obj);
                return;
            case 9:
                ((K2.d) obj2).invoke(obj);
                return;
            case 10:
                FragmentFastMotionPro fragmentFastMotionPro = (FragmentFastMotionPro) obj2;
                AlertDialog alertDialogO7 = ((V3.B) obj).O7(fragmentFastMotionPro.getContext());
                fragmentFastMotionPro.f14160h = alertDialogO7;
                alertDialogO7.setOnDismissListener(new V1.w(fragmentFastMotionPro, i10));
                return;
            case 11:
                ((V2.c) obj2).invoke(obj);
                return;
            case 12:
                ((InterfaceC1077j0) obj2).zf();
                return;
            case 13:
                ((AmbilightModule) obj2).lambda$startAmbilightShooting$4((V3.c1) obj);
                return;
            case 14:
                ((CloneModule) obj2).lambda$onPhotoResult$7((V3.A) obj);
                return;
            case 15:
                ((FilmDreamModule) obj2).lambda$onReviewCancelClicked$4((FragmentActivity) obj);
                return;
            case 16:
                SuperMoonModule.lambda$onShutterButtonClick$6((v9.g) obj2, (V3.c1) obj);
                return;
            case 17:
                ((TimeFreezeModule) obj2).lambda$startFenShenCam$1((V3.A) obj);
                return;
            case 18:
                ((AtomicInteger) obj2).set(((V3.e1) obj).getDeviceDegree());
                return;
            case 19:
                boolean z10 = DragLayout.f16062r;
                DragLayout dragLayout = (DragLayout) obj2;
                dragLayout.getClass();
                ((g5.d) obj).T6(new RunnableC0532a0(dragLayout, 20));
                return;
            case 20:
                ((C0863b) obj2).invoke(obj);
                return;
            case 21:
                ((V3.e1) obj).updateConfigItem((int[]) obj2);
                return;
            case 22:
                ((O1.u) obj2).invoke(obj);
                return;
            case 23:
                ((C1643x0) obj2).invoke(obj);
                return;
            case 24:
                ((N2.d) obj2).invoke(obj);
                return;
            case 25:
                ((C1624n0) obj2).invoke(obj);
                return;
            case 26:
                ((ExtraTopBarLayout) obj2).lambda$initView$0((IExtraTopBarLayout) obj);
                return;
            case 27:
                ((Rc.j) obj).p((ContentValues) obj2);
                return;
            case 28:
                ((d3.m) obj).fh((Camera.d) obj2);
                return;
            default:
                C2680g.a aVar2 = (C2680g.a) obj;
                if (aVar2.f22312a > 0) {
                    C3084g c3084g = aVar2.b;
                    o3.q qVar = c3084g.f27071i;
                    if (qVar instanceof h2.h) {
                        int i11 = com.android.camera.module.L.f15593a;
                        com.android.camera.data.data.c cVar = ((h2.h) qVar).b;
                        if (cVar != null ? cVar.isSwitchOn(i11) : false) {
                            ((List) ((HashMap) obj2).computeIfAbsent(Integer.valueOf(c3084g.b), new A3.U(16))).add(c3084g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
