package b0;

import A.C0591m;
import A.C0592m0;
import A.C0644w3;
import A.C0655z;
import A.H2;
import A.N2;
import A.P1;
import A.W1;
import A3.C0690h1;
import A3.C0693i0;
import A3.C0713o;
import A3.C0736w;
import A3.C0739x;
import A3.C0740x0;
import A3.C0741x1;
import A3.C0745z;
import I2.C0885b;
import android.text.TextUtils;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.log.Log;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import f0.C2291D;
import f0.C2308j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import n9.C3012E;
import org.apache.poi.hssf.record.UnknownRecord;

/* JADX INFO: renamed from: b0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1327v extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1327v(W0 dataItemConfig) {
        super(dataItemConfig);
        kotlin.jvm.internal.l.f(dataItemConfig, "dataItemConfig");
    }

    public static We.s A(List list, C1327v c1327v, C1293d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "209";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.ultra_pixel_name;
        list.add(dVar);
        Log.d(c1327v.TAG, "addUltraPixelItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s g(List list, C1327v c1327v, C1329w it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "190";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.config_name_photography_style;
        list.add(dVar);
        Log.d(c1327v.TAG, "addCvTypeItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s h(List list, C1327v c1327v, K it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "214";
        dVar.f12793c = it.getSelectedTopMenuDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_camera_autoexposure_title;
        list.add(dVar);
        Log.d(c1327v.TAG, "addMeterItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s i(List list, C1327v c1327v, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "173";
        dVar.f12793c = it.e.getSelectedTopMenuDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.config_name_quality;
        list.add(dVar);
        Log.d(c1327v.TAG, "addVideoSubQualityItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s j(List list, C1327v c1327v, L it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "149";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_camera_predictive_shutter_title;
        dVar.f12796h = it.g();
        list.add(dVar);
        Log.d(c1327v.TAG, "addMotionCaptureItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s k(C1327v c1327v, List list, f0.o0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zIsSwitchOn = it.isSwitchOn(c1327v.mCurrentMode);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "211";
        dVar.f12793c = O9.c.ic_top_config_video_prompter;
        dVar.f12799k = O9.f.pref_video_prompter;
        dVar.f12796h = c4.i.f11670a.v(zIsSwitchOn);
        list.add(dVar);
        Log.d(c1327v.TAG, "addVideoPrompterItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s l(List list, C1327v c1327v, C1297f0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "174";
        dVar.f12793c = it.f11284f.getSelectedTopMenuDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.config_name_video_quality;
        list.add(dVar);
        Log.d(c1327v.TAG, "addVideoSubFpsItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s m(List list, C1327v c1327v, f0.Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "521";
        dVar.f12793c = O9.c.ic_top_config_macro;
        dVar.f12799k = O9.f.macro_mode;
        dVar.f12796h = c4.i.f11670a.c(it.isSwitchOn(c1327v.mCurrentMode));
        list.add(dVar);
        Log.d(c1327v.TAG, "addNewMacroModeItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s n(List list, C1327v c1327v, C2291D it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "165";
        dVar.f12793c = it.getSelectedTopMenuDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.config_name_super_eis;
        list.add(dVar);
        Log.d(c1327v.TAG, "addSuperEisProItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s o(List list, C1327v c1327v, C2308j it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "3392";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.aperture_adjust_title;
        list.add(dVar);
        Log.d(c1327v.TAG, "addApertureItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s p(C1327v c1327v, List list, G it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zIsSwitchOn = it.isSwitchOn(c1327v.mCurrentMode);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "206";
        c4.j jVar = c4.i.f11670a;
        dVar.f12793c = jVar.L(zIsSwitchOn);
        dVar.f12799k = O9.f.pref_retain_live_shot;
        dVar.f12796h = jVar.f(zIsSwitchOn, false);
        list.add(dVar);
        Log.d(c1327v.TAG, "addLiveShotItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s q(List list, C1327v c1327v, Z it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "213";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_video_quality_title;
        list.add(dVar);
        Log.d(c1327v.TAG, "addSlowMotionQualityItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s r(C1327v c1327v, List list, d0.d it) {
        kotlin.jvm.internal.l.f(it, "it");
        boolean zEquals = com.android.camera.data.data.c.VALUE_ON.equals(it.getComponentValue(c1327v.mCurrentMode));
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "170";
        dVar.f12793c = O9.c.ic_top_config_timer_burst;
        dVar.f12799k = O9.f.timer_burst;
        dVar.f12796h = c4.i.f11670a.d(zEquals);
        list.add(dVar);
        Log.d(c1327v.TAG, "addTimerBurstItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s s(C1327v c1327v, List list, F it) {
        kotlin.jvm.internal.l.f(it, "it");
        String componentValue = it.getComponentValue(c1327v.mCurrentMode);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "194";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_camera_hdr_title;
        dVar.f12796h = c4.i.f11670a.h0(componentValue);
        list.add(dVar);
        Log.d(c1327v.TAG, "addHdrItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s t(List list, C1327v c1327v, Y it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "204";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_camera_video_fps_title_abbr;
        list.add(dVar);
        Log.d(c1327v.TAG, "addSlowMotionFpsItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s u(List list, C1327v c1327v, V it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "237";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = O9.f.pref_camera_picture_format_title;
        list.add(dVar);
        Log.d(c1327v.TAG, "addRawItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s v(List list, C1327v c1327v, f0.d0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "212";
        dVar.f12793c = it.D(c1327v.mCurrentMode);
        dVar.f12802n = Global.getContext().getString(it.f21805i != 5 ? O9.f.accessibility_beauty_function_panel_on : O9.f.accessibility_filter_open_panel);
        list.add(dVar);
        Log.d(c1327v.TAG, "addShineItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s w(List list, C1327v c1327v, C1300h it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "239";
        dVar.f12793c = it.getSelectedTopMenuDrawable(c1327v.mCurrentMode);
        com.android.camera.data.data.d dVarH = it.h();
        dVar.f12799k = dVarH != null ? dVarH.f12799k : -1;
        list.add(dVar);
        Log.d(c1327v.TAG, "addBeautyModeItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s x(List list, C1327v c1327v, U it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "210";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = it.getValueDisplayString(c1327v.mCurrentMode);
        list.add(dVar);
        Log.d(c1327v.TAG, "addRatioItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s y(List list, C1327v c1327v, D it) {
        kotlin.jvm.internal.l.f(it, "it");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "193";
        dVar.f12793c = it.getValueSelectedDrawable(c1327v.mCurrentMode);
        dVar.f12799k = it.f11183g ? O9.f.config_name_front_flash : O9.f.config_name_flash;
        int i10 = c1327v.mCurrentMode;
        if (!it.f()) {
            String componentValue = it.getComponentValue(i10);
            if (it.f11183g) {
                c4.j jVar = c4.i.f11670a;
                componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION);
                jVar.getClass();
            } else {
                c4.j jVar2 = c4.i.f11670a;
                componentValue.equals(SessionDescription.SUPPORTED_SDP_VERSION);
                jVar2.getClass();
            }
        }
        dVar.f12796h = 0;
        list.add(dVar);
        Log.d(c1327v.TAG, "addFlashItem", new Object[0]);
        return We.s.f9920a;
    }

    public static We.s z(C1327v c1327v, List list, f0.l0 it) {
        kotlin.jvm.internal.l.f(it, "it");
        int valueSelectedDrawable = it.isSwitchOn(c1327v.mCurrentMode) ? it.getValueSelectedDrawable(c1327v.mCurrentMode) : c4.i.f11670a.T("-1");
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "226";
        dVar.f12793c = valueSelectedDrawable;
        dVar.f12799k = O9.f.pref_camera_delay_capture_title;
        list.add(dVar);
        Log.d(c1327v.TAG, "addTimerItem", new Object[0]);
        return We.s.f9920a;
    }

    public final boolean B(String str) {
        return this.mParentDataItem.e(str);
    }

    public final List<Integer> C(int i10) {
        String componentValue = getComponentValue(i10);
        Log.d(this.TAG, N2.g("getData value = ", componentValue), new Object[0]);
        kotlin.jvm.internal.l.c(componentValue);
        if (componentValue.length() == 0) {
            return Xe.w.f10168a;
        }
        Pattern patternCompile = Pattern.compile("[\\[\\]\\s]");
        kotlin.jvm.internal.l.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(componentValue).replaceAll("");
        kotlin.jvm.internal.l.e(strReplaceAll, "replaceAll(...)");
        List listH0 = Cg.p.h0(strReplaceAll, new String[]{ab.b}, 0, 6);
        ArrayList arrayList = new ArrayList(Xe.m.y(listH0, 10));
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) obj).intValue() != 176) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List<Integer> D(int i10) {
        List<Integer> listC = C(i10);
        if (listC.isEmpty()) {
            return Xe.w.f10168a;
        }
        if (listC.size() < 6) {
            return listC;
        }
        List<Integer> listSubList = listC.subList(0, 6);
        boolean zContains = listSubList.contains(197);
        List<Integer> list = listSubList;
        if (!zContains) {
            int size = listSubList.size();
            list = listSubList;
            if (size >= 3) {
                ArrayList arrayListT0 = Xe.u.t0(listSubList);
                arrayListT0.add(3, 197);
                list = arrayListT0;
            }
        }
        int size2 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                break;
            }
            if (list.get(i11).intValue() == 197) {
                int size3 = list.size();
                int i12 = (((size3 - 1) - i11) >> 1) + i11 + 1;
                for (int i13 = i11 + 1; i13 < i12; i13++) {
                    Collections.swap(list, i13, size3 - (i13 - i11));
                }
            } else {
                i11++;
            }
        }
        Log.d(this.TAG, "getTopBarData: " + list, new Object[0]);
        return list;
    }

    public final void E(List<Integer> data, boolean z4) {
        int i10;
        int iN;
        int i11 = 13;
        int i12 = 6;
        int i13 = 10;
        int i14 = 7;
        int i15 = 11;
        int i16 = 9;
        int i17 = 1;
        kotlin.jvm.internal.l.f(data, "data");
        Log.d(this.TAG, "initData: " + data, new Object[0]);
        if (this.mItems != null) {
            this.mItems.clear();
        } else {
            this.mItems = new ArrayList();
        }
        List<com.android.camera.data.data.d> mItems = this.mItems;
        kotlin.jvm.internal.l.e(mItems, "mItems");
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue == 162) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "162";
                dVar.f12793c = O9.c.ic_vector_new_config_gif_mm;
                dVar.f12799k = O9.f.mimoji_gif;
                mItems.add(dVar);
                Log.d(this.TAG, "addMimojiGifItem", new Object[0]);
            } else if (iIntValue != 163) {
                if (iIntValue == 173) {
                    i10 = i14;
                    Z.a.a().t(C1297f0.class).ifPresent(new C0591m(new C1308l(mItems, this), i15));
                } else if (iIntValue != 174) {
                    if (iIntValue == 193) {
                        Z.a.a().t(D.class).ifPresent(new A.T0(new C0885b(i17, mItems, this), i16));
                    } else if (iIntValue == 194) {
                        Z.a.a().t(F.class).ifPresent(new P1(new X2.g(i17, this, mItems), i15));
                    } else if (iIntValue == 265) {
                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                        dVar2.d = -1;
                        dVar2.e = -1;
                        dVar2.f12794f = -1;
                        dVar2.f12797i = -1;
                        dVar2.f12798j = -1;
                        dVar2.f12814z = 0;
                        dVar2.f12804p = "265";
                        dVar2.f12793c = O9.c.ic_vector_config_equip_street;
                        dVar2.f12799k = O9.f.top_config_equip_street;
                        mItems.add(dVar2);
                        Log.d(this.TAG, "addConfigEquipStreetItem", new Object[0]);
                    } else if (iIntValue == 266) {
                        boolean z7 = !TextUtils.equals(com.android.camera.data.data.o.u(), "custom_shutter_default");
                        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                        dVar3.d = -1;
                        dVar3.e = -1;
                        dVar3.f12794f = -1;
                        dVar3.f12797i = -1;
                        dVar3.f12798j = -1;
                        dVar3.f12814z = 0;
                        dVar3.f12804p = "266";
                        dVar3.f12793c = O9.c.ic_top_config_custom_shutter;
                        dVar3.f12799k = O9.f.pref_shutter_button_style;
                        dVar3.f12796h = c4.i.f11670a.r(z7);
                        mItems.add(dVar3);
                        Log.d(this.TAG, "addCustomShutterItem: ", new Object[0]);
                    } else if (iIntValue == 3392) {
                        Z.a.i().t(C2308j.class).ifPresent(new C0655z(new C1318q(1, mItems, this), 17));
                    } else if (iIntValue != 3393) {
                        switch (iIntValue) {
                            case 145:
                                com.android.camera.data.data.v.w();
                                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                                dVar4.d = -1;
                                dVar4.e = -1;
                                dVar4.f12794f = -1;
                                dVar4.f12797i = -1;
                                dVar4.f12798j = -1;
                                dVar4.f12814z = 0;
                                dVar4.f12804p = "145";
                                dVar4.f12793c = O9.c.ic_menu_cine_master;
                                dVar4.f12799k = O9.f.connect_view_title;
                                c4.i.f11670a.getClass();
                                dVar4.f12796h = 0;
                                mItems.add(dVar4);
                                Log.d(this.TAG, "addCineMasterPopupItem", new Object[0]);
                                break;
                            case 147:
                                com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                                dVar5.d = -1;
                                dVar5.e = -1;
                                dVar5.f12794f = -1;
                                dVar5.f12797i = -1;
                                dVar5.f12798j = -1;
                                dVar5.f12814z = 0;
                                dVar5.f12804p = "193";
                                dVar5.f12793c = O9.c.vector_drawable_friend_mode;
                                dVar5.f12799k = O9.f.function_friend_mode;
                                mItems.add(dVar5);
                                Log.d(this.TAG, "addFriendModeItem", new Object[0]);
                                break;
                            case 149:
                                Z.a.a().t(L.class).ifPresent(new C0693i0(new C1316p(0, mItems, this), 7));
                                break;
                            case 160:
                                boolean zC0 = com.android.camera.data.data.h.C0();
                                com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                                dVar6.f12793c = -1;
                                dVar6.d = -1;
                                dVar6.e = -1;
                                dVar6.f12794f = -1;
                                dVar6.f12797i = -1;
                                dVar6.f12798j = -1;
                                dVar6.f12799k = -1;
                                dVar6.f12814z = 0;
                                dVar6.f12804p = "160";
                                dVar6.f12793c = zC0 ? O9.c.ic_config_super_eis_on_mm : O9.c.ic_config_super_eis_off_mm;
                                dVar6.f12799k = O9.f.pref_camera_movie_solid_title;
                                dVar6.f12796h = c4.i.f11670a.C(zC0);
                                mItems.add(dVar6);
                                Log.d(this.TAG, "addEisItem", new Object[0]);
                                break;
                            case 165:
                                Z.a.i().t(C2291D.class).ifPresent(new C0591m(new C1323t(0, mItems, this), 12));
                                break;
                            case 170:
                                Z.a.g().t(d0.d.class).ifPresent(new C0745z(new C1310m(this, mItems), i13));
                                break;
                            case 176:
                                com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                                dVar7.f12793c = -1;
                                dVar7.d = -1;
                                dVar7.e = -1;
                                dVar7.f12794f = -1;
                                dVar7.f12797i = -1;
                                dVar7.f12798j = -1;
                                dVar7.f12799k = -1;
                                dVar7.f12814z = 0;
                                dVar7.f12804p = "176";
                                mItems.add(dVar7);
                                Log.d(this.TAG, "addInvalidItem", new Object[0]);
                                break;
                            case 178:
                                com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
                                dVar8.d = -1;
                                dVar8.e = -1;
                                dVar8.f12794f = -1;
                                dVar8.f12797i = -1;
                                dVar8.f12798j = -1;
                                dVar8.f12814z = 0;
                                dVar8.f12804p = "178";
                                dVar8.f12793c = O9.c.ic_vector_config_ai_audio_zoom_mm;
                                dVar8.f12799k = O9.f.pref_camera_rec_type_audio_zoom;
                                mItems.add(dVar8);
                                Log.d(this.TAG, "addAiAudioZoomItem", new Object[0]);
                                break;
                            case 182:
                                com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
                                dVar9.d = -1;
                                dVar9.e = -1;
                                dVar9.f12794f = -1;
                                dVar9.f12797i = -1;
                                dVar9.f12798j = -1;
                                dVar9.f12814z = 0;
                                dVar9.f12804p = "182";
                                dVar9.f12793c = O9.c.ic_vector_config_ai_audio_single_on_mm;
                                dVar9.f12799k = O9.f.pref_video_ai_audio_single;
                                mItems.add(dVar9);
                                Log.d(this.TAG, "addAiAudioSingleItem", new Object[0]);
                                break;
                            case 188:
                                Z.a.a().t(C1300h.class).ifPresent(new C0741x1(new Ng.c(1, mItems, this), 13));
                                break;
                            case 190:
                                Z.a.a().t(C1329w.class).ifPresent(new C0736w(new C1325u(0, mItems, this), i11));
                                break;
                            case 197:
                                com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
                                dVar10.f12793c = -1;
                                dVar10.d = -1;
                                dVar10.e = -1;
                                dVar10.f12794f = -1;
                                dVar10.f12797i = -1;
                                dVar10.f12798j = -1;
                                dVar10.f12799k = -1;
                                dVar10.f12814z = 0;
                                dVar10.f12804p = "197";
                                mItems.add(dVar10);
                                Log.d(this.TAG, "addMoreItem", new Object[0]);
                                break;
                            case 216:
                                com.android.camera.data.data.d dVar11 = new com.android.camera.data.data.d();
                                dVar11.f12793c = -1;
                                dVar11.d = -1;
                                dVar11.e = -1;
                                dVar11.f12794f = -1;
                                dVar11.f12797i = -1;
                                dVar11.f12798j = -1;
                                dVar11.f12799k = -1;
                                dVar11.f12814z = 0;
                                dVar11.f12804p = "216";
                                mItems.add(dVar11);
                                Log.d(this.TAG, "addBlankItem", new Object[0]);
                                break;
                            case 218:
                                boolean zP = com.android.camera.data.data.v.P(this.mCurrentMode);
                                com.android.camera.data.data.d dVar12 = new com.android.camera.data.data.d();
                                dVar12.d = -1;
                                dVar12.e = -1;
                                dVar12.f12794f = -1;
                                dVar12.f12797i = -1;
                                dVar12.f12798j = -1;
                                dVar12.f12814z = 0;
                                dVar12.f12804p = "218";
                                dVar12.f12793c = O9.c.ic_config_super_eis_on_top_mm;
                                dVar12.f12799k = O9.f.config_name_super_eis;
                                dVar12.f12796h = c4.i.f11670a.A(zP);
                                mItems.add(dVar12);
                                Log.d(this.TAG, "addSuperEisItem", new Object[0]);
                                break;
                            case 220:
                                Z.a.i().t(f0.h0.class).ifPresent(new A3.B(new r(1, mItems, this), i15));
                                break;
                            case 223:
                                C3012E c3012e = C3012E.f26691a;
                                boolean z10 = C3012E.f() && z4;
                                com.android.camera.data.data.d dVar13 = new com.android.camera.data.data.d();
                                dVar13.d = -1;
                                dVar13.e = -1;
                                dVar13.f12794f = -1;
                                dVar13.f12797i = -1;
                                dVar13.f12798j = -1;
                                dVar13.f12814z = 0;
                                dVar13.f12804p = "223";
                                dVar13.f12793c = O9.c.ic_watermark_top_cloud_config;
                                dVar13.f12799k = O9.f.pref_watermark_title;
                                dVar13.f12796h = c4.i.f11670a.K(z10);
                                mItems.add(dVar13);
                                Log.d(this.TAG, "addWatermarkItem", new Object[0]);
                                break;
                            case 226:
                                Z.a.i().t(f0.l0.class).ifPresent(new A.N0(new C1308l(this, mItems), 15));
                                break;
                            case 228:
                                Z.a.i().t(ComponentRunningTiltValue.class).ifPresent(new A.E0(new C1310m(mItems, this), i12));
                                break;
                            case 237:
                                Z.a.a().t(V.class).ifPresent(new A.K0(new K2.d(1, mItems, this), i16));
                                break;
                            case UnknownRecord.PHONETICPR_00EF /* 239 */:
                                boolean zM = com.android.camera.module.L.m(com.android.camera.module.L.f15593a);
                                boolean zIsSwitchOn = zM ? ((Q) Z.a.a().v(Q.class)).isSwitchOn(225) : !com.android.camera.data.data.j.N();
                                int iF = zM ? c4.i.f11670a.F(zIsSwitchOn) : c4.i.f11670a.o(zIsSwitchOn);
                                if (zM) {
                                    iN = c4.i.f11670a.n(zIsSwitchOn);
                                } else {
                                    c4.i.f11670a.getClass();
                                    iN = 0;
                                }
                                int i18 = com.android.camera.module.L.m(com.android.camera.module.L.f15593a) ? O9.f.street_camera_portrait_style_title : O9.f.beauty_tab_name_live_beauty;
                                com.android.camera.data.data.d dVar14 = new com.android.camera.data.data.d();
                                dVar14.d = -1;
                                dVar14.e = -1;
                                dVar14.f12794f = -1;
                                dVar14.f12797i = -1;
                                dVar14.f12798j = -1;
                                dVar14.f12814z = 0;
                                dVar14.f12804p = "239";
                                dVar14.f12793c = iF;
                                dVar14.f12799k = i18;
                                dVar14.f12796h = iN;
                                mItems.add(dVar14);
                                Log.d(this.TAG, "addBeautyItem", new Object[0]);
                                break;
                            case 242:
                                com.android.camera.data.data.d dVar15 = new com.android.camera.data.data.d();
                                dVar15.d = -1;
                                dVar15.e = -1;
                                dVar15.f12794f = -1;
                                dVar15.f12797i = -1;
                                dVar15.f12798j = -1;
                                dVar15.f12814z = 0;
                                dVar15.f12804p = "242";
                                dVar15.f12793c = O9.c.ic_config_ai_glens_outer_mm;
                                dVar15.f12799k = O9.f.pref_google_lens;
                                mItems.add(dVar15);
                                Log.d(this.TAG, "addAiDetectItem", new Object[0]);
                                continue;
                            case 254:
                                Z.a.a().t(C1293d0.class).ifPresent(new C0739x(new N2.d(i17, mItems, this), i16));
                                continue;
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T /* 260 */:
                                boolean zX = com.android.camera.data.data.o.X(this.mCurrentMode);
                                com.android.camera.data.data.d dVar16 = new com.android.camera.data.data.d();
                                dVar16.d = -1;
                                dVar16.e = -1;
                                dVar16.f12794f = -1;
                                dVar16.f12797i = -1;
                                dVar16.f12798j = -1;
                                dVar16.f12814z = 0;
                                dVar16.f12804p = "260";
                                dVar16.f12793c = O9.c.ic_top_config_log;
                                dVar16.f12799k = O9.f.log_format;
                                dVar16.f12796h = c4.i.f11670a.z(zX);
                                mItems.add(dVar16);
                                Log.d(this.TAG, "addVideoLogItem", new Object[0]);
                                continue;
                            case ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R4G4B4 /* 263 */:
                                com.android.camera.data.data.d dVar17 = new com.android.camera.data.data.d();
                                dVar17.d = -1;
                                dVar17.e = -1;
                                dVar17.f12794f = -1;
                                dVar17.f12797i = -1;
                                dVar17.f12798j = -1;
                                dVar17.f12814z = 0;
                                dVar17.f12804p = "263";
                                dVar17.f12793c = O9.c.ic_new_effect_button_normal;
                                dVar17.f12799k = O9.f.accessibility_filter_open_panel;
                                mItems.add(dVar17);
                                Log.d(this.TAG, "addMasterFilterItem", new Object[0]);
                                continue;
                            case 521:
                                Z.a.i().t(f0.Y.class).ifPresent(new A3.B(new r(0, mItems, this), i13));
                                continue;
                            case 2848:
                                com.android.camera.data.data.d dVar18 = new com.android.camera.data.data.d();
                                dVar18.d = -1;
                                dVar18.e = -1;
                                dVar18.f12794f = -1;
                                dVar18.f12797i = -1;
                                dVar18.f12798j = -1;
                                dVar18.f12814z = 0;
                                dVar18.f12804p = "2848";
                                dVar18.f12793c = O9.c.ic_vector_config_ai_audio_track_mm;
                                dVar18.f12799k = O9.f.dir_audio_type_audio_track;
                                mItems.add(dVar18);
                                Log.d(this.TAG, "addAiAudioTrackItem", new Object[0]);
                                continue;
                            case 2850:
                                com.android.camera.data.data.d dVar19 = new com.android.camera.data.data.d();
                                dVar19.d = -1;
                                dVar19.e = -1;
                                dVar19.f12794f = -1;
                                dVar19.f12797i = -1;
                                dVar19.f12798j = -1;
                                dVar19.f12814z = 0;
                                dVar19.f12804p = "2850";
                                dVar19.f12793c = O9.c.ic_vector_config_dolby_vision_mm;
                                dVar19.f12799k = O9.f.pref_true_colour_video_mode_title;
                                mItems.add(dVar19);
                                Log.d(this.TAG, "addDolbyVisionItem", new Object[0]);
                                continue;
                            default:
                                switch (iIntValue) {
                                    case 204:
                                        Z.a.a().t(Y.class).ifPresent(new C0592m0(new Fg.d(1, mItems, this), i12));
                                        break;
                                    case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                        com.android.camera.data.data.d dVar20 = new com.android.camera.data.data.d();
                                        dVar20.d = -1;
                                        dVar20.e = -1;
                                        dVar20.f12794f = -1;
                                        dVar20.f12797i = -1;
                                        dVar20.f12798j = -1;
                                        dVar20.f12814z = 0;
                                        dVar20.f12804p = "205";
                                        dVar20.f12793c = O9.c.ic_portrait_deblur_on_top_mm;
                                        dVar20.f12799k = O9.f.config_name_portrait_repair;
                                        mItems.add(dVar20);
                                        Log.d(this.TAG, "addPortraitRepairItem", new Object[0]);
                                        break;
                                    case 206:
                                        Z.a.a().t(G.class).ifPresent(new C0713o(new N2.e(1, this, mItems), i13));
                                        continue;
                                    default:
                                        switch (iIntValue) {
                                            case 209:
                                                Z.a.a().t(C1293d0.class).ifPresent(new A.H0(new C1314o(mItems, this), i15));
                                                break;
                                            case 210:
                                                Z.a.a().t(U.class).ifPresent(new C0655z(new C1318q(0, mItems, this), 16));
                                                break;
                                            case 211:
                                                Z.a.i().t(f0.o0.class).ifPresent(new E3.b(new K2.g(1, this, mItems), i16));
                                                break;
                                            case 212:
                                                Z.a.i().t(f0.d0.class).ifPresent(new C0740x0(new K2.c(i17, mItems, this), i16));
                                                break;
                                            case 213:
                                                Z.a.a().t(Z.class).ifPresent(new C0690h1(new C1312n(0, mItems, this), i14));
                                                break;
                                            case 214:
                                                Z.a.a().t(K.class).ifPresent(new H2(new C1321s(0, mItems, this), 9));
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        boolean zT = com.android.camera.data.data.v.T();
                        com.android.camera.data.data.d dVar21 = new com.android.camera.data.data.d();
                        dVar21.d = -1;
                        dVar21.e = -1;
                        dVar21.f12794f = -1;
                        dVar21.f12797i = -1;
                        dVar21.f12798j = -1;
                        dVar21.f12814z = 0;
                        dVar21.f12804p = "3393";
                        dVar21.f12793c = O9.c.ic_vector_config_extra_super_night_video;
                        dVar21.f12799k = O9.f.pref_camera_scenemode_entry_night;
                        dVar21.f12796h = c4.i.f11670a.b(zT);
                        mItems.add(dVar21);
                        Log.d(this.TAG, "addSuperNightVideoItem", new Object[0]);
                    }
                    i14 = 7;
                } else {
                    i10 = 7;
                    Z.a.a().t(C1297f0.class).ifPresent(new W1(new K2.f(i17, mItems, this), i10));
                }
                i14 = i10;
            } else {
                com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
                dVar22.f12793c = -1;
                dVar22.d = -1;
                dVar22.e = -1;
                dVar22.f12794f = -1;
                dVar22.f12797i = -1;
                dVar22.f12798j = -1;
                dVar22.f12799k = -1;
                dVar22.f12814z = 0;
                dVar22.f12804p = "163";
                dVar22.f12793c = c4.i.f11670a.g();
                dVar22.f12799k = O9.f.config_name_privacy_watermark;
                mItems.add(dVar22);
                Log.d(this.TAG, "addPrivacyWatermarkItem", new Object[0]);
            }
        }
        setComponentValue(this.mCurrentMode, data.toString());
        Log.d(this.TAG, "mItems: " + this.mItems, new Object[0]);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t t10 = tVar;
        kotlin.jvm.internal.l.f(t10, "t");
        this.mCurrentMode = t10.f12821a;
        this.mCapabilities = t10.f12822c;
    }

    @Override // com.android.camera.data.data.l
    public final /* bridge */ /* synthetic */ void clear(Object obj) {
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        List<com.android.camera.data.data.d> mItems = this.mItems;
        kotlin.jvm.internal.l.e(mItems, "mItems");
        return mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0644w3.i("pref_top_editor_key_", this.mCurrentMode);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigConfigItemList";
    }
}
