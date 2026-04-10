package com.android.camera2.compat.theme.custom.cv.widget;

import A3.F1;
import L0.C0920l;
import P0.d;
import P5.C0998h;
import V3.B;
import V3.InterfaceC1086o;
import Z.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import b0.C1284B;
import b0.C1297f0;
import b0.C1302i;
import b0.C1329w;
import b0.F;
import b0.O;
import b0.V;
import b0.b1;
import c0.C1411c;
import c1.f;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.j;
import com.android.camera.data.data.m;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import defpackage.C0491;
import defpackage.C0529;
import e0.q;
import f0.C2292E;
import f0.L;
import f0.T;
import f0.Y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class MiuiWidgetUtil {
    private static final String CVLENS_35MM = "lens_35mm";
    private static final String CVLENS_50MM = "lens_50mm";
    private static final String CVLENS_75MM = "lens_75mm";
    private static final String CVLENS_90MM = "lens_90mm";
    private static final String CVLENS_NONE = "lens_none";
    private static final String DEFAULT_WIDGET = "defaultLayoutInPA";
    private static final String FILTER_LBWHC = "filter_LBWHC";
    private static final String FILTER_LBWNAT = "filter_LBWNAT";
    private static final String FILTER_LNAT = "filter_LNAT";
    private static final String FILTER_LVIV = "filter_LVIV";
    private static final String TAG = "MiuiWidgetUtil";

    private static int checkMasterFilterId(ArrayList<d> arrayList, int i10) {
        for (d dVar : arrayList) {
            if (dVar.f6483c == i10) {
                return dVar.f6486h;
            }
        }
        return 0;
    }

    private static int checkNameResId(ArrayList<d> arrayList, int i10) {
        for (d dVar : arrayList) {
            if (dVar.f6483c == i10) {
                return dVar.a();
            }
        }
        return 0;
    }

    private static void initFilterComponent(int i10, ArrayList<d> arrayList) {
        q qVarF = a.f();
        int iB = qVarF.B(qVarF.f21573r);
        List<Integer> list = C1284B.e;
        L l8 = (L) a.a().v(C1284B.class);
        l8.k(arrayList, i10, iB);
        l8.l(iB, false);
    }

    private static boolean is75mmLensSupported() {
        HashMap<Integer, Float> mapH = C0998h.h();
        return mapH != null && mapH.getOrDefault(5, Float.valueOf(0.0f)).floatValue() > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setWidgetCameraMasterFilter$0(int i10, AtomicBoolean atomicBoolean, B b) {
        b.J8(i10);
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setWidgetCameraMasterFilter$1(AtomicBoolean atomicBoolean, Intent intent, B b) {
        if (atomicBoolean.get()) {
            intent.removeExtra("android.intent.extra.CAMERA_MASTER_FILTER_MODE");
            intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
            intent.removeExtra("com.android.systemui.camera_launch_source");
            intent.setAction("android.intent.action.MAIN");
            a.i().f21941h = false;
            atomicBoolean.set(false);
        }
    }

    private static void mutexByCclockWidget(int i10) {
        C1297f0 c1297f0 = (C1297f0) a.a().v(C1297f0.class);
        String persistValue = c1297f0.getPersistValue(i10);
        C1302i c1302i = (C1302i) a.a().v(C1302i.class);
        ArrayList arrayList = c1302i.f11292g;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (!c1302i.f11292g.contains(Integer.valueOf(b1.e(persistValue)))) {
                c1297f0.reset(i10);
            }
        } else if (persistValue.equals("8,60") || persistValue.equals("8,120") || persistValue.equals("3001")) {
            c1297f0.reset(i10);
        }
        T t10 = (T) a.i().v(Y.class);
        if (t10.isSwitchOn(i10)) {
            t10.h(i10);
            c1297f0.reset(i10);
        }
        if (v.P(i10)) {
            v.v0(i10, false);
            c1297f0.reset(i10);
        }
        v.u0(i10, false);
    }

    private static void mutexByCvLensWidget(String str) {
        if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
            q qVarF = a.f();
            int iB = qVarF.B(qVarF.f21573r);
            O o10 = (O) a.a().v(O.class);
            o10.getClass();
            o10.setComponentValue(iB, c.VALUE_OFF);
        }
        j.j0(171, false);
        if (m.a() <= 2) {
            ((L) a.i().v(L.class)).reset(171);
            ((C2292E) a.i().v(C2292E.class)).reset(171);
        }
    }

    private static void mutexByMasterFilterWidget(int i10) {
        ((T) a.i().v(Y.class)).h(i10);
        if (v.P(i10)) {
            v.v0(i10, false);
        }
        F f10 = (F) a.a().v(F.class);
        if (f10.isEmpty() || f10.p(162)) {
            return;
        }
        f10.setComponentValue(162, "off");
        f10.t(162, true);
    }

    public static void setCameraWidget(PackageManager packageManager, Context context) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.Q4() && !C3594c.f29867m) {
            Log.d(TAG, "getCvLensVersion: " + m.a(), new Object[0]);
            if (m.a() < 2 || !is75mmLensSupported()) {
                packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLensWidgetProvider.class), 1, 1);
                packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLens2WidgetProvider.class), 2, 1);
            } else {
                packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLensWidgetProvider.class), 2, 1);
                packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLens2WidgetProvider.class), 1, 1);
            }
        } else {
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraFiltersWidgetProvider.class), 2, 1);
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLensWidgetProvider.class), 2, 1);
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraLens2WidgetProvider.class), 2, 1);
        }
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if ((c0491 instanceof C0529) && !C3594c.f29867m) {
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraRedCaptureWidgetProvider.class), 1, 1);
            packageManager.setComponentEnabledSetting(new ComponentName(context, (Class<?>) CameraRedVideoWidgetProvider.class), 1, 1);
        }
        try {
            updateDefaultWidget(context, packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "package with the given name cannot be found: " + e, new Object[0]);
        }
    }

    private static void setWidgetCameraCcLock(Intent intent) {
        ((C1302i) a.a().v(C1302i.class)).l(true);
        ((C1411c) a.a().v(C1411c.class)).n(false);
        j.A0(162, false);
        mutexByCclockWidget(162);
        intent.removeExtra("android.intent.extra.CAMERA_CC_LOCK");
        intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
        intent.removeExtra("com.android.systemui.camera_launch_source");
        intent.setAction("android.intent.action.MAIN");
        a.i().f21941h = false;
    }

    private static void setWidgetCameraCvType(Intent intent) {
        C1329w c1329w = (C1329w) a.a().v(C1329w.class);
        c1329w.f11324c = true;
        c1329w.setComponentValue(171, SessionDescription.SUPPORTED_SDP_VERSION);
        intent.removeExtra("android.intent.extra.CAMERA_CV_TYPE");
        intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
        intent.removeExtra("com.android.systemui.camera_launch_source");
        intent.setAction("android.intent.action.MAIN");
        a.i().f21941h = false;
    }

    private static void setWidgetCameraFilter(String str, Intent intent) {
        int i10;
        int i11 = 10;
        int i12 = 2;
        if (str != null) {
            switch (str) {
                case "filter_LBWHC":
                    i10 = R.string.fbu;
                    break;
                case "filter_LBWNAT":
                    i10 = R.string.fbv;
                    break;
                case "filter_LNAT":
                    i10 = R.string.fbp;
                    break;
                case "filter_LVIV":
                    i10 = R.string.fbr;
                    break;
                default:
                    i10 = 0;
                    break;
            }
            ArrayList<d> arrayListO = EffectController.q().o(10);
            int iCheckNameResId = checkNameResId(arrayListO, i10);
            if (iCheckNameResId != 0) {
                initFilterComponent(10, arrayListO);
                B.impl().ifPresent(new f(iCheckNameResId, i12));
                InterfaceC1086o.impl().ifPresent(new Vc.a(i11));
                G4.a.e("camera_call", "filter.widget", "click", "none");
            }
            intent.removeExtra("android.intent.extra.CAMERA_FILTER_MODE");
            intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
            intent.removeExtra("com.android.systemui.camera_launch_source");
            intent.setAction("android.intent.action.MAIN");
            a.i().f21941h = false;
        }
    }

    private static void setWidgetCameraLens(String str, Intent intent) {
        String str2;
        if (str != null && C0998h.J1()) {
            switch (str) {
                case "lens_35mm":
                    str2 = ExifInterface.GPS_MEASUREMENT_3D;
                    break;
                case "lens_50mm":
                    str2 = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                    break;
                case "lens_75mm":
                    str2 = "4";
                    break;
                case "lens_90mm":
                    str2 = ExifInterface.GPS_MEASUREMENT_2D;
                    break;
                default:
                    str2 = SessionDescription.SUPPORTED_SDP_VERSION;
                    break;
            }
            v.p0(str2);
            mutexByCvLensWidget(str2);
            G4.a.e("camera_call", "lens.widget", "click", "none");
        }
        intent.removeExtra("android.intent.extra.CAMERA_LENS_MODE");
        intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
        intent.removeExtra("com.android.systemui.camera_launch_source");
        intent.setAction("android.intent.action.MAIN");
        a.i().f21941h = false;
    }

    private static void setWidgetCameraMasterFilter(String str, Intent intent) {
        str.getClass();
        int iCheckMasterFilterId = checkMasterFilterId(EffectController.q().o(12), !str.equals("master_red") ? !str.equals("master_green") ? 0 : R.string.f_o : R.string.f_l);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (iCheckMasterFilterId != 0) {
            mutexByMasterFilterWidget(162);
            B.impl().ifPresent(new F1(iCheckMasterFilterId, atomicBoolean));
            InterfaceC1086o.impl().ifPresent(new Vc.a(10));
        }
        B.impl().ifPresent(new C0920l(5, atomicBoolean, intent));
    }

    public static void setWidgetIntentInfo(Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.CAMERA_FILTER_MODE");
        String stringExtra2 = intent.getStringExtra("android.intent.extra.CAMERA_LENS_MODE");
        String stringExtra3 = intent.getStringExtra("android.intent.extra.CAMERA_PRO_STYLE_MODE");
        String stringExtra4 = intent.getStringExtra("android.intent.extra.CAMERA_CV_TYPE");
        String stringExtra5 = intent.getStringExtra("android.intent.extra.CAMERA_CC_LOCK");
        String stringExtra6 = intent.getStringExtra("android.intent.extra.CAMERA_MASTER_FILTER_MODE");
        if (!TextUtils.isEmpty(stringExtra)) {
            setWidgetCameraFilter(stringExtra, intent);
            return;
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            setWidgetCameraLens(stringExtra2, intent);
            return;
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            setWidgetProStyleMode(intent);
            return;
        }
        if (!TextUtils.isEmpty(stringExtra4)) {
            setWidgetCameraCvType(intent);
        } else if (!TextUtils.isEmpty(stringExtra5)) {
            setWidgetCameraCcLock(intent);
        } else {
            if (TextUtils.isEmpty(stringExtra6)) {
                return;
            }
            setWidgetCameraMasterFilter(stringExtra6, intent);
        }
    }

    private static void setWidgetProStyleMode(Intent intent) {
        ((V) a.a().v(V.class)).setComponentValue(167, "JPEG");
        a.i().f21942i = SessionDescription.SUPPORTED_SDP_VERSION;
        intent.removeExtra("android.intent.extra.CAMERA_PRO_STYLE_MODE");
        intent.removeExtra("android.intent.extra.USE_REAR_CAMERA");
        intent.removeExtra("com.android.systemui.camera_launch_source");
        intent.setAction("android.intent.action.MAIN");
        a.i().f21941h = false;
    }

    @JacocoForceIgnore
    private static void updateDefaultWidget(Context context, PackageManager packageManager) throws PackageManager.NameNotFoundException {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0529) || C3594c.f29867m) {
            packageManager.getReceiverInfo(new ComponentName(context, (Class<?>) CameraRedCaptureWidgetProvider.class), 128).metaData.putBoolean(DEFAULT_WIDGET, false);
            packageManager.getReceiverInfo(new ComponentName(context, (Class<?>) CameraRedVideoWidgetProvider.class), 128).metaData.putBoolean(DEFAULT_WIDGET, false);
            if (!c3593b.e.Q4() || C3594c.f29867m) {
                return;
            }
            packageManager.getReceiverInfo(new ComponentName(context, (Class<?>) CameraFiltersWidgetProvider.class), 128).metaData.putBoolean(DEFAULT_WIDGET, true);
            if (m.a() < 2 || !is75mmLensSupported()) {
                packageManager.getReceiverInfo(new ComponentName(context, (Class<?>) CameraLensWidgetProvider.class), 128).metaData.putBoolean(DEFAULT_WIDGET, true);
            } else {
                packageManager.getReceiverInfo(new ComponentName(context, (Class<?>) CameraLens2WidgetProvider.class), 128).metaData.putBoolean(DEFAULT_WIDGET, true);
            }
        }
    }
}
