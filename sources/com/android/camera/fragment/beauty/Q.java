package com.android.camera.fragment.beauty;

import V3.F0;
import android.text.TextUtils;
import c5.C1426a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class Q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13659a;
    public HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f13660c;

    @Override // com.android.camera.fragment.beauty.r
    public final void E() {
        c();
        Z.a.i().o(0, "pref_video_bokeh_color_retention_mode_key");
    }

    @Override // com.android.camera.fragment.beauty.r
    public final List a() {
        return this.f13660c;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final int b() {
        HashMap map = this.b;
        return map.get(this.f13659a) == null ? X.k.a(this.f13659a) : ((Integer) map.get(this.f13659a)).intValue();
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void c() {
        Iterator it = this.f13660c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            int iA = X.k.a(str);
            this.b.put(str, Integer.valueOf(iA));
            Z.a.i().o(iA, com.android.camera.data.data.h.v1(str));
        }
        F0 f0A = F0.a();
        if (f0A != null) {
            f0A.gf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    @Override // com.android.camera.fragment.beauty.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(S5.a aVar, boolean z4, boolean z7) {
        String str;
        if (!TextUtils.equals(aVar.f8389c, this.f13659a) && X.k.b(aVar.f8389c) >= 0) {
            Integer num = (Integer) this.b.get(aVar.f8389c);
            int iB = X.k.b(aVar.f8389c);
            String bokehMode = aVar.f8389c;
            String str2 = C1426a.f11683a;
            kotlin.jvm.internal.l.f(bokehMode, "bokehMode");
            switch (bokehMode.hashCode()) {
                case -1992095791:
                    str = !bokehMode.equals("key_video_bokeh_color_point_retention") ? null : "arrt_video_bokeh_color_retention";
                    break;
                case -1468874271:
                    if (bokehMode.equals("key_video_bokeh_zoom_ratio")) {
                        str = "arrt_video_bokeh_zoom_ratio";
                        break;
                    }
                    break;
                case -902532899:
                    if (bokehMode.equals("key_video_bokeh_blur_null")) {
                        str = "arrt_video_bokeh_blur_null";
                        break;
                    }
                    break;
                case 678742590:
                    if (bokehMode.equals("key_video_bokeh_color_point_ratio")) {
                        str = "arrt_video_bokeh_color_point_ratio";
                        break;
                    }
                    break;
                case 1414809360:
                    if (bokehMode.equals("key_video_bokeh_spin_ratio")) {
                        str = "arrt_video_bokeh_spin_ratio";
                        break;
                    }
                    break;
                case 2089357173:
                    if (bokehMode.equals("key_video_bokeh_blur_ratio")) {
                        str = "arrt_video_bokeh_blur_ratio";
                        break;
                    }
                    break;
            }
            G4.a.e("key_video_bokeh_changed", str, "click", "none");
            if (iB >= 0 && num != null) {
                Z.a.i().n(num.floatValue(), "pref_video_bokeh_adjust_key");
                Z.a.i().o(iB, "pref_video_bokeh_color_retention_mode_key");
                F0 f0A = F0.a();
                if (f0A != null) {
                    f0A.gf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, false);
                }
            }
            if (iB == 0) {
                c();
            }
        }
        this.f13659a = aVar.f8389c;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final String e() {
        return this.f13659a;
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void i(int i10) {
        int iB;
        HashMap map = this.b;
        int iIntValue = map.get(this.f13659a) == null ? 0 : ((Integer) map.get(this.f13659a)).intValue();
        map.put(this.f13659a, Integer.valueOf(i10));
        String str = this.f13659a;
        if ((iIntValue != i10 || i10 == X.k.a(str)) && (iB = X.k.b(this.f13659a)) >= 0) {
            Z.a.i().n(i10, "pref_video_bokeh_adjust_key");
            Z.a.i().o(i10, com.android.camera.data.data.h.v1(str));
            Z.a.i().o(iB, "pref_video_bokeh_color_retention_mode_key");
            F0 f0A = F0.a();
            if (f0A != null) {
                f0A.gf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, false);
            }
        }
    }

    @Override // com.android.camera.fragment.beauty.r
    public final int j() {
        return X.k.a(this.f13659a);
    }

    @Override // com.android.camera.fragment.beauty.r
    public final void l() {
        int i10;
        Iterator it = this.f13660c.iterator();
        while (it.hasNext()) {
            String str = ((com.android.camera.data.data.w) it.next()).f12825c;
            if (TextUtils.isEmpty(str)) {
                i10 = 0;
            } else {
                i10 = Z.a.i().i(com.android.camera.data.data.h.v1(str), X.k.a(str));
            }
            this.b.put(str, Integer.valueOf(i10));
        }
    }
}
